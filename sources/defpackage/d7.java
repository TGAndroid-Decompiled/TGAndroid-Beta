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
        boolean z;
        boolean z2;
        ihb ihbVar;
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
                if (oVar.i0.a0 && (ibVar = oVar.j0) != null) {
                    if (editable != null) {
                        str3 = editable.toString();
                    }
                    ibVar.setInput(str3);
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
                bm.r(vt0Var);
                vt0Var.run();
                if (!ju0Var.X) {
                    ju0Var.Y = false;
                    return;
                }
                return;
            case 3:
                hd1 hd1Var = (hd1) this.b;
                if (hd1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z4 = true;
                }
                hd1Var.F(z4);
                return;
            case 4:
                yd1 yd1Var = (yd1) this.b;
                if (!yd1Var.H0 && yd1Var.G0 && (ihbVar = yd1Var.E0) != null) {
                    ihbVar.c = new SpannableStringBuilder(editable);
                    ihb ihbVar2 = yd1Var.E0;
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
                    int[] iArr2 = ihbVar2.d;
                    if (iArr2 != null && iArr2.length == (size << 2)) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j2 = iArr2[2];
                    } else {
                        j2 = ihbVar2.a;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j3 = iArr2[iArr2.length - 1];
                    } else {
                        j3 = ihbVar2.b;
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
                    ihbVar2.d = iArr3;
                    yd1Var.E0.e = true;
                    return;
                }
                return;
            case 5:
                ig1 ig1Var = ((cg1) this.b).c;
                if (ig1Var.r.startsWith("@")) {
                    ig1Var.r = ig1Var.r.substring(1);
                }
                if (ig1Var.r.length() > 0) {
                    String str4 = "https://" + ij7.s1(ig1.c0(ig1Var)).P2 + "/" + ig1Var.r;
                    String a0 = fi6.a0("UsernameHelpLink", null, 2131743217, str4);
                    int indexOf = a0.indexOf(str4);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1((byte) 1, str4, ig1Var), indexOf, str4.length() + indexOf, 33);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                TextUtils.isEmpty(((l32) this.b).P);
                ((l32) this.b).P = editable.toString().trim();
                bm.r(((l32) this.b).m0);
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
                    bm.g3(((l32) this.b).m0, 1500L);
                }
                bm.r(((l32) this.b).r0);
                if (!TextUtils.isEmpty(((l32) this.b).P)) {
                    l32 l32Var4 = (l32) this.b;
                    String str6 = l32Var4.P;
                    l32Var4.y0 = (str6 == null || str6.length() < 3 || TextUtils.isEmpty(ij7.s1(((l32) this.b).d.N2).n4.S.f)) ? false : false;
                    l32 l32Var5 = (l32) this.b;
                    if (!TextUtils.equals(l32Var5.q0, l32Var5.P)) {
                        ((l32) this.b).b0.clear();
                        ((l32) this.b).s0 = false;
                    }
                    bm.g3(((l32) this.b).r0, 1500L);
                }
                ((l32) this.b).h0();
                return;
            case 7:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                o42 o42Var = (o42) this.b;
                if (!isEmpty) {
                    z54 z54Var = o42Var.S;
                    if (z54Var != null) {
                        z54Var.setText(fi6.M0(2131747813, null));
                    }
                } else {
                    fg9 adapter = o42Var.L.getAdapter();
                    o42 o42Var2 = (o42) this.b;
                    if (adapter != o42Var2.Q) {
                        int d0 = o42.d0(o42Var2);
                        ((o42) this.b).S.setText(fi6.M0(2131747869, null));
                        ((o42) this.b).S.c();
                        o42 o42Var3 = (o42) this.b;
                        o42Var3.L.setAdapter(o42Var3.Q);
                        ((o42) this.b).Q.f();
                        if (d0 > 0) {
                            ((o42) this.b).M.g1(0, -d0);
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
                    qr3 qr3Var = Utilities.g;
                    j42 j42Var = new j42(k42Var, obj, i13, (byte) 0);
                    k42Var.f = j42Var;
                    qr3Var.c(j42Var, 300L);
                    return;
                }
                return;
            case 8:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                a92 a92Var = (a92) this.b;
                cv cvVar = a92Var.L;
                z54 z54Var2 = a92Var.Q;
                x82 x82Var = a92Var.O;
                if (!isEmpty2) {
                    if (z54Var2 != null) {
                        z54Var2.setText(fi6.M0(2131747813, null));
                    }
                } else if (cvVar.getAdapter() != x82Var) {
                    int d02 = a92.d0(a92Var);
                    z54Var2.c();
                    cvVar.setAdapter(x82Var);
                    x82Var.f();
                    if (d02 > 0) {
                        a92Var.M.g1(0, -d02);
                    }
                }
                y82 y82Var = a92Var.P;
                if (y82Var != null) {
                    a92 a92Var2 = y82Var.f;
                    cv cvVar2 = a92Var2.L;
                    ArrayList arrayList3 = y82Var.d;
                    arrayList3.clear();
                    y82Var.e = obj2;
                    String L3 = bm.L3(obj2);
                    if (L3.startsWith("/")) {
                        L3 = L3.substring(1);
                    }
                    ArrayList arrayList4 = aa9.f(wkc.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        z99 z99Var = (z99) arrayList4.get(i14);
                        if (!aa9.g(z99Var.b)) {
                            String L32 = bm.L3(z99Var.b);
                            if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                arrayList3.add(z99Var);
                            }
                        }
                    }
                    fg9 adapter2 = cvVar2.getAdapter();
                    y82 y82Var2 = a92Var2.P;
                    if (adapter2 != y82Var2) {
                        cvVar2.setAdapter(y82Var2);
                    }
                    y82Var.f();
                    return;
                }
                return;
            case 9:
                fb2 fb2Var = (fb2) this.b;
                fb2Var.r.j(5L, fb2Var.w.getText().toString(), null, null);
                vc0 vc0Var = fb2Var.e;
                if (vc0Var != null) {
                    vc0Var.invalidate();
                    return;
                }
                return;
            case 10:
                ((ub2) this.b).c0();
                return;
            case 11:
                wf2 wf2Var = (wf2) this.b;
                xf2 xf2Var = wf2Var.e;
                if (!wf2Var.d) {
                    xf2Var.T = editable.toString();
                    bh9 M = xf2Var.b.M(xf2Var.v0);
                    if (M != null) {
                        xf2Var.s0(M.a);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                wi2 wi2Var = (wi2) this.b;
                wi2Var.y = false;
                pi2 pi2Var = wi2Var.G;
                bm.r(pi2Var);
                if (TextUtils.isEmpty(wi2Var.f.getText())) {
                    wi2Var.E = null;
                    wi2Var.d.b();
                } else {
                    wi2Var.y = true;
                    bm.g3(pi2Var, 800L);
                }
                wi2Var.c.h3.O(true);
                wi2Var.h0();
                return;
            case 13:
                return;
            case 14:
                ((iq2) this.b).a0();
                return;
            case 15:
                i13 i13Var = (i13) this.b;
                i13Var.N0();
                i13Var.T1 = editable.toString();
                i13Var.U1.O(true);
                return;
            case 16:
                xp3 xp3Var = (xp3) this.b;
                if (!xp3Var.M) {
                    byte b = xp3Var.r;
                    if (b == 1) {
                        xp3Var.O = xp3Var.N.length();
                        xp3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z6 = true;
                        }
                        xp3Var.P = z6;
                        return;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        xp3Var.o();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 17:
                vw3 vw3Var = (vw3) this.b;
                if (vw3Var.Y1 != vw3Var.getLineCount()) {
                    if (!vw3Var.Z1 && vw3Var.getMeasuredWidth() > 0) {
                        vw3Var.H(vw3Var.Y1, vw3Var.getLineCount());
                    }
                    vw3Var.Y1 = vw3Var.getLineCount();
                    return;
                }
                return;
            case 18:
                ((fh7) this.b).run();
                return;
            case 19:
                rz3 rz3Var = (rz3) this.b;
                ImageView imageView = rz3Var.r;
                n7 n7Var = rz3Var.e;
                if (!rz3Var.s) {
                    rz3Var.d(false);
                    String obj3 = n7Var.getText().toString();
                    if (TextUtils.isEmpty(obj3)) {
                        str = null;
                    } else {
                        str = obj3;
                    }
                    jmc jmcVar = rz3Var.x;
                    if (jmcVar != null) {
                        jmcVar.a(str, -1);
                    }
                    qz3 qz3Var = rz3Var.h;
                    if (qz3Var != null) {
                        qz3Var.P1(null);
                        rz3Var.h.Q1(TextUtils.isEmpty(obj3), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        f73 f73Var = f73.h;
                        translationX.setInterpolator(f73Var).start();
                        if (imageView != null && rz3Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            rz3Var.n = !rz3Var.n;
                            imageView.animate().cancel();
                            if (rz3Var.n) {
                                imageView.setVisibility(0);
                            }
                            ViewPropertyAnimator animate = imageView.animate();
                            float f3 = 0.7f;
                            if (rz3Var.n) {
                                f = 1.0f;
                            } else {
                                f = 0.7f;
                            }
                            ViewPropertyAnimator scaleX = animate.scaleX(f);
                            if (rz3Var.n) {
                                f3 = 1.0f;
                            }
                            ViewPropertyAnimator scaleY = scaleX.scaleY(f3);
                            if (rz3Var.n) {
                                f2 = 1.0f;
                            }
                            ViewPropertyAnimator duration = scaleY.alpha(f2).withEndAction(new ty3(this, (byte) 3)).setInterpolator(f73Var).setDuration(320L);
                            if (rz3Var.n) {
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
                a54 a54Var = (a54) this.b;
                a54Var.g(false);
                y44 y44Var = a54Var.d;
                String obj4 = y44Var.getText().toString();
                a54Var.b(obj4, true);
                z44 z44Var = a54Var.r;
                if (z44Var != null) {
                    z44Var.P1(null);
                    z44Var.Q1(TextUtils.isEmpty(obj4), true);
                }
                a54Var.f(!TextUtils.isEmpty(obj4));
                if (y44Var != null) {
                    y44Var.clearAnimation();
                    y44Var.animate().translationX(0.0f).setInterpolator(f73.h).start();
                }
                a54Var.c(false);
                return;
            case 21:
                v64 v64Var = ((w64) this.b).c;
                if (v64Var != null) {
                    String trim = editable.toString().trim();
                    jp0 jp0Var = ((bp0) v64Var).a;
                    jp0Var.m2 = trim;
                    jp0Var.a1(false, false);
                    jp0Var.a1(true, true);
                    return;
                }
                return;
            case 22:
                kj4 kj4Var = ((hj4) this.b).e;
                if (!TextUtils.equals(editable, kj4Var.x)) {
                    kj4Var.n = !TextUtils.isEmpty(editable);
                    kj4Var.x = bn.onlyEmojiSpans(editable);
                    zi4 zi4Var = kj4Var.J;
                    if (zi4Var != null) {
                        zi4Var.e(bn.cloneSpans(kj4Var.x, -1, zi4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    aj4 aj4Var = kj4Var.K;
                    if (aj4Var != null) {
                        mj mjVar = aj4Var.r;
                        if (kj4.o0(kj4Var.x)) {
                            if (kj4Var.y) {
                                i4 = 2131750694;
                            } else {
                                i4 = 2131750693;
                            }
                            str2 = fi6.M0(i4, null);
                        } else {
                            str2 = null;
                        }
                        mjVar.setText(str2);
                    }
                    if (kj4Var.s && TextUtils.isEmpty(kj4Var.x)) {
                        kj4.e0(kj4Var).setTitle(fi6.M0(2131750687, null));
                    } else {
                        kj4.g0(kj4Var).setTitle(bn.cloneSpans(kj4Var.x, -1, kj4.f0(kj4Var).getTitleFontMetricsInt()));
                    }
                }
                kj4Var.m0(true);
                return;
            case 23:
                mu4 mu4Var = (mu4) this.b;
                if (!mu4Var.H.isEmpty() && editable.length() > 0 && mu4Var.K >= 0) {
                    mu4Var.K = -1;
                    mu4Var.f();
                }
                mu4Var.b();
                return;
            case 24:
                String lowerCase = editable.toString().trim().toLowerCase();
                w05 w05Var = (w05) this.b;
                if (!lowerCase.equals(w05Var.u1)) {
                    if (w05Var.I1 > 0) {
                        c = 0;
                    }
                    w05Var.u1 = lowerCase;
                    w05Var.z0();
                    lb6 lb6Var = w05Var.G1;
                    if (lb6Var != null) {
                        int i15 = w05Var.C1;
                        if (c == 0) {
                            i15 -= w05Var.I1;
                        }
                        lb6Var.g1(0, -i15);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                g15 g15Var = (g15) this.b;
                g15Var.y = editable.toString();
                x05 x05Var = g15Var.J;
                bm.r(x05Var);
                bm.g3(x05Var, 250L);
                g15Var.m();
                return;
            case 26:
                zi5 zi5Var = (zi5) this.b;
                if (zi5Var.f.r.length() != 0) {
                    xi5 xi5Var = zi5Var.w;
                    boolean z8 = xi5Var.n;
                    if (!z8) {
                        zi5Var.U = true;
                        zi5Var.T = true;
                        if (!z8) {
                            xi5Var.n = true;
                            xi5Var.f();
                        }
                        zi5Var.n.setFastScrollVisible(false);
                        zi5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    zi5Var.w.L(zi5Var.f.r.getText().toString());
                    zi5Var.s.e(true, false);
                    return;
                }
                zi5Var.U = false;
                zi5Var.T = false;
                xi5 xi5Var2 = zi5Var.w;
                if (xi5Var2.n) {
                    xi5Var2.n = false;
                    xi5Var2.f();
                }
                zi5Var.w.L(null);
                zi5Var.n.setFastScrollVisible(true);
                zi5Var.n.setVerticalScrollBarEnabled(false);
                zi5Var.v0(0);
                return;
            case 27:
                bva bvaVar = ((ej5) this.b).w;
                if (editable.length() > 0) {
                    z5 = true;
                }
                bvaVar.a(z5, true);
                return;
            case 28:
                kj6 kj6Var = (kj6) this.b;
                if (!kj6Var.c) {
                    kj6Var.E = false;
                    kj6Var.y = editable.toString();
                    kj6Var.a0(true);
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
                cg1 cg1Var = (cg1) obj;
                ig1 ig1Var = cg1Var.c;
                String str = ig1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                ig1Var.r = charSequence2;
                ig1 ig1Var2 = cg1Var.c;
                eg1 eg1Var = ig1Var2.F;
                if (eg1Var != null && str != null) {
                    eg1Var.b(ig1Var2.r);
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
                jm2 jm2Var = (jm2) obj;
                if (charSequence.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                jm2Var.Y1 = z;
                jm2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                jm2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new h02(jm2Var, (byte) 14));
                boolean z2 = jm2Var.Y1;
                ValueAnimator valueAnimator = jm2Var.b2;
                if (!z2) {
                    o40.p(1.5f, valueAnimator);
                    jm2Var.b2.setDuration(350L);
                } else {
                    valueAnimator.setDuration(220L);
                }
                jm2Var.b2.start();
                jm2Var.m();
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
                vl6 vl6Var = (vl6) obj;
                pl6 pl6Var = vl6Var.T;
                if (vl6Var.S) {
                    vl6Var.removeCallbacks(pl6Var);
                    pl6Var.run();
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
                cg1 cg1Var = (cg1) obj;
                ig1 ig1Var = cg1Var.c;
                String str = ig1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                ig1Var.r = charSequence2;
                ig1 ig1Var2 = cg1Var.c;
                eg1 eg1Var = ig1Var2.F;
                if (eg1Var != null && str != null) {
                    eg1Var.b(ig1Var2.r);
                }
                if (!ig1Var.n) {
                    ig1Var.d0(ig1Var.r);
                    return;
                }
                return;
            case 6:
            case 7:
            case 8:
            case 9:
                return;
            case 10:
                ub2 ub2Var = (ub2) obj;
                if (!ub2Var.n0) {
                    String obj2 = ub2Var.b.getText().toString();
                    eg1 eg1Var2 = ub2Var.P;
                    if (eg1Var2 != null) {
                        eg1Var2.b(obj2);
                    }
                    ub2Var.d0(obj2);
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
