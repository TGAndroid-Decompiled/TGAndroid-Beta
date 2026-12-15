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
public final class qm6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public qm6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        x03 x03Var;
        boolean z2;
        x03 x03Var2;
        ik j;
        String str2;
        ?? r6;
        x03 x03Var3;
        x03 x03Var4;
        boolean z3;
        boolean z4;
        int i;
        float f;
        String str3;
        boolean z5;
        zmc zmcVar;
        ?? r3;
        ik j2;
        String obj;
        int indexOf;
        zmc zmcVar2;
        int b2;
        xc9 xc9Var;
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
                ko6 ko6Var = (ko6) this.b;
                HashMap hashMap = ko6Var.I;
                ArrayList arrayList = ko6Var.H;
                io6 io6Var = ko6Var.a;
                ?? r5 = ko6Var.b;
                if (!ko6Var.L) {
                    ko6Var.L = true;
                    String i4 = wf8.i(io6Var.getText().toString(), false);
                    io6Var.setText(i4);
                    if (i4.length() == 0) {
                        ko6.n(ko6Var, null);
                        r5.setHintText(null);
                        ko6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i4.length() > 4) {
                            while (true) {
                                if (i2 >= i3) {
                                    String substring = i4.substring(0, i2);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i3) {
                                            String string = mj7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            x03Var2 = (x03) ds1.p(i3, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj2 = arrayList.get(i5);
                                                    i5++;
                                                    r13 = (x03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                        x03Var2 = r13;
                                                    }
                                                }
                                            }
                                        } else {
                                            x03Var2 = (x03) list.get(0);
                                        }
                                    } else {
                                        x03Var2 = r13;
                                    }
                                    if (x03Var2 != null) {
                                        io6Var.setText(substring);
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
                                io6Var.setText(i4);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        x03 x03Var5 = null;
                        while (i7 < size2) {
                            Object obj3 = arrayList.get(i7);
                            i7++;
                            x03 x03Var6 = (x03) obj3;
                            if (x03Var6.c.startsWith(i4)) {
                                int i8 = i6 + 1;
                                if (x03Var6.c.equals(i4)) {
                                    if (x03Var5 == null || !x03Var5.c.equals(x03Var6.c)) {
                                        i6 = i8;
                                    }
                                    x03Var5 = x03Var6;
                                } else {
                                    i6 = i8;
                                }
                            }
                        }
                        if (i6 == 1 && x03Var5 != null && str == null) {
                            str = i4.substring(x03Var5.c.length()) + r5.getText().toString();
                            i4 = x03Var5.c;
                            io6Var.setText(i4);
                        }
                        List list2 = (List) hashMap.get(i4);
                        if (list2 == null) {
                            b = 0;
                            x03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = mj7.e1().getString("phone_code_last_matched_" + i4, null);
                            x03 x03Var7 = (x03) ds1.p(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (i9 < size3) {
                                    Object obj4 = arrayList.get(i9);
                                    i9++;
                                    x03 x03Var8 = (x03) obj4;
                                    if (Objects.equals(x03Var8.d, string2)) {
                                        x03Var = x03Var8;
                                        b = 0;
                                    }
                                }
                            }
                            x03Var = x03Var7;
                            b = 0;
                        } else {
                            b = 0;
                            x03Var = (x03) list2.get(0);
                        }
                        if (x03Var != null) {
                            ko6Var.K = true;
                            ko6Var.G = x03Var;
                            ko6Var.u(i4, x03Var);
                            ko6Var.F = b;
                        } else {
                            ko6.n(ko6Var, null);
                            r5.setHintText(null);
                            ko6Var.F = (byte) 2;
                        }
                        if (!z) {
                            io6Var.setSelection(io6Var.getText().length());
                        }
                        if (str != null) {
                            r5.requestFocus();
                            r5.setText(str);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    ko6Var.L = z2;
                    return;
                }
                return;
            case 3:
                jk jkVar = jk.a;
                pd7 pd7Var = (pd7) this.b;
                EditTextBoldCursor editTextBoldCursor = pd7Var.l1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = ik.i(editable.toString(), jkVar);
                } else {
                    j = ik.j(0L, jkVar);
                }
                pd7Var.B0(j, false, false, true);
                pd7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 4:
                fs7 fs7Var = (fs7) this.b;
                HashMap hashMap2 = fs7Var.r1;
                ArrayList arrayList2 = fs7Var.q1;
                if (!fs7Var.t1) {
                    fs7Var.t1 = true;
                    String i10 = wf8.i(fs7Var.D1.getText().toString(), false);
                    fs7Var.D1.setText(i10);
                    if (i10.length() == 0) {
                        fs7Var.A0(null);
                        fs7Var.F1.setHintText((String) null);
                    } else {
                        if (i10.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring2 = i10.substring(0, i2);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        x03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = mj7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        x03Var4 = (x03) ds1.p(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size4) {
                                                    Object obj5 = arrayList2.get(i11);
                                                    i11++;
                                                    x03 x03Var9 = (x03) obj5;
                                                    if (Objects.equals(x03Var9.d, string3)) {
                                                        x03Var4 = x03Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        x03Var4 = (x03) list3.get(0);
                                    }
                                    if (x03Var4 != null) {
                                        fs7Var.D1.setText(substring2);
                                        str2 = i10.substring(i2) + fs7Var.F1.getText().toString();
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
                                str2 = i10.substring(1) + fs7Var.F1.getText().toString();
                                es7 es7Var = fs7Var.D1;
                                i10 = i10.substring(0, 1);
                                es7Var.setText(i10);
                            }
                        } else {
                            str2 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        x03 x03Var10 = null;
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj6 = arrayList2.get(i13);
                            i13++;
                            x03 x03Var11 = (x03) obj6;
                            if (x03Var11.c.startsWith(i10)) {
                                i12++;
                                if (x03Var11.c.equals(i10)) {
                                    x03Var10 = x03Var11;
                                }
                            }
                        }
                        if (i12 == 1 && x03Var10 != null && str2 == null) {
                            str2 = i10.substring(x03Var10.c.length()) + fs7Var.F1.getText().toString();
                            es7 es7Var2 = fs7Var.D1;
                            String str7 = x03Var10.c;
                            es7Var2.setText(str7);
                            i10 = str7;
                        }
                        List list4 = (List) hashMap2.get(i10);
                        if (list4 == null) {
                            x03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = mj7.e1().getString("phone_code_last_matched_" + i10, null);
                            x03Var3 = (x03) ds1.p(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < size6) {
                                        Object obj7 = arrayList2.get(i14);
                                        i14++;
                                        x03 x03Var12 = (x03) obj7;
                                        if (Objects.equals(x03Var12.d, string4)) {
                                            x03Var3 = x03Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            x03Var3 = (x03) list4.get(0);
                        }
                        if (x03Var3 != null) {
                            fs7Var.v1 = true;
                            fs7Var.B0(i10, x03Var3);
                        } else {
                            fs7Var.A0(null);
                            fs7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            es7 es7Var3 = fs7Var.D1;
                            es7Var3.setSelection(es7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            fs7Var.F1.requestFocus();
                            fs7Var.F1.setText(str2);
                            es7 es7Var4 = fs7Var.F1;
                            es7Var4.setSelection(es7Var4.length());
                        }
                    }
                    fs7Var.t1 = false;
                    fs7Var.G0();
                    return;
                }
                return;
            case 5:
                nt7 nt7Var = (nt7) this.b;
                if (nt7Var.N) {
                    nt7Var.M1(editable.toString().trim());
                    return;
                }
                return;
            case 6:
                c28 c28Var = (c28) this.b;
                if (editable != null) {
                    str5 = editable.toString();
                }
                int indexOf2 = str5.indexOf(46);
                if (!c28Var.s1 && indexOf2 >= 0 && (str5.length() - indexOf2) - 1 > 2) {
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
                c28Var.y0(j3);
                return;
            case 7:
                u78 u78Var = (u78) this.b;
                if (u78Var.r.length() == 4 && hoa.q == 0) {
                    u78Var.n(false);
                    return;
                }
                return;
            case 8:
                yh8 yh8Var = ((ai8) this.b).t0;
                if (yh8Var != null) {
                    yh8Var.i(editable);
                    return;
                }
                return;
            case 9:
                sp8 sp8Var = (sp8) this.b;
                int length = sp8Var.a.getText().length();
                on0 on0Var = sp8Var.I;
                int i15 = sp8Var.y;
                if (length > (i15 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                on0Var.a(z3, true);
                on0 on0Var2 = sp8Var.J;
                if (length > i15) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                on0Var2.a(z4, true);
                sp8Var.f.l(Integer.toString(i15 - length), false);
                return;
            case 10:
                a5a a5aVar = (a5a) this.b;
                ImageView imageView = a5aVar.b;
                gu0 gu0Var = a5aVar.d;
                if (gu0Var.length() > 0) {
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
                a5aVar.a(gu0Var.getText().toString());
                return;
            case 11:
                return;
            case 12:
                d9a d9aVar = (d9a) this.b;
                a00 a00Var = d9aVar.h;
                if (a00Var.getText() != null && bm.M3(a00Var.getText(), null).length() != 0) {
                    str3 = a00Var.getText().toString();
                } else {
                    str3 = null;
                }
                d9aVar.G.v(str3, true, true);
                aaa aaaVar = d9aVar.n;
                if (aaaVar != null) {
                    aaaVar.P1(null);
                    d9aVar.n.Q1(TextUtils.isEmpty(str3), true);
                }
                if (a00Var != null) {
                    a00Var.clearAnimation();
                    a00Var.animate().translationX(0.0f).setInterpolator(f73.h).start();
                }
                d9aVar.b(false);
                return;
            case 13:
                ((raa) this.b).h2 = editable.toString();
                raa raaVar = (raa) this.b;
                if (!raaVar.Q1) {
                    String str8 = raaVar.m2;
                    String str9 = raaVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((raa) this.b).V0();
                        raa raaVar2 = (raa) this.b;
                        String str10 = raaVar2.h2;
                        if (str10 != null && str10.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        raaVar2.l2 = z5;
                    }
                    raa raaVar3 = (raa) this.b;
                    String str11 = raaVar3.x2;
                    String str12 = raaVar3.h2;
                    if (str12 != null) {
                        str5 = str12;
                    }
                    if (!TextUtils.equals(str11, str5)) {
                        ((raa) this.b).U0();
                        raa raaVar4 = (raa) this.b;
                        String str13 = raaVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(mj7.s1(((raa) this.b).a).n4.S.f)) {
                            z8 = true;
                        }
                        raaVar4.s2 = z8;
                    }
                    paa paaVar = ((raa) this.b).o2;
                    bm.r(paaVar);
                    bm.g3(paaVar, 400L);
                    paa paaVar2 = ((raa) this.b).z2;
                    bm.r(paaVar2);
                    bm.g3(paaVar2, 400L);
                }
                ((raa) this.b).f2.O(true);
                return;
            case 14:
                aca acaVar = (aca) this.b;
                if (!acaVar.h && (zmcVar = acaVar.n) != null && editable != null) {
                    zmcVar.a(editable.toString());
                    return;
                }
                return;
            case 15:
                gda gdaVar = (gda) this.b;
                EditTextBoldCursor editTextBoldCursor2 = gdaVar.i1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = ik.i(editable.toString(), gdaVar.u1.a);
                } else {
                    j2 = ik.j(0L, gdaVar.u1.a);
                }
                gdaVar.z0(j2, false, false, true);
                gdaVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 16:
                return;
            case 17:
                yjb yjbVar = (yjb) this.b;
                if (!yjbVar.n && (zmcVar2 = yjbVar.r) != null && editable != null) {
                    zmcVar2.a(editable.toString());
                    return;
                }
                return;
            case 18:
                fpb fpbVar = (fpb) this.b;
                dpb dpbVar = fpbVar.c;
                if (dpbVar != null && dpbVar.getVisibility() == 0) {
                    fpbVar.e();
                    return;
                }
                return;
            case 19:
                wtb wtbVar = (wtb) this.b;
                if (!wtbVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    jo joVar = wtbVar.h;
                    if (length2 > 16) {
                        joVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        joVar.setText("");
                    }
                    zmc zmcVar3 = wtbVar.w;
                    if (zmcVar3 != null) {
                        zmcVar3.a(trim);
                    }
                    bb7 bb7Var = wtbVar.n;
                    if (bb7Var != null) {
                        bb7Var.M1 = true;
                        wtbVar.c.B3(bb7Var, null, false, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                h1c h1cVar = (h1c) this.b;
                if (!h1cVar.I) {
                    if (h1cVar.a.length() > 0) {
                        String str14 = "https://" + h1cVar.getMessagesController().P2 + "/addtheme/" + ((Object) h1cVar.a.getText());
                        String a0 = ii6.a0("ThemeHelpLink", null, 2131743737, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, h1cVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        h1cVar.d.setText(TextUtils.concat(h1cVar.H, "\n\n", spannableStringBuilder));
                        return;
                    }
                    h1cVar.d.setText(h1cVar.H);
                    return;
                }
                return;
            case 21:
                String trim2 = editable.toString().trim();
                h8c h8cVar = (h8c) this.b;
                String str15 = h8cVar.n;
                if (trim2.length() > 0) {
                    str5 = trim2.substring(0, 1).toUpperCase();
                    h8cVar.n = str5;
                } else {
                    h8cVar.n = "";
                }
                if (!str15.equals(str5)) {
                    i96 i96Var = new i96(1, null);
                    i96Var.a(h8cVar.n);
                    yj9 yj9Var = h8cVar.w;
                    if (yj9Var != null) {
                        yj9Var.b(i96Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                uac uacVar = (uac) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                uacVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    uacVar.M = uacVar.M.substring(1);
                }
                uacVar.l(true);
                uacVar.n();
                return;
            case 23:
                fva fvaVar = ((TwoStepVerificationActivity) this.b).c;
                if (editable.length() > 0) {
                    z8 = true;
                }
                fvaVar.a(z8, true);
                return;
            case 24:
                fmc fmcVar = (fmc) this.b;
                String obj8 = fmcVar.L.getText().toString();
                gmc gmcVar = fmcVar.M;
                if (gmcVar.j1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = gmcVar.j1.getAdapter().b();
                }
                gmcVar.B0(obj8);
                if (TextUtils.isEmpty(obj8) && (xc9Var = gmcVar.j1) != null) {
                    jg9 adapter = xc9Var.getAdapter();
                    dg9 dg9Var = gmcVar.l1;
                    if (adapter != dg9Var) {
                        xc9 xc9Var2 = gmcVar.j1;
                        xc9Var2.X1 = false;
                        xc9Var2.Y1 = false;
                        xc9Var2.setAdapter(dg9Var);
                        xc9 xc9Var3 = gmcVar.j1;
                        xc9Var3.X1 = true;
                        xc9Var3.Y1 = false;
                        if (b2 == 0) {
                            gmcVar.E0(0);
                        }
                    }
                }
                gmcVar.q1.setVisibility(0);
                return;
            case 25:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    kmc kmcVar = usersSelectActivity.h;
                    boolean z9 = kmcVar.n;
                    if (!z9) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z9) {
                            kmcVar.n = true;
                            kmcVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(ii6.M0(2131747813, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.O = false;
                usersSelectActivity.N = false;
                kmc kmcVar2 = usersSelectActivity.h;
                if (kmcVar2.n) {
                    kmcVar2.n = false;
                    kmcVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(ii6.M0(2131747869, null));
                return;
            case 26:
                hyc hycVar = (hyc) this.b;
                hycVar.n = editable.toString();
                yxc yxcVar = hycVar.O;
                if (yxcVar != null) {
                    yxcVar.invalidate();
                    return;
                }
                return;
            case 27:
                return;
            case 28:
                ((v4d) this.b).D0();
                return;
            default:
                final d5d d5dVar = (d5d) this.b;
                ArrayList arrayList3 = d5dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = d5dVar.L;
                if (runnable != null) {
                    bm.r(runnable);
                    d5dVar.L = null;
                }
                if (d5dVar.F != 0) {
                    d5dVar.getConnectionsManager().cancelRequest(d5dVar.F, true);
                    d5dVar.F = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim3)) {
                    str4 = trim3;
                } else {
                    str4 = null;
                }
                d5dVar.y = str4;
                if (str4 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str6 = lowerCase2;
                    }
                }
                d5dVar.E = str6;
                final int i16 = d5dVar.K + 1;
                d5dVar.K = i16;
                if (!TextUtils.isEmpty(trim3) && d5dVar.y == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                d5dVar.M = z6;
                d5dVar.x.g(null, true, false, false, false, 0L, false, 0, i16);
                o61 o61Var = d5dVar.a0;
                if (o61Var != null) {
                    if (d5dVar.y != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    o61Var.setEnabled(z7);
                }
                if (!TextUtils.isEmpty(trim3) && d5dVar.y == null && d5dVar.E == null) {
                    d5dVar.k0(trim3);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            d5d d5dVar2 = d5dVar;
                            switch (b3) {
                                case 0:
                                    d5dVar2.h0(i16, trim3);
                                    return;
                                default:
                                    d5dVar2.L = null;
                                    q4a q4aVar = d5dVar2.x;
                                    int i17 = i16;
                                    q4aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i17, 0L, new qmc(d5dVar2, i17, (byte) 7));
                                    return;
                            }
                        }
                    };
                    d5dVar.L = runnable2;
                    bm.g3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    d5dVar.a.h3.O(true);
                    final String str16 = d5dVar.E;
                    if (str16 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                d5d d5dVar2 = d5dVar;
                                switch (b3) {
                                    case 0:
                                        d5dVar2.h0(i16, str16);
                                        return;
                                    default:
                                        d5dVar2.L = null;
                                        q4a q4aVar = d5dVar2.x;
                                        int i17 = i16;
                                        q4aVar.h(str16, true, false, false, false, false, 0L, false, 0, i17, 0L, new qmc(d5dVar2, i17, (byte) 7));
                                        return;
                                }
                            }
                        };
                        d5dVar.L = runnable3;
                        bm.g3(runnable3, 300L);
                    }
                }
                d5dVar.q0(true);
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
                rm6 rm6Var = (rm6) obj;
                om6 om6Var = rm6Var.y;
                if (rm6Var.x) {
                    rm6Var.removeCallbacks(om6Var);
                    om6Var.run();
                    return;
                }
                return;
            case 1:
                pn6 pn6Var = (pn6) obj;
                cn6 cn6Var = pn6Var.u0;
                if (pn6Var.t0) {
                    pn6Var.removeCallbacks(cn6Var);
                    cn6Var.run();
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
                u78 u78Var = (u78) obj;
                LinkedList linkedList = u78Var.W;
                LinkedList linkedList2 = u78Var.V;
                Drawable drawable = u78Var.a;
                if (drawable instanceof yn7) {
                    yn7 yn7Var = (yn7) drawable;
                    yn7Var.A = null;
                    yn7Var.A();
                    float f = yn7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        yn7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        yn7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            u78Var.a(yn7Var);
                            return;
                        }
                        linkedList2.offer(new iy6(this, z, yn7Var, (byte) 7));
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
                cva cvaVar = (cva) obj;
                cvaVar.s();
                searchListener = cvaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(cvaVar.s);
                    return;
                }
                return;
            case 17:
            case 18:
            case 19:
                return;
            case 20:
                h1c h1cVar = (h1c) obj;
                if (!h1cVar.G) {
                    h1cVar.a0(h1cVar.a.getText().toString(), false);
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
                ((vzc) obj).a(charSequence.toString());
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
