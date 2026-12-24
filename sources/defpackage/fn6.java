package defpackage;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class fn6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public fn6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        u03 u03Var;
        boolean z2;
        u03 u03Var2;
        ik j;
        String str2;
        ?? r6;
        u03 u03Var3;
        u03 u03Var4;
        boolean z3;
        boolean z4;
        int i;
        float f;
        String str3;
        boolean z5;
        cqc cqcVar;
        ?? r3;
        ik j2;
        String obj;
        int indexOf;
        cqc cqcVar2;
        int b2;
        r6a r6aVar;
        String str4;
        boolean z6;
        boolean z7;
        float f2 = 0.0f;
        int i2 = 4;
        long j3 = 0;
        String str5 = "";
        ?? r13 = 0;
        r13 = null;
        r13 = null;
        r13 = null;
        String str6 = null;
        ik ikVar = null;
        int i3 = 1;
        boolean z8 = false;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                bp6 bp6Var = (bp6) this.b;
                HashMap hashMap = bp6Var.I;
                ArrayList arrayList = bp6Var.H;
                zo6 zo6Var = bp6Var.a;
                ?? r5 = bp6Var.b;
                if (!bp6Var.L) {
                    bp6Var.L = true;
                    String i4 = mh8.i(zo6Var.getText().toString(), false);
                    zo6Var.setText(i4);
                    if (i4.length() == 0) {
                        bp6.n(bp6Var, null);
                        r5.setHintText(null);
                        bp6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i4.length() > 4) {
                            while (true) {
                                if (i2 >= i3) {
                                    String substring = i4.substring(0, i2);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i3) {
                                            String string = pk7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            u03Var2 = (u03) xr1.p(i3, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj2 = arrayList.get(i5);
                                                    i5++;
                                                    r13 = (u03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                        u03Var2 = r13;
                                                    }
                                                }
                                            }
                                        } else {
                                            u03Var2 = (u03) list.get(0);
                                        }
                                    } else {
                                        u03Var2 = r13;
                                    }
                                    if (u03Var2 != null) {
                                        zo6Var.setText(substring);
                                        str = i4.substring(i2) + r5.getText().toString();
                                        i4 = substring;
                                        z = true;
                                    } else {
                                        i2--;
                                        r13 = 0;
                                        i3 = 1;
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = i4.substring(1) + r5.getText().toString();
                                i4 = i4.substring(0, 1);
                                zo6Var.setText(i4);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        u03 u03Var5 = null;
                        while (i7 < size2) {
                            Object obj3 = arrayList.get(i7);
                            i7++;
                            u03 u03Var6 = (u03) obj3;
                            if (u03Var6.c.startsWith(i4)) {
                                int i8 = i6 + 1;
                                if (u03Var6.c.equals(i4)) {
                                    if (u03Var5 == null || !u03Var5.c.equals(u03Var6.c)) {
                                        i6 = i8;
                                    }
                                    u03Var5 = u03Var6;
                                } else {
                                    i6 = i8;
                                }
                            }
                        }
                        if (i6 == 1 && u03Var5 != null && str == null) {
                            str = i4.substring(u03Var5.c.length()) + r5.getText().toString();
                            i4 = u03Var5.c;
                            zo6Var.setText(i4);
                        }
                        List list2 = (List) hashMap.get(i4);
                        if (list2 == null) {
                            b = 0;
                            u03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = pk7.e1().getString("phone_code_last_matched_" + i4, null);
                            u03 u03Var7 = (u03) xr1.p(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (i9 < size3) {
                                    Object obj4 = arrayList.get(i9);
                                    i9++;
                                    u03 u03Var8 = (u03) obj4;
                                    if (Objects.equals(u03Var8.d, string2)) {
                                        u03Var = u03Var8;
                                        b = 0;
                                    }
                                }
                            }
                            u03Var = u03Var7;
                            b = 0;
                        } else {
                            b = 0;
                            u03Var = (u03) list2.get(0);
                        }
                        if (u03Var != null) {
                            bp6Var.K = true;
                            bp6Var.G = u03Var;
                            bp6Var.u(i4, u03Var);
                            bp6Var.F = b;
                        } else {
                            bp6.n(bp6Var, null);
                            r5.setHintText(null);
                            bp6Var.F = (byte) 2;
                        }
                        if (!z) {
                            zo6Var.setSelection(zo6Var.getText().length());
                        }
                        if (str != null) {
                            r5.requestFocus();
                            r5.setText(str);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    bp6Var.L = z2;
                    return;
                }
                return;
            case 3:
                jk jkVar = jk.a;
                se7 se7Var = (se7) this.b;
                EditTextBoldCursor editTextBoldCursor = se7Var.l1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = ik.i(editable.toString(), jkVar);
                } else {
                    j = ik.j(0L, jkVar);
                }
                se7Var.C0(j, false, false, true);
                se7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 4:
                jt7 jt7Var = (jt7) this.b;
                HashMap hashMap2 = jt7Var.r1;
                ArrayList arrayList2 = jt7Var.q1;
                if (!jt7Var.t1) {
                    jt7Var.t1 = true;
                    String i10 = mh8.i(jt7Var.D1.getText().toString(), false);
                    jt7Var.D1.setText(i10);
                    if (i10.length() == 0) {
                        jt7Var.B0(null);
                        jt7Var.F1.setHintText((String) null);
                    } else {
                        if (i10.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring2 = i10.substring(0, i2);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        u03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = pk7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        u03Var4 = (u03) xr1.p(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size4) {
                                                    Object obj5 = arrayList2.get(i11);
                                                    i11++;
                                                    u03 u03Var9 = (u03) obj5;
                                                    if (Objects.equals(u03Var9.d, string3)) {
                                                        u03Var4 = u03Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        u03Var4 = (u03) list3.get(0);
                                    }
                                    if (u03Var4 != null) {
                                        jt7Var.D1.setText(substring2);
                                        str2 = i10.substring(i2) + jt7Var.F1.getText().toString();
                                        i10 = substring2;
                                        r6 = true;
                                    } else {
                                        i2--;
                                    }
                                } else {
                                    str2 = null;
                                    r6 = false;
                                }
                            }
                            if (r6 == false) {
                                str2 = i10.substring(1) + jt7Var.F1.getText().toString();
                                it7 it7Var = jt7Var.D1;
                                i10 = i10.substring(0, 1);
                                it7Var.setText(i10);
                            }
                        } else {
                            str2 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        u03 u03Var10 = null;
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj6 = arrayList2.get(i13);
                            i13++;
                            u03 u03Var11 = (u03) obj6;
                            if (u03Var11.c.startsWith(i10)) {
                                i12++;
                                if (u03Var11.c.equals(i10)) {
                                    u03Var10 = u03Var11;
                                }
                            }
                        }
                        if (i12 == 1 && u03Var10 != null && str2 == null) {
                            str2 = i10.substring(u03Var10.c.length()) + jt7Var.F1.getText().toString();
                            it7 it7Var2 = jt7Var.D1;
                            String str7 = u03Var10.c;
                            it7Var2.setText(str7);
                            i10 = str7;
                        }
                        List list4 = (List) hashMap2.get(i10);
                        if (list4 == null) {
                            u03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = pk7.e1().getString("phone_code_last_matched_" + i10, null);
                            u03Var3 = (u03) xr1.p(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < size6) {
                                        Object obj7 = arrayList2.get(i14);
                                        i14++;
                                        u03 u03Var12 = (u03) obj7;
                                        if (Objects.equals(u03Var12.d, string4)) {
                                            u03Var3 = u03Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            u03Var3 = (u03) list4.get(0);
                        }
                        if (u03Var3 != null) {
                            jt7Var.v1 = true;
                            jt7Var.C0(i10, u03Var3);
                        } else {
                            jt7Var.B0(null);
                            jt7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            it7 it7Var3 = jt7Var.D1;
                            it7Var3.setSelection(it7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            jt7Var.F1.requestFocus();
                            jt7Var.F1.setText(str2);
                            it7 it7Var4 = jt7Var.F1;
                            it7Var4.setSelection(it7Var4.length());
                        }
                    }
                    jt7Var.t1 = false;
                    jt7Var.H0();
                    return;
                }
                return;
            case 5:
                su7 su7Var = (su7) this.b;
                if (su7Var.N) {
                    su7Var.M1(editable.toString().trim());
                    return;
                }
                return;
            case 6:
                r38 r38Var = (r38) this.b;
                if (editable != null) {
                    str5 = editable.toString();
                }
                int indexOf2 = str5.indexOf(46);
                if (!r38Var.s1 && indexOf2 >= 0 && (str5.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str5.length());
                    return;
                }
                if (str5.isEmpty() || ".".equals(str5)) {
                    z8 = true;
                }
                if (!z8) {
                    ikVar = ik.i(str5, jk.b);
                }
                if (!z8) {
                    if (ikVar == null) {
                        editable.delete(str5.length() - 1, str5.length());
                        return;
                    }
                    j3 = ikVar.b;
                }
                r38Var.z0(j3);
                return;
            case 7:
                n98 n98Var = (n98) this.b;
                if (n98Var.r.length() == 4 && hqa.p == 0) {
                    n98Var.n(false);
                    return;
                }
                return;
            case 8:
                pj8 pj8Var = ((rj8) this.b).t0;
                if (pj8Var != null) {
                    pj8Var.k(editable);
                    return;
                }
                return;
            case 9:
                kr8 kr8Var = (kr8) this.b;
                int length = kr8Var.a.getText().length();
                mn0 mn0Var = kr8Var.I;
                int i15 = kr8Var.y;
                if (length > (i15 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                mn0Var.a(z3, true);
                mn0 mn0Var2 = kr8Var.J;
                if (length > i15) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                mn0Var2.a(z4, true);
                kr8Var.f.l(Integer.toString(i15 - length), false);
                return;
            case 10:
                y6a y6aVar = (y6a) this.b;
                ImageView imageView = y6aVar.b;
                cu0 cu0Var = y6aVar.d;
                if (cu0Var.length() > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                if (imageView.getAlpha() == 0.0f) {
                    i3 = 0;
                }
                if (i != i3) {
                    ViewPropertyAnimator animate = imageView.animate();
                    float f3 = 1.0f;
                    if (i != 0) {
                        f2 = 1.0f;
                    }
                    ViewPropertyAnimator duration = animate.alpha(f2).setDuration(150L);
                    if (i != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.1f;
                    }
                    ViewPropertyAnimator scaleX = duration.scaleX(f);
                    if (i == 0) {
                        f3 = 0.1f;
                    }
                    scaleX.scaleY(f3).start();
                }
                y6aVar.a(cu0Var.getText().toString());
                return;
            case 11:
                return;
            case 12:
                aba abaVar = (aba) this.b;
                b00 b00Var = abaVar.h;
                if (b00Var.getText() != null && bm.N3(b00Var.getText(), null).length() != 0) {
                    str3 = b00Var.getText().toString();
                } else {
                    str3 = null;
                }
                abaVar.G.u(str3, true, true);
                xba xbaVar = abaVar.n;
                if (xbaVar != null) {
                    xbaVar.Q1(null);
                    abaVar.n.R1(TextUtils.isEmpty(str3), true);
                }
                if (b00Var != null) {
                    b00Var.clearAnimation();
                    b00Var.animate().translationX(0.0f).setInterpolator(a73.h).start();
                }
                abaVar.b(false);
                return;
            case 13:
                ((oca) this.b).h2 = editable.toString();
                oca ocaVar = (oca) this.b;
                if (!ocaVar.Q1) {
                    String str8 = ocaVar.m2;
                    String str9 = ocaVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((oca) this.b).W0();
                        oca ocaVar2 = (oca) this.b;
                        String str10 = ocaVar2.h2;
                        if (str10 != null && str10.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ocaVar2.l2 = z5;
                    }
                    oca ocaVar3 = (oca) this.b;
                    String str11 = ocaVar3.x2;
                    String str12 = ocaVar3.h2;
                    if (str12 != null) {
                        str5 = str12;
                    }
                    if (!TextUtils.equals(str11, str5)) {
                        ((oca) this.b).V0();
                        oca ocaVar4 = (oca) this.b;
                        String str13 = ocaVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(pk7.u1(((oca) this.b).a).n4.X.f)) {
                            z8 = true;
                        }
                        ocaVar4.s2 = z8;
                    }
                    lca lcaVar = ((oca) this.b).o2;
                    bm.r(lcaVar);
                    bm.h3(lcaVar, 400L);
                    lca lcaVar2 = ((oca) this.b).z2;
                    bm.r(lcaVar2);
                    bm.h3(lcaVar2, 400L);
                }
                ((oca) this.b).f2.O(true);
                return;
            case 14:
                xda xdaVar = (xda) this.b;
                if (!xdaVar.h && (cqcVar = xdaVar.n) != null && editable != null) {
                    cqcVar.a(editable.toString());
                    return;
                }
                return;
            case 15:
                efa efaVar = (efa) this.b;
                EditTextBoldCursor editTextBoldCursor2 = efaVar.i1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = ik.i(editable.toString(), efaVar.u1.a);
                } else {
                    j2 = ik.j(0L, efaVar.u1.a);
                }
                efaVar.A0(j2, false, false, true);
                efaVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 16:
                return;
            case 17:
                ylb ylbVar = (ylb) this.b;
                if (!ylbVar.n && (cqcVar2 = ylbVar.r) != null && editable != null) {
                    cqcVar2.a(editable.toString());
                    return;
                }
                return;
            case 18:
                nrb nrbVar = (nrb) this.b;
                lrb lrbVar = nrbVar.c;
                if (lrbVar != null && lrbVar.getVisibility() == 0) {
                    nrbVar.e();
                    return;
                }
                return;
            case 19:
                gwb gwbVar = (gwb) this.b;
                if (!gwbVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    jo joVar = gwbVar.h;
                    if (length2 > 16) {
                        joVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        joVar.setText("");
                    }
                    cqc cqcVar3 = gwbVar.w;
                    if (cqcVar3 != null) {
                        cqcVar3.a(trim);
                    }
                    fc7 fc7Var = gwbVar.n;
                    if (fc7Var != null) {
                        fc7Var.M1 = true;
                        gwbVar.c.K3(fc7Var, null, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                t3c t3cVar = (t3c) this.b;
                if (!t3cVar.I) {
                    if (t3cVar.a.length() > 0) {
                        String str14 = "https://" + t3cVar.getMessagesController().P2 + "/addtheme/" + ((Object) t3cVar.a.getText());
                        String a0 = wi6.a0("ThemeHelpLink", null, 2131743658, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, t3cVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        t3cVar.d.setText(TextUtils.concat(t3cVar.H, "\n\n", spannableStringBuilder));
                        return;
                    }
                    t3cVar.d.setText(t3cVar.H);
                    return;
                }
                return;
            case 21:
                String trim2 = editable.toString().trim();
                yac yacVar = (yac) this.b;
                String str15 = yacVar.n;
                if (trim2.length() > 0) {
                    str5 = trim2.substring(0, 1).toUpperCase();
                    yacVar.n = str5;
                } else {
                    yacVar.n = "";
                }
                if (!str15.equals(str5)) {
                    w96 w96Var = new w96(1, null);
                    w96Var.a(yacVar.n);
                    vl9 vl9Var = yacVar.w;
                    if (vl9Var != null) {
                        vl9Var.b(w96Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ldc ldcVar = (ldc) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                ldcVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    ldcVar.M = ldcVar.M.substring(1);
                }
                ldcVar.l(true);
                ldcVar.n();
                return;
            case 23:
                gxa gxaVar = ((TwoStepVerificationActivity) this.b).c;
                if (editable.length() > 0) {
                    z8 = true;
                }
                gxaVar.a(z8, true);
                return;
            case 24:
                ipc ipcVar = (ipc) this.b;
                String obj8 = ipcVar.L.getText().toString();
                jpc jpcVar = ipcVar.M;
                if (jpcVar.j1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = jpcVar.j1.getAdapter().b();
                }
                jpcVar.C0(obj8);
                if (TextUtils.isEmpty(obj8) && (r6aVar = jpcVar.j1) != null) {
                    gi9 adapter = r6aVar.getAdapter();
                    ai9 ai9Var = jpcVar.l1;
                    if (adapter != ai9Var) {
                        r6a r6aVar2 = jpcVar.j1;
                        r6aVar2.X1 = false;
                        r6aVar2.Y1 = false;
                        r6aVar2.setAdapter(ai9Var);
                        r6a r6aVar3 = jpcVar.j1;
                        r6aVar3.X1 = true;
                        r6aVar3.Y1 = false;
                        if (b2 == 0) {
                            jpcVar.F0(0);
                        }
                    }
                }
                jpcVar.q1.setVisibility(0);
                return;
            case 25:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    npc npcVar = usersSelectActivity.h;
                    boolean z9 = npcVar.n;
                    if (!z9) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z9) {
                            npcVar.n = true;
                            npcVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(wi6.M0(2131747764, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.O = false;
                usersSelectActivity.N = false;
                npc npcVar2 = usersSelectActivity.h;
                if (npcVar2.n) {
                    npcVar2.n = false;
                    npcVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(wi6.M0(2131747820, null));
                return;
            case 26:
                q1d q1dVar = (q1d) this.b;
                q1dVar.n = editable.toString();
                h1d h1dVar = q1dVar.O;
                if (h1dVar != null) {
                    h1dVar.invalidate();
                    return;
                }
                return;
            case 27:
                return;
            case 28:
                ((e8d) this.b).D0();
                return;
            default:
                final m8d m8dVar = (m8d) this.b;
                ArrayList arrayList3 = m8dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = m8dVar.L;
                if (runnable != null) {
                    bm.r(runnable);
                    m8dVar.L = null;
                }
                if (m8dVar.F != 0) {
                    m8dVar.getConnectionsManager().cancelRequest(m8dVar.F, true);
                    m8dVar.F = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim3)) {
                    str4 = trim3;
                } else {
                    str4 = null;
                }
                m8dVar.y = str4;
                if (str4 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str6 = lowerCase2;
                    }
                }
                m8dVar.E = str6;
                final int i16 = m8dVar.K + 1;
                m8dVar.K = i16;
                if (!TextUtils.isEmpty(trim3) && m8dVar.y == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                m8dVar.M = z6;
                m8dVar.x.g(null, true, false, false, false, 0L, false, 0, i16);
                l61 l61Var = m8dVar.a0;
                if (l61Var != null) {
                    if (m8dVar.y != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    l61Var.setEnabled(z7);
                }
                if (!TextUtils.isEmpty(trim3) && m8dVar.y == null && m8dVar.E == null) {
                    m8dVar.j0(trim3);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            m8d m8dVar2 = m8dVar;
                            switch (b3) {
                                case 0:
                                    m8dVar2.g0(i16, trim3);
                                    return;
                                default:
                                    m8dVar2.L = null;
                                    m6a m6aVar = m8dVar2.x;
                                    int i17 = i16;
                                    m6aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i17, 0L, new tpc(m8dVar2, i17, (byte) 7));
                                    return;
                            }
                        }
                    };
                    m8dVar.L = runnable2;
                    bm.h3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    m8dVar.a.g3.O(true);
                    final String str16 = m8dVar.E;
                    if (str16 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                m8d m8dVar2 = m8dVar;
                                switch (b3) {
                                    case 0:
                                        m8dVar2.g0(i16, str16);
                                        return;
                                    default:
                                        m8dVar2.L = null;
                                        m6a m6aVar = m8dVar2.x;
                                        int i17 = i16;
                                        m6aVar.h(str16, true, false, false, false, false, 0L, false, 0, i17, 0L, new tpc(m8dVar2, i17, (byte) 7));
                                        return;
                                }
                            }
                        };
                        m8dVar.L = runnable3;
                        bm.h3(runnable3, 300L);
                    }
                }
                m8dVar.q0(true);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gn6 gn6Var = (gn6) obj;
                dn6 dn6Var = gn6Var.y;
                if (gn6Var.x) {
                    gn6Var.removeCallbacks(dn6Var);
                    dn6Var.run();
                    return;
                }
                return;
            case 1:
                fo6 fo6Var = (fo6) obj;
                rn6 rn6Var = fo6Var.u0;
                if (fo6Var.t0) {
                    fo6Var.removeCallbacks(rn6Var);
                    rn6Var.run();
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return;
            case 7:
                n98 n98Var = (n98) obj;
                LinkedList linkedList = n98Var.W;
                LinkedList linkedList2 = n98Var.V;
                Drawable drawable = n98Var.a;
                if (drawable instanceof cp7) {
                    cp7 cp7Var = (cp7) drawable;
                    cp7Var.A = null;
                    cp7Var.A();
                    float f = cp7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        cp7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        cp7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            n98Var.a(cp7Var);
                            return;
                        }
                        linkedList2.offer(new kz6(this, z, cp7Var, (byte) 7));
                        linkedList.offer(Boolean.valueOf(z));
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i5 = 0; i5 < linkedList2.size(); i5++) {
                            Runnable runnable = (Runnable) linkedList2.get(i5);
                            if (((Boolean) linkedList.get(i5)).booleanValue() != z) {
                                arrayList.add(runnable);
                                arrayList2.add(Integer.valueOf(i5));
                            }
                        }
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList.get(i6);
                            i6++;
                            linkedList2.remove((Runnable) obj2);
                        }
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            int intValue = ((Integer) obj3).intValue();
                            if (intValue < linkedList.size()) {
                                linkedList.remove(intValue);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            default:
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        p7 searchListener;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return;
            case 11:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.G.getText();
                searchView.p0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.u(!isEmpty);
                if (searchView.o0 && !searchView.h0 && isEmpty) {
                    searchView.L.setVisibility(8);
                } else {
                    i4 = 8;
                }
                searchView.N.setVisibility(i4);
                searchView.q();
                searchView.t();
                charSequence.toString();
                return;
            case 12:
            case 13:
            case 14:
            case 15:
                return;
            case 16:
                dxa dxaVar = (dxa) obj;
                dxaVar.s();
                searchListener = dxaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(dxaVar.s);
                    return;
                }
                return;
            case 17:
            case 18:
            case 19:
                return;
            case 20:
                t3c t3cVar = (t3c) obj;
                if (!t3cVar.G) {
                    t3cVar.Z(t3cVar.a.getText().toString(), false);
                    return;
                }
                return;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                return;
            case 27:
                ((e3d) obj).a(charSequence.toString());
                return;
            case 28:
            default:
                return;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
    }

    private final void d(Editable editable) {
    }

    private final void e(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void C(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void D(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void E(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void F(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void G(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void H(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void I(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void J(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void K(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void L(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void M(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void N(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void O(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void P(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void R(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void S(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void T(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void U(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void V(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void W(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void X(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Z(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void a0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void z(int i, int i2, int i3, CharSequence charSequence) {
    }
}
