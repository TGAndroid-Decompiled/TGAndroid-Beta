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
public final class ql6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public ql6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        e03 e03Var;
        boolean z2;
        e03 e03Var2;
        wj j;
        String str2;
        ?? r6;
        e03 e03Var3;
        e03 e03Var4;
        boolean z3;
        boolean z4;
        int i;
        float f;
        String str3;
        boolean z5;
        qic qicVar;
        ?? r3;
        wj j2;
        String obj;
        int indexOf;
        qic qicVar2;
        int b2;
        s1a s1aVar;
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
        wj wjVar = null;
        int i3 = 1;
        boolean z8 = false;
        switch (this.a) {
            case 0:
                sl6 sl6Var = (sl6) this.b;
                HashMap hashMap = sl6Var.I;
                ArrayList arrayList = sl6Var.H;
                pl6 pl6Var = sl6Var.a;
                ?? r5 = sl6Var.b;
                if (!sl6Var.L) {
                    sl6Var.L = true;
                    String i4 = fc8.i(pl6Var.getText().toString(), false);
                    pl6Var.setText(i4);
                    if (i4.length() == 0) {
                        sl6.n(sl6Var, null);
                        r5.setHintText(null);
                        sl6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i4.length() > 4) {
                            while (true) {
                                if (i2 >= i3) {
                                    String substring = i4.substring(0, i2);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i3) {
                                            String string = ah7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            e03Var2 = (e03) dq1.n(i3, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj2 = arrayList.get(i5);
                                                    i5++;
                                                    r13 = (e03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                        e03Var2 = r13;
                                                    }
                                                }
                                            }
                                        } else {
                                            e03Var2 = (e03) list.get(0);
                                        }
                                    } else {
                                        e03Var2 = r13;
                                    }
                                    if (e03Var2 != null) {
                                        pl6Var.setText(substring);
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
                                pl6Var.setText(i4);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        e03 e03Var5 = null;
                        while (i7 < size2) {
                            Object obj3 = arrayList.get(i7);
                            i7++;
                            e03 e03Var6 = (e03) obj3;
                            if (e03Var6.c.startsWith(i4)) {
                                int i8 = i6 + 1;
                                if (e03Var6.c.equals(i4)) {
                                    if (e03Var5 == null || !e03Var5.c.equals(e03Var6.c)) {
                                        i6 = i8;
                                    }
                                    e03Var5 = e03Var6;
                                } else {
                                    i6 = i8;
                                }
                            }
                        }
                        if (i6 == 1 && e03Var5 != null && str == null) {
                            str = i4.substring(e03Var5.c.length()) + r5.getText().toString();
                            i4 = e03Var5.c;
                            pl6Var.setText(i4);
                        }
                        List list2 = (List) hashMap.get(i4);
                        if (list2 == null) {
                            b = 0;
                            e03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = ah7.e1().getString("phone_code_last_matched_" + i4, null);
                            e03 e03Var7 = (e03) dq1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (i9 < size3) {
                                    Object obj4 = arrayList.get(i9);
                                    i9++;
                                    e03 e03Var8 = (e03) obj4;
                                    if (Objects.equals(e03Var8.d, string2)) {
                                        e03Var = e03Var8;
                                        b = 0;
                                    }
                                }
                            }
                            e03Var = e03Var7;
                            b = 0;
                        } else {
                            b = 0;
                            e03Var = (e03) list2.get(0);
                        }
                        if (e03Var != null) {
                            sl6Var.K = true;
                            sl6Var.G = e03Var;
                            sl6Var.u(i4, e03Var);
                            sl6Var.F = b;
                        } else {
                            sl6.n(sl6Var, null);
                            r5.setHintText(null);
                            sl6Var.F = (byte) 2;
                        }
                        if (!z) {
                            pl6Var.setSelection(pl6Var.getText().length());
                        }
                        if (str != null) {
                            r5.requestFocus();
                            r5.setText(str);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    sl6Var.L = z2;
                    return;
                }
                return;
            case 1:
                xj xjVar = xj.a;
                eb7 eb7Var = (eb7) this.b;
                EditTextBoldCursor editTextBoldCursor = eb7Var.l1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = wj.i(editable.toString(), xjVar);
                } else {
                    j = wj.j(0L, xjVar);
                }
                eb7Var.B0(j, false, false, true);
                eb7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 2:
                up7 up7Var = (up7) this.b;
                HashMap hashMap2 = up7Var.r1;
                ArrayList arrayList2 = up7Var.q1;
                if (!up7Var.t1) {
                    up7Var.t1 = true;
                    String i10 = fc8.i(up7Var.D1.getText().toString(), false);
                    up7Var.D1.setText(i10);
                    if (i10.length() == 0) {
                        up7Var.A0(null);
                        up7Var.F1.setHintText((String) null);
                    } else {
                        if (i10.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring2 = i10.substring(0, i2);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        e03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = ah7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        e03Var4 = (e03) dq1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size4) {
                                                    Object obj5 = arrayList2.get(i11);
                                                    i11++;
                                                    e03 e03Var9 = (e03) obj5;
                                                    if (Objects.equals(e03Var9.d, string3)) {
                                                        e03Var4 = e03Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        e03Var4 = (e03) list3.get(0);
                                    }
                                    if (e03Var4 != null) {
                                        up7Var.D1.setText(substring2);
                                        str2 = i10.substring(i2) + up7Var.F1.getText().toString();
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
                                str2 = i10.substring(1) + up7Var.F1.getText().toString();
                                tp7 tp7Var = up7Var.D1;
                                i10 = i10.substring(0, 1);
                                tp7Var.setText(i10);
                            }
                        } else {
                            str2 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        e03 e03Var10 = null;
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj6 = arrayList2.get(i13);
                            i13++;
                            e03 e03Var11 = (e03) obj6;
                            if (e03Var11.c.startsWith(i10)) {
                                i12++;
                                if (e03Var11.c.equals(i10)) {
                                    e03Var10 = e03Var11;
                                }
                            }
                        }
                        if (i12 == 1 && e03Var10 != null && str2 == null) {
                            str2 = i10.substring(e03Var10.c.length()) + up7Var.F1.getText().toString();
                            tp7 tp7Var2 = up7Var.D1;
                            String str7 = e03Var10.c;
                            tp7Var2.setText(str7);
                            i10 = str7;
                        }
                        List list4 = (List) hashMap2.get(i10);
                        if (list4 == null) {
                            e03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = ah7.e1().getString("phone_code_last_matched_" + i10, null);
                            e03Var3 = (e03) dq1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < size6) {
                                        Object obj7 = arrayList2.get(i14);
                                        i14++;
                                        e03 e03Var12 = (e03) obj7;
                                        if (Objects.equals(e03Var12.d, string4)) {
                                            e03Var3 = e03Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            e03Var3 = (e03) list4.get(0);
                        }
                        if (e03Var3 != null) {
                            up7Var.v1 = true;
                            up7Var.B0(i10, e03Var3);
                        } else {
                            up7Var.A0(null);
                            up7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            tp7 tp7Var3 = up7Var.D1;
                            tp7Var3.setSelection(tp7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            up7Var.F1.requestFocus();
                            up7Var.F1.setText(str2);
                            tp7 tp7Var4 = up7Var.F1;
                            tp7Var4.setSelection(tp7Var4.length());
                        }
                    }
                    up7Var.t1 = false;
                    up7Var.G0();
                    return;
                }
                return;
            case 3:
                xq7 xq7Var = (xq7) this.b;
                if (xq7Var.N) {
                    xq7Var.j1(editable.toString().trim());
                    return;
                }
                return;
            case 4:
                ny7 ny7Var = (ny7) this.b;
                if (editable != null) {
                    str5 = editable.toString();
                }
                int indexOf2 = str5.indexOf(46);
                if (!ny7Var.s1 && indexOf2 >= 0 && (str5.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str5.length());
                    return;
                }
                if (str5.isEmpty() || ".".equals(str5)) {
                    z8 = true;
                }
                if (!z8) {
                    wjVar = wj.i(str5, xj.b);
                }
                if (!z8) {
                    if (wjVar == null) {
                        editable.delete(str5.length() - 1, str5.length());
                        return;
                    }
                    j3 = wjVar.b;
                }
                ny7Var.y0(j3);
                return;
            case 5:
                e48 e48Var = (e48) this.b;
                if (e48Var.r.length() == 4 && mka.p == 0) {
                    e48Var.n(false);
                    return;
                }
                return;
            case 6:
                ie8 ie8Var = ((ke8) this.b).t0;
                if (ie8Var != null) {
                    ie8Var.j(editable);
                    return;
                }
                return;
            case 7:
                dm8 dm8Var = (dm8) this.b;
                int length = dm8Var.a.getText().length();
                dn0 dn0Var = dm8Var.I;
                int i15 = dm8Var.y;
                if (length > (i15 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                dn0Var.a(z3, true);
                dn0 dn0Var2 = dm8Var.J;
                if (length > i15) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                dn0Var2.a(z4, true);
                dm8Var.f.l(Integer.toString(i15 - length), false);
                return;
            case 8:
                n1a n1aVar = (n1a) this.b;
                ImageView imageView = n1aVar.b;
                wt0 wt0Var = n1aVar.d;
                if (wt0Var.length() > 0) {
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
                n1aVar.a(wt0Var.getText().toString());
                return;
            case 9:
                return;
            case 10:
                p5a p5aVar = (p5a) this.b;
                pz pzVar = p5aVar.h;
                if (pzVar.getText() != null && pl.L3(pzVar.getText(), null).length() != 0) {
                    str3 = pzVar.getText().toString();
                } else {
                    str3 = null;
                }
                p5aVar.G.v(str3, true, true);
                m6a m6aVar = p5aVar.n;
                if (m6aVar != null) {
                    m6aVar.P1(null);
                    p5aVar.n.Q1(TextUtils.isEmpty(str3), true);
                }
                if (pzVar != null) {
                    pzVar.clearAnimation();
                    pzVar.animate().translationX(0.0f).setInterpolator(k63.h).start();
                }
                p5aVar.b(false);
                return;
            case 11:
                ((c7a) this.b).h2 = editable.toString();
                c7a c7aVar = (c7a) this.b;
                if (!c7aVar.Q1) {
                    String str8 = c7aVar.m2;
                    String str9 = c7aVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((c7a) this.b).V0();
                        c7a c7aVar2 = (c7a) this.b;
                        String str10 = c7aVar2.h2;
                        if (str10 != null && str10.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        c7aVar2.l2 = z5;
                    }
                    c7a c7aVar3 = (c7a) this.b;
                    String str11 = c7aVar3.x2;
                    String str12 = c7aVar3.h2;
                    if (str12 != null) {
                        str5 = str12;
                    }
                    if (!TextUtils.equals(str11, str5)) {
                        ((c7a) this.b).U0();
                        c7a c7aVar4 = (c7a) this.b;
                        String str13 = c7aVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(ah7.s1(((c7a) this.b).a).n4.R.f)) {
                            z8 = true;
                        }
                        c7aVar4.s2 = z8;
                    }
                    a7a a7aVar = ((c7a) this.b).o2;
                    pl.r(a7aVar);
                    pl.f3(a7aVar, 400L);
                    a7a a7aVar2 = ((c7a) this.b).z2;
                    pl.r(a7aVar2);
                    pl.f3(a7aVar2, 400L);
                }
                ((c7a) this.b).f2.O(true);
                return;
            case 12:
                m8a m8aVar = (m8a) this.b;
                if (!m8aVar.h && (qicVar = m8aVar.n) != null && editable != null) {
                    qicVar.a(editable.toString());
                    return;
                }
                return;
            case 13:
                s9a s9aVar = (s9a) this.b;
                EditTextBoldCursor editTextBoldCursor2 = s9aVar.i1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = wj.i(editable.toString(), s9aVar.u1.a);
                } else {
                    j2 = wj.j(0L, s9aVar.u1.a);
                }
                s9aVar.z0(j2, false, false, true);
                s9aVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 14:
                return;
            case 15:
                pfb pfbVar = (pfb) this.b;
                if (!pfbVar.n && (qicVar2 = pfbVar.r) != null && editable != null) {
                    qicVar2.a(editable.toString());
                    return;
                }
                return;
            case 16:
                wkb wkbVar = (wkb) this.b;
                ukb ukbVar = wkbVar.c;
                if (ukbVar != null && ukbVar.getVisibility() == 0) {
                    wkbVar.e();
                    return;
                }
                return;
            case 17:
                ppb ppbVar = (ppb) this.b;
                if (!ppbVar.y) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    vn vnVar = ppbVar.n;
                    if (length2 > 16) {
                        vnVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        vnVar.setText("");
                    }
                    qic qicVar3 = ppbVar.x;
                    if (qicVar3 != null) {
                        qicVar3.a(trim);
                    }
                    u87 u87Var = ppbVar.r;
                    if (u87Var != null) {
                        u87Var.M1 = true;
                        ppbVar.d.z3(u87Var, null, false, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                uwb uwbVar = (uwb) this.b;
                if (!uwbVar.I) {
                    if (uwbVar.a.length() > 0) {
                        String str14 = "https://" + uwbVar.getMessagesController().P2 + "/addtheme/" + ((Object) uwbVar.a.getText());
                        String a0 = qf6.a0("ThemeHelpLink", null, 2131743818, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, uwbVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        uwbVar.d.setText(TextUtils.concat(uwbVar.H, "\n\n", spannableStringBuilder));
                        return;
                    }
                    uwbVar.d.setText(uwbVar.H);
                    return;
                }
                return;
            case 19:
                String trim2 = editable.toString().trim();
                w3c w3cVar = (w3c) this.b;
                String str15 = w3cVar.n;
                if (trim2.length() > 0) {
                    str5 = trim2.substring(0, 1).toUpperCase();
                    w3cVar.n = str5;
                } else {
                    w3cVar.n = "";
                }
                if (!str15.equals(str5)) {
                    q66 q66Var = new q66(1, null);
                    q66Var.a(w3cVar.n);
                    ig9 ig9Var = w3cVar.w;
                    if (ig9Var != null) {
                        ig9Var.b(q66Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                l6c l6cVar = (l6c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                l6cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    l6cVar.M = l6cVar.M.substring(1);
                }
                l6cVar.l(true);
                l6cVar.n();
                return;
            case 21:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                ucc uccVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    pl.r(uccVar);
                    uccVar.run();
                    return;
                }
                return;
            case 22:
                xhc xhcVar = (xhc) this.b;
                String obj8 = xhcVar.L.getText().toString();
                yhc yhcVar = xhcVar.M;
                if (yhcVar.j1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = yhcVar.j1.getAdapter().b();
                }
                yhcVar.B0(obj8);
                if (TextUtils.isEmpty(obj8) && (s1aVar = yhcVar.j1) != null) {
                    sc9 adapter = s1aVar.getAdapter();
                    lc9 lc9Var = yhcVar.l1;
                    if (adapter != lc9Var) {
                        s1a s1aVar2 = yhcVar.j1;
                        s1aVar2.X1 = false;
                        s1aVar2.Y1 = false;
                        s1aVar2.setAdapter(lc9Var);
                        s1a s1aVar3 = yhcVar.j1;
                        s1aVar3.X1 = true;
                        s1aVar3.Y1 = false;
                        if (b2 == 0) {
                            yhcVar.E0(0);
                        }
                    }
                }
                yhcVar.q1.setVisibility(0);
                return;
            case 23:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    cic cicVar = usersSelectActivity.h;
                    boolean z9 = cicVar.n;
                    if (!z9) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z9) {
                            cicVar.n = true;
                            cicVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(qf6.M0(2131747885, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.O = false;
                usersSelectActivity.N = false;
                cic cicVar2 = usersSelectActivity.h;
                if (cicVar2.n) {
                    cicVar2.n = false;
                    cicVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(qf6.M0(2131747941, null));
                return;
            case 24:
                wtc wtcVar = (wtc) this.b;
                wtcVar.n = editable.toString();
                otc otcVar = wtcVar.L;
                if (otcVar != null) {
                    otcVar.invalidate();
                    return;
                }
                return;
            case 25:
                return;
            case 26:
                ((k0d) this.b).C0();
                return;
            case 27:
                final s0d s0dVar = (s0d) this.b;
                ArrayList arrayList3 = s0dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = s0dVar.L;
                if (runnable != null) {
                    pl.r(runnable);
                    s0dVar.L = null;
                }
                if (s0dVar.F != 0) {
                    s0dVar.getConnectionsManager().cancelRequest(s0dVar.F, true);
                    s0dVar.F = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim3)) {
                    str4 = trim3;
                } else {
                    str4 = null;
                }
                s0dVar.y = str4;
                if (str4 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str6 = lowerCase2;
                    }
                }
                s0dVar.E = str6;
                final int i16 = s0dVar.K + 1;
                s0dVar.K = i16;
                if (!TextUtils.isEmpty(trim3) && s0dVar.y == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                s0dVar.M = z6;
                s0dVar.x.g(null, true, false, false, false, 0L, false, 0, i16);
                b61 b61Var = s0dVar.a0;
                if (b61Var != null) {
                    if (s0dVar.y != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    b61Var.setEnabled(z7);
                }
                if (!TextUtils.isEmpty(trim3) && s0dVar.y == null && s0dVar.E == null) {
                    s0dVar.j0(trim3);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            s0d s0dVar2 = s0dVar;
                            switch (b3) {
                                case 0:
                                    s0dVar2.g0(i16, trim3);
                                    return;
                                default:
                                    s0dVar2.L = null;
                                    c1a c1aVar = s0dVar2.x;
                                    int i17 = i16;
                                    c1aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i17, 0L, new axc(s0dVar2, i17, (byte) 3));
                                    return;
                            }
                        }
                    };
                    s0dVar.L = runnable2;
                    pl.f3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    s0dVar.a.g3.O(true);
                    final String str16 = s0dVar.E;
                    if (str16 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                s0d s0dVar2 = s0dVar;
                                switch (b3) {
                                    case 0:
                                        s0dVar2.g0(i16, str16);
                                        return;
                                    default:
                                        s0dVar2.L = null;
                                        c1a c1aVar = s0dVar2.x;
                                        int i17 = i16;
                                        c1aVar.h(str16, true, false, false, false, false, 0L, false, 0, i17, 0L, new axc(s0dVar2, i17, (byte) 3));
                                        return;
                                }
                            }
                        };
                        s0dVar.L = runnable3;
                        pl.f3(runnable3, 300L);
                    }
                }
                s0dVar.p0(true);
                return;
            case 28:
                z0d z0dVar = (z0d) this.b;
                if (z0dVar.K && !TextUtils.equals(editable, z0dVar.L)) {
                    z0dVar.K = false;
                }
                z0dVar.q0();
                return;
            default:
                l1d l1dVar = (l1d) this.b;
                if (l1dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && l1dVar.b()) {
                    l1dVar.setError(false);
                }
                l1dVar.e();
                l1dVar.d();
                if (l1dVar.a.hasFocus()) {
                    l1dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = l1dVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                return;
            case 5:
                e48 e48Var = (e48) this.b;
                LinkedList linkedList = e48Var.W;
                LinkedList linkedList2 = e48Var.V;
                Drawable drawable = e48Var.a;
                if (drawable instanceof nl7) {
                    nl7 nl7Var = (nl7) drawable;
                    nl7Var.A = null;
                    nl7Var.z();
                    float f = nl7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        nl7Var.x(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        nl7Var.y();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            e48Var.a(nl7Var);
                            return;
                        }
                        linkedList2.offer(new tv6(this, z, nl7Var, (byte) 7));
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
                            Object obj = arrayList.get(i6);
                            i6++;
                            linkedList2.remove((Runnable) obj);
                        }
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj2 = arrayList2.get(i4);
                            i4++;
                            int intValue = ((Integer) obj2).intValue();
                            if (intValue < linkedList.size()) {
                                linkedList.remove(intValue);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
            case 7:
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
        n7 searchListener;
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
                return;
            case 9:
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
            case 10:
            case 11:
            case 12:
            case 13:
                return;
            case 14:
                bra braVar = (bra) obj;
                braVar.s();
                searchListener = braVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(braVar.s);
                    return;
                }
                return;
            case 15:
            case 16:
            case 17:
                return;
            case 18:
                uwb uwbVar = (uwb) obj;
                if (!uwbVar.G) {
                    uwbVar.Z(uwbVar.a.getText().toString(), false);
                    return;
                }
                return;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
                return;
            case 25:
                ((kvc) obj).a(charSequence.toString());
                return;
            case 26:
            case 27:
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

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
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
