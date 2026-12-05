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
public final class am6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public am6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        d03 d03Var;
        boolean z2;
        d03 d03Var2;
        wj j;
        String str2;
        ?? r6;
        d03 d03Var3;
        d03 d03Var4;
        boolean z3;
        boolean z4;
        int i;
        float f;
        String str3;
        boolean z5;
        fkc fkcVar;
        ?? r3;
        wj j2;
        String obj;
        int indexOf;
        fkc fkcVar2;
        int b2;
        y2a y2aVar;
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
                cm6 cm6Var = (cm6) this.b;
                HashMap hashMap = cm6Var.I;
                ArrayList arrayList = cm6Var.H;
                zl6 zl6Var = cm6Var.a;
                ?? r5 = cm6Var.b;
                if (!cm6Var.L) {
                    cm6Var.L = true;
                    String i4 = nd8.i(zl6Var.getText().toString(), false);
                    zl6Var.setText(i4);
                    if (i4.length() == 0) {
                        cm6.n(cm6Var, null);
                        r5.setHintText(null);
                        cm6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i4.length() > 4) {
                            while (true) {
                                if (i2 >= i3) {
                                    String substring = i4.substring(0, i2);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i3) {
                                            String string = kh7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            d03Var2 = (d03) cq1.n(i3, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj2 = arrayList.get(i5);
                                                    i5++;
                                                    r13 = (d03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                        d03Var2 = r13;
                                                    }
                                                }
                                            }
                                        } else {
                                            d03Var2 = (d03) list.get(0);
                                        }
                                    } else {
                                        d03Var2 = r13;
                                    }
                                    if (d03Var2 != null) {
                                        zl6Var.setText(substring);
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
                                zl6Var.setText(i4);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        d03 d03Var5 = null;
                        while (i7 < size2) {
                            Object obj3 = arrayList.get(i7);
                            i7++;
                            d03 d03Var6 = (d03) obj3;
                            if (d03Var6.c.startsWith(i4)) {
                                int i8 = i6 + 1;
                                if (d03Var6.c.equals(i4)) {
                                    if (d03Var5 == null || !d03Var5.c.equals(d03Var6.c)) {
                                        i6 = i8;
                                    }
                                    d03Var5 = d03Var6;
                                } else {
                                    i6 = i8;
                                }
                            }
                        }
                        if (i6 == 1 && d03Var5 != null && str == null) {
                            str = i4.substring(d03Var5.c.length()) + r5.getText().toString();
                            i4 = d03Var5.c;
                            zl6Var.setText(i4);
                        }
                        List list2 = (List) hashMap.get(i4);
                        if (list2 == null) {
                            b = 0;
                            d03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = kh7.e1().getString("phone_code_last_matched_" + i4, null);
                            d03 d03Var7 = (d03) cq1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (i9 < size3) {
                                    Object obj4 = arrayList.get(i9);
                                    i9++;
                                    d03 d03Var8 = (d03) obj4;
                                    if (Objects.equals(d03Var8.d, string2)) {
                                        d03Var = d03Var8;
                                        b = 0;
                                    }
                                }
                            }
                            d03Var = d03Var7;
                            b = 0;
                        } else {
                            b = 0;
                            d03Var = (d03) list2.get(0);
                        }
                        if (d03Var != null) {
                            cm6Var.K = true;
                            cm6Var.G = d03Var;
                            cm6Var.u(i4, d03Var);
                            cm6Var.F = b;
                        } else {
                            cm6.n(cm6Var, null);
                            r5.setHintText(null);
                            cm6Var.F = (byte) 2;
                        }
                        if (!z) {
                            zl6Var.setSelection(zl6Var.getText().length());
                        }
                        if (str != null) {
                            r5.requestFocus();
                            r5.setText(str);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    cm6Var.L = z2;
                    return;
                }
                return;
            case 1:
                xj xjVar = xj.a;
                pb7 pb7Var = (pb7) this.b;
                EditTextBoldCursor editTextBoldCursor = pb7Var.l1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = wj.i(editable.toString(), xjVar);
                } else {
                    j = wj.j(0L, xjVar);
                }
                pb7Var.B0(j, false, false, true);
                pb7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 2:
                eq7 eq7Var = (eq7) this.b;
                HashMap hashMap2 = eq7Var.r1;
                ArrayList arrayList2 = eq7Var.q1;
                if (!eq7Var.t1) {
                    eq7Var.t1 = true;
                    String i10 = nd8.i(eq7Var.D1.getText().toString(), false);
                    eq7Var.D1.setText(i10);
                    if (i10.length() == 0) {
                        eq7Var.A0(null);
                        eq7Var.F1.setHintText((String) null);
                    } else {
                        if (i10.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring2 = i10.substring(0, i2);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        d03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = kh7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        d03Var4 = (d03) cq1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size4) {
                                                    Object obj5 = arrayList2.get(i11);
                                                    i11++;
                                                    d03 d03Var9 = (d03) obj5;
                                                    if (Objects.equals(d03Var9.d, string3)) {
                                                        d03Var4 = d03Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        d03Var4 = (d03) list3.get(0);
                                    }
                                    if (d03Var4 != null) {
                                        eq7Var.D1.setText(substring2);
                                        str2 = i10.substring(i2) + eq7Var.F1.getText().toString();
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
                                str2 = i10.substring(1) + eq7Var.F1.getText().toString();
                                dq7 dq7Var = eq7Var.D1;
                                i10 = i10.substring(0, 1);
                                dq7Var.setText(i10);
                            }
                        } else {
                            str2 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        d03 d03Var10 = null;
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj6 = arrayList2.get(i13);
                            i13++;
                            d03 d03Var11 = (d03) obj6;
                            if (d03Var11.c.startsWith(i10)) {
                                i12++;
                                if (d03Var11.c.equals(i10)) {
                                    d03Var10 = d03Var11;
                                }
                            }
                        }
                        if (i12 == 1 && d03Var10 != null && str2 == null) {
                            str2 = i10.substring(d03Var10.c.length()) + eq7Var.F1.getText().toString();
                            dq7 dq7Var2 = eq7Var.D1;
                            String str7 = d03Var10.c;
                            dq7Var2.setText(str7);
                            i10 = str7;
                        }
                        List list4 = (List) hashMap2.get(i10);
                        if (list4 == null) {
                            d03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = kh7.e1().getString("phone_code_last_matched_" + i10, null);
                            d03Var3 = (d03) cq1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < size6) {
                                        Object obj7 = arrayList2.get(i14);
                                        i14++;
                                        d03 d03Var12 = (d03) obj7;
                                        if (Objects.equals(d03Var12.d, string4)) {
                                            d03Var3 = d03Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            d03Var3 = (d03) list4.get(0);
                        }
                        if (d03Var3 != null) {
                            eq7Var.v1 = true;
                            eq7Var.B0(i10, d03Var3);
                        } else {
                            eq7Var.A0(null);
                            eq7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            dq7 dq7Var3 = eq7Var.D1;
                            dq7Var3.setSelection(dq7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            eq7Var.F1.requestFocus();
                            eq7Var.F1.setText(str2);
                            dq7 dq7Var4 = eq7Var.F1;
                            dq7Var4.setSelection(dq7Var4.length());
                        }
                    }
                    eq7Var.t1 = false;
                    eq7Var.G0();
                    return;
                }
                return;
            case 3:
                lr7 lr7Var = (lr7) this.b;
                if (lr7Var.N) {
                    lr7Var.F1(editable.toString().trim());
                    return;
                }
                return;
            case 4:
                vz7 vz7Var = (vz7) this.b;
                if (editable != null) {
                    str5 = editable.toString();
                }
                int indexOf2 = str5.indexOf(46);
                if (!vz7Var.s1 && indexOf2 >= 0 && (str5.length() - indexOf2) - 1 > 2) {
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
                vz7Var.y0(j3);
                return;
            case 5:
                n58 n58Var = (n58) this.b;
                if (n58Var.r.length() == 4 && tla.p == 0) {
                    n58Var.n(false);
                    return;
                }
                return;
            case 6:
                qf8 qf8Var = ((sf8) this.b).t0;
                if (qf8Var != null) {
                    qf8Var.l(editable);
                    return;
                }
                return;
            case 7:
                kn8 kn8Var = (kn8) this.b;
                int length = kn8Var.a.getText().length();
                dn0 dn0Var = kn8Var.I;
                int i15 = kn8Var.y;
                if (length > (i15 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                dn0Var.a(z3, true);
                dn0 dn0Var2 = kn8Var.J;
                if (length > i15) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                dn0Var2.a(z4, true);
                kn8Var.f.l(Integer.toString(i15 - length), false);
                return;
            case 8:
                t2a t2aVar = (t2a) this.b;
                ImageView imageView = t2aVar.b;
                wt0 wt0Var = t2aVar.d;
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
                t2aVar.a(wt0Var.getText().toString());
                return;
            case 9:
                return;
            case 10:
                x6a x6aVar = (x6a) this.b;
                pz pzVar = x6aVar.h;
                if (pzVar.getText() != null && pl.L3(pzVar.getText(), null).length() != 0) {
                    str3 = pzVar.getText().toString();
                } else {
                    str3 = null;
                }
                x6aVar.G.v(str3, true, true);
                u7a u7aVar = x6aVar.n;
                if (u7aVar != null) {
                    u7aVar.O1(null);
                    x6aVar.n.P1(TextUtils.isEmpty(str3), true);
                }
                if (pzVar != null) {
                    pzVar.clearAnimation();
                    pzVar.animate().translationX(0.0f).setInterpolator(j63.h).start();
                }
                x6aVar.b(false);
                return;
            case 11:
                ((k8a) this.b).h2 = editable.toString();
                k8a k8aVar = (k8a) this.b;
                if (!k8aVar.Q1) {
                    String str8 = k8aVar.m2;
                    String str9 = k8aVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((k8a) this.b).V0();
                        k8a k8aVar2 = (k8a) this.b;
                        String str10 = k8aVar2.h2;
                        if (str10 != null && str10.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        k8aVar2.l2 = z5;
                    }
                    k8a k8aVar3 = (k8a) this.b;
                    String str11 = k8aVar3.x2;
                    String str12 = k8aVar3.h2;
                    if (str12 != null) {
                        str5 = str12;
                    }
                    if (!TextUtils.equals(str11, str5)) {
                        ((k8a) this.b).U0();
                        k8a k8aVar4 = (k8a) this.b;
                        String str13 = k8aVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(kh7.s1(((k8a) this.b).a).n4.S.f)) {
                            z8 = true;
                        }
                        k8aVar4.s2 = z8;
                    }
                    i8a i8aVar = ((k8a) this.b).o2;
                    pl.r(i8aVar);
                    pl.f3(i8aVar, 400L);
                    i8a i8aVar2 = ((k8a) this.b).z2;
                    pl.r(i8aVar2);
                    pl.f3(i8aVar2, 400L);
                }
                ((k8a) this.b).f2.O(true);
                return;
            case 12:
                t9a t9aVar = (t9a) this.b;
                if (!t9aVar.h && (fkcVar = t9aVar.n) != null && editable != null) {
                    fkcVar.a(editable.toString());
                    return;
                }
                return;
            case 13:
                aba abaVar = (aba) this.b;
                EditTextBoldCursor editTextBoldCursor2 = abaVar.i1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = wj.i(editable.toString(), abaVar.u1.a);
                } else {
                    j2 = wj.j(0L, abaVar.u1.a);
                }
                abaVar.z0(j2, false, false, true);
                abaVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 14:
                return;
            case 15:
                chb chbVar = (chb) this.b;
                if (!chbVar.n && (fkcVar2 = chbVar.r) != null && editable != null) {
                    fkcVar2.a(editable.toString());
                    return;
                }
                return;
            case 16:
                jmb jmbVar = (jmb) this.b;
                hmb hmbVar = jmbVar.c;
                if (hmbVar != null && hmbVar.getVisibility() == 0) {
                    jmbVar.e();
                    return;
                }
                return;
            case 17:
                crb crbVar = (crb) this.b;
                if (!crbVar.y) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    vn vnVar = crbVar.n;
                    if (length2 > 16) {
                        vnVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        vnVar.setText("");
                    }
                    fkc fkcVar3 = crbVar.x;
                    if (fkcVar3 != null) {
                        fkcVar3.a(trim);
                    }
                    e97 e97Var = crbVar.r;
                    if (e97Var != null) {
                        e97Var.M1 = true;
                        crbVar.d.z3(e97Var, null, false, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                lyb lybVar = (lyb) this.b;
                if (!lybVar.I) {
                    if (lybVar.a.length() > 0) {
                        String str14 = "https://" + lybVar.getMessagesController().P2 + "/addtheme/" + ((Object) lybVar.a.getText());
                        String a0 = ag6.a0("ThemeHelpLink", null, 2131743775, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, lybVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        lybVar.d.setText(TextUtils.concat(lybVar.H, "\n\n", spannableStringBuilder));
                        return;
                    }
                    lybVar.d.setText(lybVar.H);
                    return;
                }
                return;
            case 19:
                String trim2 = editable.toString().trim();
                k5c k5cVar = (k5c) this.b;
                String str15 = k5cVar.n;
                if (trim2.length() > 0) {
                    str5 = trim2.substring(0, 1).toUpperCase();
                    k5cVar.n = str5;
                } else {
                    k5cVar.n = "";
                }
                if (!str15.equals(str5)) {
                    z66 z66Var = new z66(1, null);
                    z66Var.a(k5cVar.n);
                    nh9 nh9Var = k5cVar.w;
                    if (nh9Var != null) {
                        nh9Var.b(z66Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                z7c z7cVar = (z7c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                z7cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    z7cVar.M = z7cVar.M.substring(1);
                }
                z7cVar.l(true);
                z7cVar.n();
                return;
            case 21:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                jec jecVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    pl.r(jecVar);
                    jecVar.run();
                    return;
                }
                return;
            case 22:
                mjc mjcVar = (mjc) this.b;
                String obj8 = mjcVar.L.getText().toString();
                njc njcVar = mjcVar.M;
                if (njcVar.j1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = njcVar.j1.getAdapter().b();
                }
                njcVar.B0(obj8);
                if (TextUtils.isEmpty(obj8) && (y2aVar = njcVar.j1) != null) {
                    yd9 adapter = y2aVar.getAdapter();
                    sd9 sd9Var = njcVar.l1;
                    if (adapter != sd9Var) {
                        y2a y2aVar2 = njcVar.j1;
                        y2aVar2.X1 = false;
                        y2aVar2.Y1 = false;
                        y2aVar2.setAdapter(sd9Var);
                        y2a y2aVar3 = njcVar.j1;
                        y2aVar3.X1 = true;
                        y2aVar3.Y1 = false;
                        if (b2 == 0) {
                            njcVar.E0(0);
                        }
                    }
                }
                njcVar.q1.setVisibility(0);
                return;
            case 23:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    rjc rjcVar = usersSelectActivity.h;
                    boolean z9 = rjcVar.n;
                    if (!z9) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z9) {
                            rjcVar.n = true;
                            rjcVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(ag6.M0(2131747845, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.O = false;
                usersSelectActivity.N = false;
                rjc rjcVar2 = usersSelectActivity.h;
                if (rjcVar2.n) {
                    rjcVar2.n = false;
                    rjcVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(ag6.M0(2131747901, null));
                return;
            case 24:
                lvc lvcVar = (lvc) this.b;
                lvcVar.n = editable.toString();
                dvc dvcVar = lvcVar.L;
                if (dvcVar != null) {
                    dvcVar.invalidate();
                    return;
                }
                return;
            case 25:
                return;
            case 26:
                ((x1d) this.b).C0();
                return;
            case 27:
                final f2d f2dVar = (f2d) this.b;
                ArrayList arrayList3 = f2dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = f2dVar.L;
                if (runnable != null) {
                    pl.r(runnable);
                    f2dVar.L = null;
                }
                if (f2dVar.F != 0) {
                    f2dVar.getConnectionsManager().cancelRequest(f2dVar.F, true);
                    f2dVar.F = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim3)) {
                    str4 = trim3;
                } else {
                    str4 = null;
                }
                f2dVar.y = str4;
                if (str4 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str6 = lowerCase2;
                    }
                }
                f2dVar.E = str6;
                final int i16 = f2dVar.K + 1;
                f2dVar.K = i16;
                if (!TextUtils.isEmpty(trim3) && f2dVar.y == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                f2dVar.M = z6;
                f2dVar.x.g(null, true, false, false, false, 0L, false, 0, i16);
                b61 b61Var = f2dVar.a0;
                if (b61Var != null) {
                    if (f2dVar.y != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    b61Var.setEnabled(z7);
                }
                if (!TextUtils.isEmpty(trim3) && f2dVar.y == null && f2dVar.E == null) {
                    f2dVar.j0(trim3);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            f2d f2dVar2 = f2dVar;
                            switch (b3) {
                                case 0:
                                    f2dVar2.g0(i16, trim3);
                                    return;
                                default:
                                    f2dVar2.L = null;
                                    j2a j2aVar = f2dVar2.x;
                                    int i17 = i16;
                                    j2aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i17, 0L, new eqc(f2dVar2, i17, (byte) 6));
                                    return;
                            }
                        }
                    };
                    f2dVar.L = runnable2;
                    pl.f3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    f2dVar.a.g3.O(true);
                    final String str16 = f2dVar.E;
                    if (str16 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                f2d f2dVar2 = f2dVar;
                                switch (b3) {
                                    case 0:
                                        f2dVar2.g0(i16, str16);
                                        return;
                                    default:
                                        f2dVar2.L = null;
                                        j2a j2aVar = f2dVar2.x;
                                        int i17 = i16;
                                        j2aVar.h(str16, true, false, false, false, false, 0L, false, 0, i17, 0L, new eqc(f2dVar2, i17, (byte) 6));
                                        return;
                                }
                            }
                        };
                        f2dVar.L = runnable3;
                        pl.f3(runnable3, 300L);
                    }
                }
                f2dVar.p0(true);
                return;
            case 28:
                n2d n2dVar = (n2d) this.b;
                if (n2dVar.K && !TextUtils.equals(editable, n2dVar.L)) {
                    n2dVar.K = false;
                }
                n2dVar.q0();
                return;
            default:
                b3d b3dVar = (b3d) this.b;
                if (b3dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && b3dVar.b()) {
                    b3dVar.setError(false);
                }
                b3dVar.e();
                b3dVar.d();
                if (b3dVar.a.hasFocus()) {
                    b3dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = b3dVar.f;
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
                n58 n58Var = (n58) this.b;
                LinkedList linkedList = n58Var.W;
                LinkedList linkedList2 = n58Var.V;
                Drawable drawable = n58Var.a;
                if (drawable instanceof yl7) {
                    yl7 yl7Var = (yl7) drawable;
                    yl7Var.A = null;
                    yl7Var.z();
                    float f = yl7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        yl7Var.x(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        yl7Var.y();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            n58Var.a(yl7Var);
                            return;
                        }
                        linkedList2.offer(new dw6(this, z, yl7Var, (byte) 7));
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
        o7 searchListener;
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
                nsa nsaVar = (nsa) obj;
                nsaVar.s();
                searchListener = nsaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(nsaVar.s);
                    return;
                }
                return;
            case 15:
            case 16:
            case 17:
                return;
            case 18:
                lyb lybVar = (lyb) obj;
                if (!lybVar.G) {
                    lybVar.Z(lybVar.a.getText().toString(), false);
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
                ((axc) obj).a(charSequence.toString());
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
