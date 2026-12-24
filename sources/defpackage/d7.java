package defpackage;

import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class d7 implements TextWatcher {
    public final byte a;
    public final Object b;

    public d7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        ib ibVar;
        long j;
        nrb nrbVar;
        Object[] objArr;
        long j2;
        long j3;
        ArrayList arrayList;
        int[] iArr;
        int i;
        int i2;
        boolean z;
        String str;
        float f;
        String str2;
        int i3;
        long j4 = 0;
        float f2 = 0.0f;
        String str3 = null;
        boolean z2 = false;
        boolean z3 = false;
        r14 = false;
        boolean z4 = false;
        int i4 = 0;
        z2 = false;
        z2 = false;
        boolean z5 = true;
        switch (this.a) {
            case 0:
                return;
            case 1:
                String trim = editable.toString().trim();
                fd fdVar = ((bd) this.b).w;
                if (!TextUtils.equals(trim, fdVar.K)) {
                    fdVar.K = trim;
                    cn.r(fdVar.U);
                    cn.h3(fdVar.U, 300L);
                    return;
                }
                return;
            case 2:
                o oVar = (o) this.b;
                if (oVar.l0.d0 && (ibVar = oVar.m0) != null) {
                    if (editable != null) {
                        str3 = editable.toString();
                    }
                    ibVar.setInput(str3);
                    return;
                }
                return;
            case 3:
                wv0 wv0Var = (wv0) this.b;
                jv0 jv0Var = wv0Var.w0;
                TLRPC.TL_payments_starsRevenueStats h = gw0.g(wv0.l0(wv0Var)).h(wv0Var.b, false);
                if (h == null) {
                    j = 0;
                } else {
                    j = h.status.available_balance.amount;
                }
                if (!TextUtils.isEmpty(editable)) {
                    j4 = Long.parseLong(editable.toString());
                }
                wv0Var.c0 = j4;
                if (j4 > j) {
                    wv0Var.c0 = j;
                    wv0Var.a0 = true;
                    wv0Var.d0.setText(Long.toString(j));
                    ad adVar = wv0Var.d0;
                    adVar.setSelection(adVar.getText().length());
                    wv0Var.a0 = false;
                }
                if (wv0Var.c0 != j) {
                    z5 = false;
                }
                wv0Var.b0 = z5;
                cn.r(jv0Var);
                jv0Var.run();
                if (!wv0Var.a0) {
                    wv0Var.b0 = false;
                    return;
                }
                return;
            case 4:
                xe1 xe1Var = (xe1) this.b;
                if (xe1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                xe1Var.F(z2);
                return;
            case 5:
                pf1 pf1Var = (pf1) this.b;
                if (!pf1Var.K0 && pf1Var.J0 && (nrbVar = pf1Var.H0) != null) {
                    nrbVar.c = new SpannableStringBuilder(editable);
                    nrb nrbVar2 = pf1Var.H0;
                    long[] jArr = qrb.L;
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = -1;
                    for (int i6 = 0; i6 <= editable.length(); i6++) {
                        if (i6 != editable.length() && !Character.isWhitespace(editable.charAt(i6))) {
                            if (i5 < 0) {
                                i5 = i6;
                            }
                        } else if (i5 >= 0) {
                            arrayList2.add(Integer.valueOf(i5));
                            arrayList2.add(Integer.valueOf(i6));
                            i5 = -1;
                        }
                    }
                    int size = arrayList2.size() / 2;
                    int[] iArr2 = nrbVar2.d;
                    if (iArr2 != null && iArr2.length == (size << 2)) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j2 = iArr2[2];
                    } else {
                        j2 = nrbVar2.a;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j3 = iArr2[iArr2.length - 1];
                    } else {
                        j3 = nrbVar2.b;
                    }
                    long max = Math.max(j2, j3);
                    int[] iArr3 = new int[size << 2];
                    while (i4 < size) {
                        int i7 = i4 << 2;
                        int i8 = i4 << 1;
                        iArr3[i7] = ((Integer) arrayList2.get(i8)).intValue();
                        iArr3[i7 + 1] = ((Integer) arrayList2.get(i8 + 1)).intValue();
                        int i9 = i7 + 2;
                        if (objArr != null) {
                            arrayList = arrayList2;
                            i = iArr2[i9];
                            iArr = iArr2;
                        } else {
                            arrayList = arrayList2;
                            iArr = iArr2;
                            i = (int) ((((max - j2) * i4) / size) + j2);
                        }
                        iArr3[i9] = i;
                        int i10 = i7 + 3;
                        if (objArr != null) {
                            i2 = iArr[i10];
                        } else {
                            i2 = (int) ((((i4 + 1) * (max - j2)) / size) + j2);
                        }
                        iArr3[i10] = i2;
                        i4++;
                        arrayList2 = arrayList;
                        iArr2 = iArr;
                    }
                    nrbVar2.d = iArr3;
                    pf1Var.H0.e = true;
                    return;
                }
                return;
            case 6:
                ai1 ai1Var = ((uh1) this.b).c;
                if (ai1Var.r.startsWith("@")) {
                    ai1Var.r = ai1Var.r.substring(1);
                }
                if (ai1Var.r.length() > 0) {
                    String str4 = "https://" + pq7.v1(ai1.i0(ai1Var)).S2 + "/" + ai1Var.r;
                    String a0 = xo6.a0("UsernameHelpLink", null, 2131743105, str4);
                    int indexOf = a0.indexOf(str4);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new q1((byte) 1, str4, ai1Var), indexOf, str4.length() + indexOf, 33);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                TextUtils.isEmpty(((k52) this.b).S);
                ((k52) this.b).S = editable.toString().trim();
                cn.r(((k52) this.b).p0);
                if (!TextUtils.isEmpty(((k52) this.b).S)) {
                    k52 k52Var = (k52) this.b;
                    String str5 = k52Var.S;
                    if (str5 != null && str5.length() >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    k52Var.o0 = z;
                    k52 k52Var2 = (k52) this.b;
                    if (!TextUtils.equals(k52Var2.n0, k52Var2.S)) {
                        ((k52) this.b).d0.clear();
                        k52 k52Var3 = (k52) this.b;
                        k52Var3.q0 = 0;
                        k52Var3.r0 = false;
                    }
                    cn.h3(((k52) this.b).p0, 1500L);
                }
                cn.r(((k52) this.b).u0);
                if (!TextUtils.isEmpty(((k52) this.b).S)) {
                    k52 k52Var4 = (k52) this.b;
                    String str6 = k52Var4.S;
                    k52Var4.B0 = (str6 == null || str6.length() < 3 || TextUtils.isEmpty(pq7.v1(((k52) this.b).d.Q2).r4.X.f)) ? false : false;
                    k52 k52Var5 = (k52) this.b;
                    if (!TextUtils.equals(k52Var5.t0, k52Var5.S)) {
                        ((k52) this.b).e0.clear();
                        ((k52) this.b).v0 = false;
                    }
                    cn.h3(((k52) this.b).u0, 1500L);
                }
                ((k52) this.b).g0();
                return;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                n62 n62Var = (n62) this.b;
                if (!isEmpty) {
                    ca4 ca4Var = n62Var.V;
                    if (ca4Var != null) {
                        ca4Var.setText(xo6.M0(2131747733, null));
                    }
                } else {
                    zo9 adapter = n62Var.O.getAdapter();
                    n62 n62Var2 = (n62) this.b;
                    if (adapter != n62Var2.T) {
                        int c0 = n62.c0(n62Var2);
                        ((n62) this.b).V.setText(xo6.M0(2131747789, null));
                        ((n62) this.b).V.c();
                        n62 n62Var3 = (n62) this.b;
                        n62Var3.O.setAdapter(n62Var3.T);
                        ((n62) this.b).T.f();
                        if (c0 > 0) {
                            ((n62) this.b).P.g1(0, -c0);
                        }
                    }
                }
                j62 j62Var = ((n62) this.b).U;
                if (j62Var != null) {
                    if (j62Var.f != null) {
                        Utilities.g.a(j62Var.f);
                        j62Var.f = null;
                    }
                    int i11 = j62Var.h + 1;
                    j62Var.h = i11;
                    pv3 pv3Var = Utilities.g;
                    i62 i62Var = new i62(j62Var, obj, i11, (byte) 0);
                    j62Var.f = i62Var;
                    pv3Var.c(i62Var, 300L);
                    return;
                }
                return;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                ab2 ab2Var = (ab2) this.b;
                ew ewVar = ab2Var.O;
                ca4 ca4Var2 = ab2Var.T;
                xa2 xa2Var = ab2Var.R;
                if (!isEmpty2) {
                    if (ca4Var2 != null) {
                        ca4Var2.setText(xo6.M0(2131747733, null));
                    }
                } else if (ewVar.getAdapter() != xa2Var) {
                    int c02 = ab2.c0(ab2Var);
                    ca4Var2.c();
                    ewVar.setAdapter(xa2Var);
                    xa2Var.f();
                    if (c02 > 0) {
                        ab2Var.P.g1(0, -c02);
                    }
                }
                ya2 ya2Var = ab2Var.S;
                if (ya2Var != null) {
                    ab2 ab2Var2 = ya2Var.f;
                    ew ewVar2 = ab2Var2.O;
                    ArrayList arrayList3 = ya2Var.d;
                    arrayList3.clear();
                    ya2Var.e = obj2;
                    String M3 = cn.M3(obj2);
                    if (M3.startsWith("/")) {
                        M3 = M3.substring(1);
                    }
                    ArrayList arrayList4 = vi9.f(hwc.w0).b;
                    for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                        ui9 ui9Var = (ui9) arrayList4.get(i12);
                        if (!vi9.g(ui9Var.b)) {
                            String M32 = cn.M3(ui9Var.b);
                            if (M32.startsWith(M3) || M32.contains(" ".concat(M3))) {
                                arrayList3.add(ui9Var);
                            }
                        }
                    }
                    zo9 adapter2 = ewVar2.getAdapter();
                    ya2 ya2Var2 = ab2Var2.S;
                    if (adapter2 != ya2Var2) {
                        ewVar2.setAdapter(ya2Var2);
                    }
                    ya2Var.f();
                    return;
                }
                return;
            case 10:
                jd2 jd2Var = (jd2) this.b;
                jd2Var.r.j(5L, jd2Var.w.getText().toString(), null, null);
                ge0 ge0Var = jd2Var.e;
                if (ge0Var != null) {
                    ge0Var.invalidate();
                    return;
                }
                return;
            case 11:
                ((yd2) this.b).i0();
                return;
            case 12:
                ci2 ci2Var = (ci2) this.b;
                di2 di2Var = ci2Var.e;
                if (!ci2Var.d) {
                    di2Var.W = editable.toString();
                    vp9 N = di2Var.b.N(di2Var.y0);
                    if (N != null) {
                        di2Var.z0(N.a);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                dl2 dl2Var = (dl2) this.b;
                dl2Var.y = false;
                wk2 wk2Var = dl2Var.J;
                cn.r(wk2Var);
                if (TextUtils.isEmpty(dl2Var.f.getText())) {
                    dl2Var.H = null;
                    dl2Var.d.b();
                } else {
                    dl2Var.y = true;
                    cn.h3(wk2Var, 800L);
                }
                dl2Var.c.j3.O(true);
                dl2Var.n0();
                return;
            case 14:
                return;
            case 15:
                ((qs2) this.b).g0();
                return;
            case 16:
                p33 p33Var = (p33) this.b;
                p33Var.O0();
                p33Var.W1 = editable.toString();
                p33Var.X1.O(true);
                return;
            case 17:
                ut3 ut3Var = (ut3) this.b;
                if (!ut3Var.P) {
                    byte b = ut3Var.r;
                    if (b == 1) {
                        ut3Var.R = ut3Var.Q.length();
                        ut3Var.L = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z4 = true;
                        }
                        ut3Var.S = z4;
                        return;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        ut3Var.n();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 18:
                t04 t04Var = (t04) this.b;
                if (t04Var.b2 != t04Var.getLineCount()) {
                    if (!t04Var.c2 && t04Var.getMeasuredWidth() > 0) {
                        t04Var.H(t04Var.b2, t04Var.getLineCount());
                    }
                    t04Var.b2 = t04Var.getLineCount();
                    return;
                }
                return;
            case 19:
                ((oo7) this.b).run();
                return;
            case 20:
                w34 w34Var = (w34) this.b;
                ImageView imageView = w34Var.r;
                n7 n7Var = w34Var.e;
                if (!w34Var.s) {
                    w34Var.d(false);
                    String obj3 = n7Var.getText().toString();
                    if (TextUtils.isEmpty(obj3)) {
                        str = null;
                    } else {
                        str = obj3;
                    }
                    dyc dycVar = w34Var.x;
                    if (dycVar != null) {
                        dycVar.a(str, -1);
                    }
                    v34 v34Var = w34Var.h;
                    if (v34Var != null) {
                        v34Var.Q1(null);
                        w34Var.h.R1(TextUtils.isEmpty(obj3), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        m93 m93Var = m93.h;
                        translationX.setInterpolator(m93Var).start();
                        if (imageView != null && w34Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            w34Var.n = !w34Var.n;
                            imageView.animate().cancel();
                            if (w34Var.n) {
                                imageView.setVisibility(0);
                            }
                            ViewPropertyAnimator animate = imageView.animate();
                            float f3 = 0.7f;
                            if (w34Var.n) {
                                f = 1.0f;
                            } else {
                                f = 0.7f;
                            }
                            ViewPropertyAnimator scaleX = animate.scaleX(f);
                            if (w34Var.n) {
                                f3 = 1.0f;
                            }
                            ViewPropertyAnimator scaleY = scaleX.scaleY(f3);
                            if (w34Var.n) {
                                f2 = 1.0f;
                            }
                            ViewPropertyAnimator duration = scaleY.alpha(f2).withEndAction(new j24(this, (byte) 6)).setInterpolator(m93Var).setDuration(320L);
                            if (w34Var.n) {
                                j4 = 240;
                            }
                            duration.setStartDelay(j4).start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 21:
                d94 d94Var = (d94) this.b;
                d94Var.g(false);
                b94 b94Var = d94Var.d;
                String obj4 = b94Var.getText().toString();
                d94Var.b(obj4, true);
                c94 c94Var = d94Var.r;
                if (c94Var != null) {
                    c94Var.Q1(null);
                    c94Var.R1(TextUtils.isEmpty(obj4), true);
                }
                d94Var.f(!TextUtils.isEmpty(obj4));
                if (b94Var != null) {
                    b94Var.clearAnimation();
                    b94Var.animate().translationX(0.0f).setInterpolator(m93.h).start();
                }
                d94Var.c(false);
                return;
            case 22:
                za4 za4Var = ((ab4) this.b).c;
                if (za4Var != null) {
                    String trim2 = editable.toString().trim();
                    zq0 zq0Var = ((rq0) za4Var).a;
                    zq0Var.p2 = trim2;
                    zq0Var.b1(false, false);
                    zq0Var.b1(true, true);
                    return;
                }
                return;
            case 23:
                go4 go4Var = ((do4) this.b).e;
                if (!TextUtils.equals(editable, go4Var.x)) {
                    go4Var.n = !TextUtils.isEmpty(editable);
                    go4Var.x = co.onlyEmojiSpans(editable);
                    wn4 wn4Var = go4Var.M;
                    if (wn4Var != null) {
                        wn4Var.e(co.cloneSpans(go4Var.x, -1, wn4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    xn4 xn4Var = go4Var.N;
                    if (xn4Var != null) {
                        nk nkVar = xn4Var.r;
                        if (go4.u0(go4Var.x)) {
                            if (go4Var.y) {
                                i3 = 2131750658;
                            } else {
                                i3 = 2131750657;
                            }
                            str2 = xo6.M0(i3, null);
                        } else {
                            str2 = null;
                        }
                        nkVar.setText(str2);
                    }
                    if (go4Var.s && TextUtils.isEmpty(go4Var.x)) {
                        go4.k0(go4Var).setTitle(xo6.M0(2131750651, null));
                    } else {
                        go4.m0(go4Var).setTitle(co.cloneSpans(go4Var.x, -1, go4.l0(go4Var).getTitleFontMetricsInt()));
                    }
                }
                go4Var.s0(true);
                return;
            case 24:
                oz4 oz4Var = (oz4) this.b;
                if (!oz4Var.K.isEmpty() && editable.length() > 0 && oz4Var.N >= 0) {
                    oz4Var.N = -1;
                    oz4Var.f();
                }
                oz4Var.b();
                return;
            case 25:
                String lowerCase = editable.toString().trim().toLowerCase();
                j65 j65Var = (j65) this.b;
                if (!lowerCase.equals(j65Var.x1)) {
                    if (j65Var.L1 > 0) {
                        z5 = false;
                    }
                    j65Var.x1 = lowerCase;
                    j65Var.A0();
                    di6 di6Var = j65Var.J1;
                    if (di6Var != null) {
                        int i13 = j65Var.F1;
                        if (!z5) {
                            i13 -= j65Var.L1;
                        }
                        di6Var.g1(0, -i13);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                t65 t65Var = (t65) this.b;
                t65Var.y = editable.toString();
                k65 k65Var = t65Var.J;
                cn.r(k65Var);
                cn.h3(k65Var, 250L);
                t65Var.m();
                return;
            case 27:
                ep5 ep5Var = (ep5) this.b;
                if (ep5Var.f.r.length() != 0) {
                    cp5 cp5Var = ep5Var.w;
                    boolean z6 = cp5Var.n;
                    if (!z6) {
                        ep5Var.X = true;
                        ep5Var.W = true;
                        if (!z6) {
                            cp5Var.n = true;
                            cp5Var.f();
                        }
                        ep5Var.n.setFastScrollVisible(false);
                        ep5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    ep5Var.w.L(ep5Var.f.r.getText().toString());
                    ep5Var.s.e(true, false);
                    return;
                }
                ep5Var.X = false;
                ep5Var.W = false;
                cp5 cp5Var2 = ep5Var.w;
                if (cp5Var2.n) {
                    cp5Var2.n = false;
                    cp5Var2.f();
                }
                ep5Var.w.L(null);
                ep5Var.n.setFastScrollVisible(true);
                ep5Var.n.setVerticalScrollBarEnabled(false);
                ep5Var.C0(0);
                return;
            case 28:
                y4b y4bVar = ((jp5) this.b).w;
                if (editable.length() > 0) {
                    z3 = true;
                }
                y4bVar.a(z3, true);
                return;
            default:
                dq6 dq6Var = (dq6) this.b;
                if (!dq6Var.c) {
                    dq6Var.H = false;
                    dq6Var.y = editable.toString();
                    dq6Var.g0(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String charSequence2;
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return;
            case 6:
                uh1 uh1Var = (uh1) obj;
                ai1 ai1Var = uh1Var.c;
                String str = ai1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                ai1Var.r = charSequence2;
                ai1 ai1Var2 = uh1Var.c;
                wh1 wh1Var = ai1Var2.I;
                if (wh1Var != null && str != null) {
                    wh1Var.b(ai1Var2.r);
                    return;
                }
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return;
            case 14:
                po2 po2Var = (po2) obj;
                if (charSequence.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                po2Var.b2 = z;
                po2Var.Z1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                po2Var.e2 = ofFloat;
                ofFloat.addUpdateListener(new cv1(po2Var, (byte) 16));
                boolean z2 = po2Var.b2;
                ValueAnimator valueAnimator = po2Var.e2;
                if (!z2) {
                    y50.p(1.5f, valueAnimator);
                    po2Var.e2.setDuration(350L);
                } else {
                    valueAnimator.setDuration(220L);
                }
                po2Var.e2.start();
                po2Var.m();
                return;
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
        String charSequence2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                p7 p7Var = t7Var.L;
                if (p7Var != null) {
                    p7Var.l(t7Var.e);
                }
                t7Var.k();
                if (!t7Var.k0.isEmpty() && !TextUtils.isEmpty(t7Var.e.getText()) && t7Var.l0 >= 0) {
                    t7Var.l0 = -1;
                    t7Var.E();
                    return;
                }
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return;
            case 6:
                uh1 uh1Var = (uh1) obj;
                ai1 ai1Var = uh1Var.c;
                String str = ai1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                ai1Var.r = charSequence2;
                ai1 ai1Var2 = uh1Var.c;
                wh1 wh1Var = ai1Var2.I;
                if (wh1Var != null && str != null) {
                    wh1Var.b(ai1Var2.r);
                }
                if (!ai1Var.n) {
                    ai1Var.j0(ai1Var.r);
                    return;
                }
                return;
            case 7:
            case 8:
            case 9:
            case 10:
                return;
            case 11:
                yd2 yd2Var = (yd2) obj;
                if (!yd2Var.q0) {
                    String obj2 = yd2Var.b.getText().toString();
                    wh1 wh1Var2 = yd2Var.S;
                    if (wh1Var2 != null) {
                        wh1Var2.b(obj2);
                    }
                    yd2Var.j0(obj2);
                    return;
                }
                return;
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

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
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

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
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
