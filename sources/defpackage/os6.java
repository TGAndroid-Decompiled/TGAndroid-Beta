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
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UsersSelectActivity;
public final class os6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public os6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        e33 e33Var;
        boolean z2;
        e33 e33Var2;
        jl j;
        String str2;
        ?? r6;
        e33 e33Var3;
        e33 e33Var4;
        boolean z3;
        boolean z4;
        int i;
        float f;
        String str3;
        boolean z5;
        kyc kycVar;
        ?? r3;
        jl j2;
        String obj;
        int indexOf;
        kyc kycVar2;
        int b2;
        bea beaVar;
        float f2 = 0.0f;
        int i2 = 4;
        long j3 = 0;
        String str4 = "";
        ?? r13 = 0;
        jl jlVar = null;
        int i3 = 1;
        boolean z6 = false;
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                dv6 dv6Var = (dv6) this.b;
                HashMap hashMap = dv6Var.L;
                ArrayList arrayList = dv6Var.K;
                bv6 bv6Var = dv6Var.a;
                ?? r5 = dv6Var.b;
                if (!dv6Var.O) {
                    dv6Var.O = true;
                    String i4 = ao8.i(bv6Var.getText().toString(), false);
                    bv6Var.setText(i4);
                    if (i4.length() == 0) {
                        dv6.n(dv6Var, null);
                        r5.setHintText(null);
                        dv6Var.I = (byte) 1;
                        z2 = false;
                    } else {
                        if (i4.length() > 4) {
                            while (true) {
                                if (i2 >= i3) {
                                    String substring = i4.substring(0, i2);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i3) {
                                            String string = pq7.f1().getString("phone_code_last_matched_".concat(substring), r13);
                                            e33Var2 = (e33) ds1.n(i3, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj2 = arrayList.get(i5);
                                                    i5++;
                                                    r13 = (e33) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                        e33Var2 = r13;
                                                    }
                                                }
                                            }
                                        } else {
                                            e33Var2 = (e33) list.get(0);
                                        }
                                    } else {
                                        e33Var2 = r13;
                                    }
                                    if (e33Var2 != null) {
                                        bv6Var.setText(substring);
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
                                bv6Var.setText(i4);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        e33 e33Var5 = null;
                        while (i7 < size2) {
                            Object obj3 = arrayList.get(i7);
                            i7++;
                            e33 e33Var6 = (e33) obj3;
                            if (e33Var6.c.startsWith(i4)) {
                                int i8 = i6 + 1;
                                if (e33Var6.c.equals(i4)) {
                                    if (e33Var5 == null || !e33Var5.c.equals(e33Var6.c)) {
                                        i6 = i8;
                                    }
                                    e33Var5 = e33Var6;
                                } else {
                                    i6 = i8;
                                }
                            }
                        }
                        if (i6 == 1 && e33Var5 != null && str == null) {
                            str = i4.substring(e33Var5.c.length()) + r5.getText().toString();
                            i4 = e33Var5.c;
                            bv6Var.setText(i4);
                        }
                        List list2 = (List) hashMap.get(i4);
                        if (list2 == null) {
                            b = 0;
                            e33Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = pq7.f1().getString("phone_code_last_matched_" + i4, null);
                            e33 e33Var7 = (e33) ds1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (i9 < size3) {
                                    Object obj4 = arrayList.get(i9);
                                    i9++;
                                    e33 e33Var8 = (e33) obj4;
                                    if (Objects.equals(e33Var8.d, string2)) {
                                        e33Var = e33Var8;
                                        b = 0;
                                    }
                                }
                            }
                            e33Var = e33Var7;
                            b = 0;
                        } else {
                            b = 0;
                            e33Var = (e33) list2.get(0);
                        }
                        if (e33Var != null) {
                            dv6Var.N = true;
                            dv6Var.J = e33Var;
                            dv6Var.u(i4, e33Var);
                            dv6Var.I = b;
                        } else {
                            dv6.n(dv6Var, null);
                            r5.setHintText(null);
                            dv6Var.I = (byte) 2;
                        }
                        if (!z) {
                            bv6Var.setSelection(bv6Var.getText().length());
                        }
                        if (str != null) {
                            r5.requestFocus();
                            r5.setText(str);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    dv6Var.O = z2;
                    return;
                }
                return;
            case 4:
                kl klVar = kl.a;
                tk7 tk7Var = (tk7) this.b;
                EditTextBoldCursor editTextBoldCursor = tk7Var.o1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = jl.i(editable.toString(), klVar);
                } else {
                    j = jl.j(0L, klVar);
                }
                tk7Var.C0(j, false, false, true);
                tk7Var.n1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 5:
                vz7 vz7Var = (vz7) this.b;
                HashMap hashMap2 = vz7Var.u1;
                ArrayList arrayList2 = vz7Var.t1;
                if (!vz7Var.w1) {
                    vz7Var.w1 = true;
                    String i10 = ao8.i(vz7Var.G1.getText().toString(), false);
                    vz7Var.G1.setText(i10);
                    if (i10.length() == 0) {
                        vz7Var.B0(null);
                        vz7Var.I1.setHintText((String) null);
                    } else {
                        if (i10.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring2 = i10.substring(0, i2);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        e33Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = pq7.f1().getString("phone_code_last_matched_".concat(substring2), null);
                                        e33Var4 = (e33) ds1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size4) {
                                                    Object obj5 = arrayList2.get(i11);
                                                    i11++;
                                                    e33 e33Var9 = (e33) obj5;
                                                    if (Objects.equals(e33Var9.d, string3)) {
                                                        e33Var4 = e33Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        e33Var4 = (e33) list3.get(0);
                                    }
                                    if (e33Var4 != null) {
                                        vz7Var.G1.setText(substring2);
                                        str2 = i10.substring(i2) + vz7Var.I1.getText().toString();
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
                                str2 = i10.substring(1) + vz7Var.I1.getText().toString();
                                uz7 uz7Var = vz7Var.G1;
                                i10 = i10.substring(0, 1);
                                uz7Var.setText(i10);
                            }
                        } else {
                            str2 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        e33 e33Var10 = null;
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj6 = arrayList2.get(i13);
                            i13++;
                            e33 e33Var11 = (e33) obj6;
                            if (e33Var11.c.startsWith(i10)) {
                                i12++;
                                if (e33Var11.c.equals(i10)) {
                                    e33Var10 = e33Var11;
                                }
                            }
                        }
                        if (i12 == 1 && e33Var10 != null && str2 == null) {
                            str2 = i10.substring(e33Var10.c.length()) + vz7Var.I1.getText().toString();
                            uz7 uz7Var2 = vz7Var.G1;
                            String str5 = e33Var10.c;
                            uz7Var2.setText(str5);
                            i10 = str5;
                        }
                        List list4 = (List) hashMap2.get(i10);
                        if (list4 == null) {
                            e33Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = pq7.f1().getString("phone_code_last_matched_" + i10, null);
                            e33Var3 = (e33) ds1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < size6) {
                                        Object obj7 = arrayList2.get(i14);
                                        i14++;
                                        e33 e33Var12 = (e33) obj7;
                                        if (Objects.equals(e33Var12.d, string4)) {
                                            e33Var3 = e33Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            e33Var3 = (e33) list4.get(0);
                        }
                        if (e33Var3 != null) {
                            vz7Var.y1 = true;
                            vz7Var.C0(i10, e33Var3);
                        } else {
                            vz7Var.B0(null);
                            vz7Var.I1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            uz7 uz7Var3 = vz7Var.G1;
                            uz7Var3.setSelection(uz7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            vz7Var.I1.requestFocus();
                            vz7Var.I1.setText(str2);
                            uz7 uz7Var4 = vz7Var.I1;
                            uz7Var4.setSelection(uz7Var4.length());
                        }
                    }
                    vz7Var.w1 = false;
                    vz7Var.H0();
                    return;
                }
                return;
            case 6:
                c18 c18Var = (c18) this.b;
                if (c18Var.Q) {
                    c18Var.T1(editable.toString().trim());
                    return;
                }
                return;
            case 7:
                fa8 fa8Var = (fa8) this.b;
                if (editable != null) {
                    str4 = editable.toString();
                }
                int indexOf2 = str4.indexOf(46);
                if (!fa8Var.v1 && indexOf2 >= 0 && (str4.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str4.length());
                    return;
                }
                if (str4.isEmpty() || ".".equals(str4)) {
                    z6 = true;
                }
                if (!z6) {
                    jlVar = jl.i(str4, kl.b);
                }
                if (!z6) {
                    if (jlVar == null) {
                        editable.delete(str4.length() - 1, str4.length());
                        return;
                    }
                    j3 = jlVar.b;
                }
                fa8Var.z0(j3);
                return;
            case 8:
                ag8 ag8Var = (ag8) this.b;
                if (ag8Var.r.length() == 4 && yxa.p == 0) {
                    ag8Var.n(false);
                    return;
                }
                return;
            case 9:
                eq8 eq8Var = ((gq8) this.b).w0;
                if (eq8Var != null) {
                    eq8Var.s(editable);
                    return;
                }
                return;
            case 10:
                yx8 yx8Var = (yx8) this.b;
                int length = yx8Var.a.getText().length();
                fp0 fp0Var = yx8Var.L;
                int i15 = yx8Var.y;
                if (length > (i15 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                fp0Var.a(z3, true);
                fp0 fp0Var2 = yx8Var.M;
                if (length > i15) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                fp0Var2.a(z4, true);
                yx8Var.f.l(Integer.toString(i15 - length), false);
                return;
            case 11:
                iea ieaVar = (iea) this.b;
                ImageView imageView = ieaVar.b;
                ad adVar = ieaVar.d;
                if (adVar.length() > 0) {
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
                ieaVar.a(adVar.getText().toString());
                return;
            case 12:
                return;
            case 13:
                pia piaVar = (pia) this.b;
                g10 g10Var = piaVar.h;
                if (g10Var.getText() != null && cn.N3(g10Var.getText(), null).length() != 0) {
                    str3 = g10Var.getText().toString();
                } else {
                    str3 = null;
                }
                piaVar.J.u(str3, true, true);
                mja mjaVar = piaVar.n;
                if (mjaVar != null) {
                    mjaVar.Q1(null);
                    piaVar.n.R1(TextUtils.isEmpty(str3), true);
                }
                if (g10Var != null) {
                    g10Var.clearAnimation();
                    g10Var.animate().translationX(0.0f).setInterpolator(m93.h).start();
                }
                piaVar.b(false);
                return;
            case 14:
                ((cka) this.b).k2 = editable.toString();
                cka ckaVar = (cka) this.b;
                if (!ckaVar.T1) {
                    String str6 = ckaVar.p2;
                    String str7 = ckaVar.k2;
                    if (str7 == null) {
                        str7 = "";
                    }
                    if (!TextUtils.equals(str6, str7)) {
                        ((cka) this.b).W0();
                        cka ckaVar2 = (cka) this.b;
                        String str8 = ckaVar2.k2;
                        if (str8 != null && str8.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ckaVar2.o2 = z5;
                    }
                    cka ckaVar3 = (cka) this.b;
                    String str9 = ckaVar3.A2;
                    String str10 = ckaVar3.k2;
                    if (str10 != null) {
                        str4 = str10;
                    }
                    if (!TextUtils.equals(str9, str4)) {
                        ((cka) this.b).V0();
                        cka ckaVar4 = (cka) this.b;
                        String str11 = ckaVar4.k2;
                        if (str11 != null && str11.length() > 3 && !TextUtils.isEmpty(pq7.v1(((cka) this.b).a).r4.X.f)) {
                            z6 = true;
                        }
                        ckaVar4.v2 = z6;
                    }
                    zja zjaVar = ((cka) this.b).r2;
                    cn.r(zjaVar);
                    cn.h3(zjaVar, 400L);
                    zja zjaVar2 = ((cka) this.b).C2;
                    cn.r(zjaVar2);
                    cn.h3(zjaVar2, 400L);
                }
                ((cka) this.b).i2.O(true);
                return;
            case 15:
                ola olaVar = (ola) this.b;
                if (!olaVar.h && (kycVar = olaVar.n) != null && editable != null) {
                    kycVar.a(editable.toString());
                    return;
                }
                return;
            case 16:
                uma umaVar = (uma) this.b;
                EditTextBoldCursor editTextBoldCursor2 = umaVar.l1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = jl.i(editable.toString(), umaVar.x1.a);
                } else {
                    j2 = jl.j(0L, umaVar.x1.a);
                }
                umaVar.A0(j2, false, false, true);
                umaVar.k1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 17:
                return;
            case 18:
                ttb ttbVar = (ttb) this.b;
                if (!ttbVar.n && (kycVar2 = ttbVar.r) != null && editable != null) {
                    kycVar2.a(editable.toString());
                    return;
                }
                return;
            case 19:
                izb izbVar = (izb) this.b;
                gzb gzbVar = izbVar.c;
                if (gzbVar != null && gzbVar.getVisibility() == 0) {
                    izbVar.e();
                    return;
                }
                return;
            case 20:
                b4c b4cVar = (b4c) this.b;
                if (!b4cVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    kp kpVar = b4cVar.h;
                    if (length2 > 16) {
                        kpVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        kpVar.setText("");
                    }
                    kyc kycVar3 = b4cVar.w;
                    if (kycVar3 != null) {
                        kycVar3.a(trim);
                    }
                    fi7 fi7Var = b4cVar.n;
                    if (fi7Var != null) {
                        fi7Var.M1 = true;
                        b4cVar.c.L3(fi7Var, null, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                qbc qbcVar = (qbc) this.b;
                if (!qbcVar.L) {
                    if (qbcVar.a.length() > 0) {
                        String str12 = "https://" + qbcVar.getMessagesController().S2 + "/addtheme/" + ((Object) qbcVar.a.getText());
                        String a0 = xo6.a0("ThemeHelpLink", null, 2131743627, str12);
                        int indexOf3 = a0.indexOf(str12);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new q1((byte) 8, str12, qbcVar), indexOf3, str12.length() + indexOf3, 33);
                        }
                        qbcVar.d.setText(TextUtils.concat(qbcVar.K, "\n\n", spannableStringBuilder));
                        return;
                    }
                    qbcVar.d.setText(qbcVar.K);
                    return;
                }
                return;
            case 22:
                String trim2 = editable.toString().trim();
                wic wicVar = (wic) this.b;
                String str13 = wicVar.n;
                if (trim2.length() > 0) {
                    str4 = trim2.substring(0, 1).toUpperCase();
                    wicVar.n = str4;
                } else {
                    wicVar.n = "";
                }
                if (!str13.equals(str4)) {
                    xf6 xf6Var = new xf6(1, null);
                    xf6Var.a(wicVar.n);
                    ps9 ps9Var = wicVar.w;
                    if (ps9Var != null) {
                        ps9Var.b(xf6Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                jlc jlcVar = (jlc) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                jlcVar.P = lowerCase;
                if (lowerCase.startsWith("@")) {
                    jlcVar.P = jlcVar.P.substring(1);
                }
                jlcVar.l(true);
                jlcVar.n();
                return;
            case 24:
                y4b y4bVar = ((TwoStepVerificationActivity) this.b).c;
                if (editable.length() > 0) {
                    z6 = true;
                }
                y4bVar.a(z6, true);
                return;
            case 25:
                qxc qxcVar = (qxc) this.b;
                String obj8 = qxcVar.O.getText().toString();
                rxc rxcVar = qxcVar.P;
                if (rxcVar.m1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = rxcVar.m1.getAdapter().b();
                }
                rxcVar.C0(obj8);
                if (TextUtils.isEmpty(obj8) && (beaVar = rxcVar.m1) != null) {
                    zo9 adapter = beaVar.getAdapter();
                    to9 to9Var = rxcVar.o1;
                    if (adapter != to9Var) {
                        bea beaVar2 = rxcVar.m1;
                        beaVar2.a2 = false;
                        beaVar2.b2 = false;
                        beaVar2.setAdapter(to9Var);
                        bea beaVar3 = rxcVar.m1;
                        beaVar3.a2 = true;
                        beaVar3.b2 = false;
                        if (b2 == 0) {
                            rxcVar.F0(0);
                        }
                    }
                }
                rxcVar.t1.setVisibility(0);
                return;
            case 26:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    vxc vxcVar = usersSelectActivity.h;
                    boolean z7 = vxcVar.n;
                    if (!z7) {
                        usersSelectActivity.R = true;
                        usersSelectActivity.Q = true;
                        if (!z7) {
                            vxcVar.n = true;
                            vxcVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(xo6.M0(2131747733, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.R = false;
                usersSelectActivity.Q = false;
                vxc vxcVar2 = usersSelectActivity.h;
                if (vxcVar2.n) {
                    vxcVar2.n = false;
                    vxcVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(xo6.M0(2131747789, null));
                return;
            case 27:
                ebd ebdVar = (ebd) this.b;
                ebdVar.n = editable.toString();
                vad vadVar = ebdVar.R;
                if (vadVar != null) {
                    vadVar.invalidate();
                    return;
                }
                return;
            case 28:
                return;
            default:
                ((thd) this.b).K0();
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
                ps6 ps6Var = (ps6) obj;
                is6 is6Var = ps6Var.W;
                if (ps6Var.V) {
                    ps6Var.removeCallbacks(is6Var);
                    is6Var.run();
                    return;
                }
                return;
            case 1:
                it6 it6Var = (it6) obj;
                gt6 gt6Var = it6Var.y;
                if (it6Var.x) {
                    it6Var.removeCallbacks(gt6Var);
                    gt6Var.run();
                    return;
                }
                return;
            case 2:
                iu6 iu6Var = (iu6) obj;
                ut6 ut6Var = iu6Var.x0;
                if (iu6Var.w0) {
                    iu6Var.removeCallbacks(ut6Var);
                    ut6Var.run();
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return;
            case 8:
                ag8 ag8Var = (ag8) obj;
                LinkedList linkedList = ag8Var.c0;
                LinkedList linkedList2 = ag8Var.b0;
                Drawable drawable = ag8Var.a;
                if (drawable instanceof dv7) {
                    dv7 dv7Var = (dv7) drawable;
                    dv7Var.A = null;
                    dv7Var.A();
                    float f = dv7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        dv7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        dv7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            ag8Var.a(dv7Var);
                            return;
                        }
                        linkedList2.offer(new f57(this, z, dv7Var, (byte) 8));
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
            case 11:
                return;
            case 12:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.J.getText();
                searchView.s0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.u(!isEmpty);
                if (searchView.r0 && !searchView.k0 && isEmpty) {
                    searchView.O.setVisibility(8);
                } else {
                    i4 = 8;
                }
                searchView.Q.setVisibility(i4);
                searchView.q();
                searchView.t();
                charSequence.toString();
                return;
            case 13:
            case 14:
            case 15:
            case 16:
                return;
            case 17:
                v4b v4bVar = (v4b) obj;
                v4bVar.t();
                searchListener = v4bVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(v4bVar.s);
                    return;
                }
                return;
            case 18:
            case 19:
            case 20:
                return;
            case 21:
                qbc qbcVar = (qbc) obj;
                if (!qbcVar.J) {
                    qbcVar.g0(qbcVar.a.getText().toString(), false);
                    return;
                }
                return;
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
                return;
            case 28:
                ((ucd) obj).a(charSequence.toString());
                return;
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

    private final void f(Editable editable) {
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
