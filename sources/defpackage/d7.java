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
        hb hbVar;
        long j;
        boolean z;
        boolean z2;
        wfb wfbVar;
        Object[] objArr;
        long j2;
        long j3;
        int i;
        int i2;
        ArrayList arrayList;
        int[] iArr;
        int i3;
        boolean z3;
        String str;
        float f;
        String str2;
        int i4;
        long j4 = 0;
        float f2 = 0.0f;
        String str3 = null;
        boolean z4 = false;
        boolean z5 = false;
        r12 = false;
        boolean z6 = false;
        int i5 = 0;
        z4 = false;
        z4 = false;
        int i6 = 1;
        char c = 1;
        boolean z7 = true;
        switch (this.a) {
            case 0:
                return;
            case 1:
                o oVar = (o) this.b;
                if (oVar.i0.a0 && (hbVar = oVar.j0) != null) {
                    if (editable != null) {
                        str3 = editable.toString();
                    }
                    hbVar.setInput(str3);
                    return;
                }
                return;
            case 2:
                ju0 ju0Var = (ju0) this.b;
                vt0 vt0Var = ju0Var.t0;
                TLRPC.TL_payments_starsRevenueStats h = tu0.g(ju0.f0(ju0Var)).h(ju0Var.b, false);
                if (h == null) {
                    j = 0;
                } else {
                    j = h.status.available_balance.amount;
                }
                if (!TextUtils.isEmpty(editable)) {
                    j4 = Long.parseLong(editable.toString());
                }
                ju0Var.Z = j4;
                if (j4 > j) {
                    ju0Var.Z = j;
                    z = true;
                    ju0Var.X = true;
                    ju0Var.a0.setText(Long.toString(j));
                    gu0 gu0Var = ju0Var.a0;
                    gu0Var.setSelection(gu0Var.getText().length());
                    ju0Var.X = false;
                } else {
                    z = true;
                }
                if (ju0Var.Z == j) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                ju0Var.Y = z2;
                am.r(vt0Var);
                vt0Var.run();
                if (!ju0Var.X) {
                    ju0Var.Y = false;
                    return;
                }
                return;
            case 3:
                ed1 ed1Var = (ed1) this.b;
                if (ed1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z4 = true;
                }
                ed1Var.F(z4);
                return;
            case 4:
                vd1 vd1Var = (vd1) this.b;
                if (!vd1Var.H0 && vd1Var.G0 && (wfbVar = vd1Var.E0) != null) {
                    wfbVar.c = new SpannableStringBuilder(editable);
                    wfb wfbVar2 = vd1Var.E0;
                    ArrayList arrayList2 = new ArrayList();
                    int i7 = -1;
                    for (int i8 = 0; i8 <= editable.length(); i8++) {
                        if (i8 != editable.length() && !Character.isWhitespace(editable.charAt(i8))) {
                            if (i7 < 0) {
                                i7 = i8;
                            }
                        } else if (i7 >= 0) {
                            arrayList2.add(Integer.valueOf(i7));
                            arrayList2.add(Integer.valueOf(i8));
                            i7 = -1;
                        }
                    }
                    int size = arrayList2.size() / 2;
                    int[] iArr2 = wfbVar2.d;
                    if (iArr2 != null && iArr2.length == (size << 2)) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j2 = iArr2[2];
                    } else {
                        j2 = wfbVar2.a;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j3 = iArr2[iArr2.length - 1];
                    } else {
                        j3 = wfbVar2.b;
                    }
                    long max = Math.max(j2, j3);
                    int[] iArr3 = new int[size << 2];
                    while (i5 < size) {
                        int i9 = i5 << 2;
                        int i10 = i5 << 1;
                        iArr3[i9] = ((Integer) arrayList2.get(i10)).intValue();
                        iArr3[i9 + 1] = ((Integer) arrayList2.get(i10 + i6)).intValue();
                        int i11 = i9 + 2;
                        if (objArr != null) {
                            i2 = iArr2[i11];
                            i = i11;
                        } else {
                            i = i11;
                            i2 = (int) ((((max - j2) * i5) / size) + j2);
                        }
                        iArr3[i] = i2;
                        int i12 = i9 + 3;
                        if (objArr != null) {
                            i3 = iArr2[i12];
                            arrayList = arrayList2;
                            iArr = iArr2;
                        } else {
                            arrayList = arrayList2;
                            iArr = iArr2;
                            i3 = (int) ((((max - j2) * (i5 + 1)) / size) + j2);
                        }
                        iArr3[i12] = i3;
                        i5++;
                        arrayList2 = arrayList;
                        iArr2 = iArr;
                        i6 = 1;
                    }
                    wfbVar2.d = iArr3;
                    vd1Var.E0.e = true;
                    return;
                }
                return;
            case 5:
                eg1 eg1Var = ((yf1) this.b).c;
                if (eg1Var.r.startsWith("@")) {
                    eg1Var.r = eg1Var.r.substring(1);
                }
                if (eg1Var.r.length() > 0) {
                    String str4 = "https://" + li7.s1(eg1.c0(eg1Var)).P2 + "/" + eg1Var.r;
                    String a0 = jh6.a0("UsernameHelpLink", null, 2131743233, str4);
                    int indexOf = a0.indexOf(str4);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1((byte) 1, str4, eg1Var), indexOf, str4.length() + indexOf, 33);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                TextUtils.isEmpty(((l32) this.b).P);
                ((l32) this.b).P = editable.toString().trim();
                am.r(((l32) this.b).m0);
                if (!TextUtils.isEmpty(((l32) this.b).P)) {
                    l32 l32Var = (l32) this.b;
                    String str5 = l32Var.P;
                    if (str5 != null && str5.length() >= 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    l32Var.l0 = z3;
                    l32 l32Var2 = (l32) this.b;
                    if (!TextUtils.equals(l32Var2.k0, l32Var2.P)) {
                        ((l32) this.b).a0.clear();
                        l32 l32Var3 = (l32) this.b;
                        l32Var3.n0 = 0;
                        l32Var3.o0 = false;
                    }
                    am.g3(((l32) this.b).m0, 1500L);
                }
                am.r(((l32) this.b).r0);
                if (!TextUtils.isEmpty(((l32) this.b).P)) {
                    l32 l32Var4 = (l32) this.b;
                    String str6 = l32Var4.P;
                    l32Var4.y0 = (str6 == null || str6.length() < 3 || TextUtils.isEmpty(li7.s1(((l32) this.b).d.N2).n4.S.f)) ? false : false;
                    l32 l32Var5 = (l32) this.b;
                    if (!TextUtils.equals(l32Var5.q0, l32Var5.P)) {
                        ((l32) this.b).b0.clear();
                        ((l32) this.b).s0 = false;
                    }
                    am.g3(((l32) this.b).r0, 1500L);
                }
                ((l32) this.b).g0();
                return;
            case 7:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                o42 o42Var = (o42) this.b;
                if (!isEmpty) {
                    l54 l54Var = o42Var.S;
                    if (l54Var != null) {
                        l54Var.setText(jh6.M0(2131747829, null));
                    }
                } else {
                    df9 adapter = o42Var.L.getAdapter();
                    o42 o42Var2 = (o42) this.b;
                    if (adapter != o42Var2.Q) {
                        int c0 = o42.c0(o42Var2);
                        ((o42) this.b).S.setText(jh6.M0(2131747885, null));
                        ((o42) this.b).S.c();
                        o42 o42Var3 = (o42) this.b;
                        o42Var3.L.setAdapter(o42Var3.Q);
                        ((o42) this.b).Q.f();
                        if (c0 > 0) {
                            ((o42) this.b).M.g1(0, -c0);
                        }
                    }
                }
                k42 k42Var = ((o42) this.b).R;
                if (k42Var != null) {
                    if (k42Var.f != null) {
                        Utilities.g.a(k42Var.f);
                        k42Var.f = null;
                    }
                    int i13 = k42Var.h + 1;
                    k42Var.h = i13;
                    cr3 cr3Var = Utilities.g;
                    j42 j42Var = new j42(k42Var, obj, i13, (byte) 0);
                    k42Var.f = j42Var;
                    cr3Var.c(j42Var, 300L);
                    return;
                }
                return;
            case 8:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                a92 a92Var = (a92) this.b;
                bv bvVar = a92Var.L;
                l54 l54Var2 = a92Var.Q;
                x82 x82Var = a92Var.O;
                if (!isEmpty2) {
                    if (l54Var2 != null) {
                        l54Var2.setText(jh6.M0(2131747829, null));
                    }
                } else if (bvVar.getAdapter() != x82Var) {
                    int c02 = a92.c0(a92Var);
                    l54Var2.c();
                    bvVar.setAdapter(x82Var);
                    x82Var.f();
                    if (c02 > 0) {
                        a92Var.M.g1(0, -c02);
                    }
                }
                y82 y82Var = a92Var.P;
                if (y82Var != null) {
                    a92 a92Var2 = y82Var.f;
                    bv bvVar2 = a92Var2.L;
                    ArrayList arrayList3 = y82Var.d;
                    arrayList3.clear();
                    y82Var.e = obj2;
                    String L3 = am.L3(obj2);
                    if (L3.startsWith("/")) {
                        L3 = L3.substring(1);
                    }
                    ArrayList arrayList4 = z89.f(djc.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        y89 y89Var = (y89) arrayList4.get(i14);
                        if (!z89.g(y89Var.b)) {
                            String L32 = am.L3(y89Var.b);
                            if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                arrayList3.add(y89Var);
                            }
                        }
                    }
                    df9 adapter2 = bvVar2.getAdapter();
                    y82 y82Var2 = a92Var2.P;
                    if (adapter2 != y82Var2) {
                        bvVar2.setAdapter(y82Var2);
                    }
                    y82Var.f();
                    return;
                }
                return;
            case 9:
                cb2 cb2Var = (cb2) this.b;
                cb2Var.r.j(5L, cb2Var.w.getText().toString(), null, null);
                uc0 uc0Var = cb2Var.e;
                if (uc0Var != null) {
                    uc0Var.invalidate();
                    return;
                }
                return;
            case 10:
                ((rb2) this.b).c0();
                return;
            case 11:
                nf2 nf2Var = (nf2) this.b;
                of2 of2Var = nf2Var.e;
                if (!nf2Var.d) {
                    of2Var.T = editable.toString();
                    zf9 L = of2Var.b.L(of2Var.v0);
                    if (L != null) {
                        of2Var.s0(L.a);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ki2 ki2Var = (ki2) this.b;
                ki2Var.y = false;
                di2 di2Var = ki2Var.G;
                am.r(di2Var);
                if (TextUtils.isEmpty(ki2Var.f.getText())) {
                    ki2Var.E = null;
                    ki2Var.d.b();
                } else {
                    ki2Var.y = true;
                    am.g3(di2Var, 800L);
                }
                ki2Var.c.h3.O(true);
                ki2Var.h0();
                return;
            case 13:
                return;
            case 14:
                ((wp2) this.b).a0();
                return;
            case 15:
                v03 v03Var = (v03) this.b;
                v03Var.N0();
                v03Var.T1 = editable.toString();
                v03Var.U1.O(true);
                return;
            case 16:
                kp3 kp3Var = (kp3) this.b;
                if (!kp3Var.M) {
                    byte b = kp3Var.r;
                    if (b == 1) {
                        kp3Var.O = kp3Var.N.length();
                        kp3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z6 = true;
                        }
                        kp3Var.P = z6;
                        return;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        kp3Var.o();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 17:
                hw3 hw3Var = (hw3) this.b;
                if (hw3Var.Y1 != hw3Var.getLineCount()) {
                    if (!hw3Var.Z1 && hw3Var.getMeasuredWidth() > 0) {
                        hw3Var.H(hw3Var.Y1, hw3Var.getLineCount());
                    }
                    hw3Var.Y1 = hw3Var.getLineCount();
                    return;
                }
                return;
            case 18:
                ((ig7) this.b).run();
                return;
            case 19:
                dz3 dz3Var = (dz3) this.b;
                ImageView imageView = dz3Var.r;
                n7 n7Var = dz3Var.e;
                if (!dz3Var.s) {
                    dz3Var.d(false);
                    String obj3 = n7Var.getText().toString();
                    if (TextUtils.isEmpty(obj3)) {
                        str = null;
                    } else {
                        str = obj3;
                    }
                    qkc qkcVar = dz3Var.x;
                    if (qkcVar != null) {
                        qkcVar.a(str, -1);
                    }
                    cz3 cz3Var = dz3Var.h;
                    if (cz3Var != null) {
                        cz3Var.P1(null);
                        dz3Var.h.Q1(TextUtils.isEmpty(obj3), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        r63 r63Var = r63.h;
                        translationX.setInterpolator(r63Var).start();
                        if (imageView != null && dz3Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            dz3Var.n = !dz3Var.n;
                            imageView.animate().cancel();
                            if (dz3Var.n) {
                                imageView.setVisibility(0);
                            }
                            ViewPropertyAnimator animate = imageView.animate();
                            float f3 = 0.7f;
                            if (dz3Var.n) {
                                f = 1.0f;
                            } else {
                                f = 0.7f;
                            }
                            ViewPropertyAnimator scaleX = animate.scaleX(f);
                            if (dz3Var.n) {
                                f3 = 1.0f;
                            }
                            ViewPropertyAnimator scaleY = scaleX.scaleY(f3);
                            if (dz3Var.n) {
                                f2 = 1.0f;
                            }
                            ViewPropertyAnimator duration = scaleY.alpha(f2).withEndAction(new fy3(this, (byte) 3)).setInterpolator(r63Var).setDuration(320L);
                            if (dz3Var.n) {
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
            case 20:
                m44 m44Var = (m44) this.b;
                m44Var.g(false);
                k44 k44Var = m44Var.d;
                String obj4 = k44Var.getText().toString();
                m44Var.b(obj4, true);
                l44 l44Var = m44Var.r;
                if (l44Var != null) {
                    l44Var.P1(null);
                    l44Var.Q1(TextUtils.isEmpty(obj4), true);
                }
                m44Var.f(!TextUtils.isEmpty(obj4));
                if (k44Var != null) {
                    k44Var.clearAnimation();
                    k44Var.animate().translationX(0.0f).setInterpolator(r63.h).start();
                }
                m44Var.c(false);
                return;
            case 21:
                g64 g64Var = ((h64) this.b).c;
                if (g64Var != null) {
                    String trim = editable.toString().trim();
                    jp0 jp0Var = ((bp0) g64Var).a;
                    jp0Var.m2 = trim;
                    jp0Var.a1(false, false);
                    jp0Var.a1(true, true);
                    return;
                }
                return;
            case 22:
                yi4 yi4Var = ((vi4) this.b).e;
                if (!TextUtils.equals(editable, yi4Var.x)) {
                    yi4Var.n = !TextUtils.isEmpty(editable);
                    yi4Var.x = an.onlyEmojiSpans(editable);
                    mi4 mi4Var = yi4Var.J;
                    if (mi4Var != null) {
                        mi4Var.e(an.cloneSpans(yi4Var.x, -1, mi4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    ni4 ni4Var = yi4Var.K;
                    if (ni4Var != null) {
                        lj ljVar = ni4Var.r;
                        if (yi4.o0(yi4Var.x)) {
                            if (yi4Var.y) {
                                i4 = 2131750694;
                            } else {
                                i4 = 2131750693;
                            }
                            str2 = jh6.M0(i4, null);
                        } else {
                            str2 = null;
                        }
                        ljVar.setText(str2);
                    }
                    if (yi4Var.s && TextUtils.isEmpty(yi4Var.x)) {
                        yi4.e0(yi4Var).setTitle(jh6.M0(2131750687, null));
                    } else {
                        yi4.g0(yi4Var).setTitle(an.cloneSpans(yi4Var.x, -1, yi4.f0(yi4Var).getTitleFontMetricsInt()));
                    }
                }
                yi4Var.m0(true);
                return;
            case 23:
                zt4 zt4Var = (zt4) this.b;
                if (!zt4Var.H.isEmpty() && editable.length() > 0 && zt4Var.K >= 0) {
                    zt4Var.K = -1;
                    zt4Var.f();
                }
                zt4Var.b();
                return;
            case 24:
                String lowerCase = editable.toString().trim().toLowerCase();
                g05 g05Var = (g05) this.b;
                if (!lowerCase.equals(g05Var.u1)) {
                    if (g05Var.I1 > 0) {
                        c = 0;
                    }
                    g05Var.u1 = lowerCase;
                    g05Var.z0();
                    pa6 pa6Var = g05Var.G1;
                    if (pa6Var != null) {
                        int i15 = g05Var.C1;
                        if (c == 0) {
                            i15 -= g05Var.I1;
                        }
                        pa6Var.g1(0, -i15);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                q05 q05Var = (q05) this.b;
                q05Var.y = editable.toString();
                h05 h05Var = q05Var.J;
                am.r(h05Var);
                am.g3(h05Var, 250L);
                q05Var.m();
                return;
            case 26:
                ei5 ei5Var = (ei5) this.b;
                if (ei5Var.f.r.length() != 0) {
                    ci5 ci5Var = ei5Var.w;
                    boolean z8 = ci5Var.n;
                    if (!z8) {
                        ei5Var.U = true;
                        ei5Var.T = true;
                        if (!z8) {
                            ci5Var.n = true;
                            ci5Var.f();
                        }
                        ei5Var.n.setFastScrollVisible(false);
                        ei5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    ei5Var.w.L(ei5Var.f.r.getText().toString());
                    ei5Var.s.e(true, false);
                    return;
                }
                ei5Var.U = false;
                ei5Var.T = false;
                ci5 ci5Var2 = ei5Var.w;
                if (ci5Var2.n) {
                    ci5Var2.n = false;
                    ci5Var2.f();
                }
                ei5Var.w.L(null);
                ei5Var.n.setFastScrollVisible(true);
                ei5Var.n.setVerticalScrollBarEnabled(false);
                ei5Var.v0(0);
                return;
            case 27:
                tta ttaVar = ((ji5) this.b).w;
                if (editable.length() > 0) {
                    z5 = true;
                }
                ttaVar.a(z5, true);
                return;
            case 28:
                oi6 oi6Var = (oi6) this.b;
                if (!oi6Var.c) {
                    oi6Var.E = false;
                    oi6Var.y = editable.toString();
                    oi6Var.a0(true);
                    return;
                }
                return;
            default:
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
                return;
            case 5:
                yf1 yf1Var = (yf1) obj;
                eg1 eg1Var = yf1Var.c;
                String str = eg1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                eg1Var.r = charSequence2;
                eg1 eg1Var2 = yf1Var.c;
                ag1 ag1Var = eg1Var2.F;
                if (ag1Var != null && str != null) {
                    ag1Var.b(eg1Var2.r);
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
                return;
            case 13:
                xl2 xl2Var = (xl2) obj;
                if (charSequence.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                xl2Var.Y1 = z;
                xl2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                xl2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new h02(xl2Var, (byte) 14));
                boolean z2 = xl2Var.Y1;
                ValueAnimator valueAnimator = xl2Var.b2;
                if (!z2) {
                    j10.o(1.5f, valueAnimator);
                    xl2Var.b2.setDuration(350L);
                } else {
                    valueAnimator.setDuration(220L);
                }
                xl2Var.b2.start();
                xl2Var.m();
                return;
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
                return;
            default:
                zk6 zk6Var = (zk6) obj;
                tk6 tk6Var = zk6Var.T;
                if (zk6Var.S) {
                    zk6Var.removeCallbacks(tk6Var);
                    tk6Var.run();
                    return;
                }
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
                p7 p7Var = t7Var.I;
                if (p7Var != null) {
                    p7Var.l(t7Var.e);
                }
                t7Var.k();
                if (!t7Var.h0.isEmpty() && !TextUtils.isEmpty(t7Var.e.getText()) && t7Var.i0 >= 0) {
                    t7Var.i0 = -1;
                    t7Var.E();
                    return;
                }
                return;
            case 1:
            case 2:
            case 3:
            case 4:
                return;
            case 5:
                yf1 yf1Var = (yf1) obj;
                eg1 eg1Var = yf1Var.c;
                String str = eg1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                eg1Var.r = charSequence2;
                eg1 eg1Var2 = yf1Var.c;
                ag1 ag1Var = eg1Var2.F;
                if (ag1Var != null && str != null) {
                    ag1Var.b(eg1Var2.r);
                }
                if (!eg1Var.n) {
                    eg1Var.d0(eg1Var.r);
                    return;
                }
                return;
            case 6:
            case 7:
            case 8:
            case 9:
                return;
            case 10:
                rb2 rb2Var = (rb2) obj;
                if (!rb2Var.n0) {
                    String obj2 = rb2Var.b.getText().toString();
                    ag1 ag1Var2 = rb2Var.P;
                    if (ag1Var2 != null) {
                        ag1Var2.b(obj2);
                    }
                    rb2Var.d0(obj2);
                    return;
                }
                return;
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
