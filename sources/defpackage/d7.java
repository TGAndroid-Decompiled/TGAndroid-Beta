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
        bgb bgbVar;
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
        r12 = false;
        boolean z5 = false;
        int i5 = 0;
        z4 = false;
        z4 = false;
        int i6 = 1;
        char c = 1;
        boolean z6 = true;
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
                TLRPC.TL_payments_starsRevenueStats h = tu0.g(ju0.e0(ju0Var)).h(ju0Var.b, false);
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
                ed1 ed1Var = (ed1) this.b;
                if (ed1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z4 = true;
                }
                ed1Var.F(z4);
                return;
            case 4:
                vd1 vd1Var = (vd1) this.b;
                if (!vd1Var.H0 && vd1Var.G0 && (bgbVar = vd1Var.E0) != null) {
                    bgbVar.c = new SpannableStringBuilder(editable);
                    bgb bgbVar2 = vd1Var.E0;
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
                    int[] iArr2 = bgbVar2.d;
                    if (iArr2 != null && iArr2.length == (size << 2)) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j2 = iArr2[2];
                    } else {
                        j2 = bgbVar2.a;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j3 = iArr2[iArr2.length - 1];
                    } else {
                        j3 = bgbVar2.b;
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
                    bgbVar2.d = iArr3;
                    vd1Var.E0.e = true;
                    return;
                }
                return;
            case 5:
                gg1 gg1Var = ((ag1) this.b).c;
                if (gg1Var.r.startsWith("@")) {
                    gg1Var.r = gg1Var.r.substring(1);
                }
                if (gg1Var.r.length() > 0) {
                    String str4 = "https://" + xi7.s1(gg1.b0(gg1Var)).P2 + "/" + gg1Var.r;
                    String a0 = kh6.a0("UsernameHelpLink", null, 2131743247, str4);
                    int indexOf = a0.indexOf(str4);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1((byte) 1, str4, gg1Var), indexOf, str4.length() + indexOf, 33);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                return;
            case 7:
                TextUtils.isEmpty(((p32) this.b).P);
                ((p32) this.b).P = editable.toString().trim();
                bm.r(((p32) this.b).m0);
                if (!TextUtils.isEmpty(((p32) this.b).P)) {
                    p32 p32Var = (p32) this.b;
                    String str5 = p32Var.P;
                    if (str5 != null && str5.length() >= 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    p32Var.l0 = z3;
                    p32 p32Var2 = (p32) this.b;
                    if (!TextUtils.equals(p32Var2.k0, p32Var2.P)) {
                        ((p32) this.b).a0.clear();
                        p32 p32Var3 = (p32) this.b;
                        p32Var3.n0 = 0;
                        p32Var3.o0 = false;
                    }
                    bm.g3(((p32) this.b).m0, 1500L);
                }
                bm.r(((p32) this.b).r0);
                if (!TextUtils.isEmpty(((p32) this.b).P)) {
                    p32 p32Var4 = (p32) this.b;
                    String str6 = p32Var4.P;
                    p32Var4.y0 = (str6 == null || str6.length() < 3 || TextUtils.isEmpty(xi7.s1(((p32) this.b).d.N2).n4.S.f)) ? false : false;
                    p32 p32Var5 = (p32) this.b;
                    if (!TextUtils.equals(p32Var5.q0, p32Var5.P)) {
                        ((p32) this.b).b0.clear();
                        ((p32) this.b).s0 = false;
                    }
                    bm.g3(((p32) this.b).r0, 1500L);
                }
                ((p32) this.b).g0();
                return;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                s42 s42Var = (s42) this.b;
                if (!isEmpty) {
                    n54 n54Var = s42Var.S;
                    if (n54Var != null) {
                        n54Var.setText(kh6.M0(2131747837, null));
                    }
                } else {
                    mf9 adapter = s42Var.L.getAdapter();
                    s42 s42Var2 = (s42) this.b;
                    if (adapter != s42Var2.Q) {
                        int c0 = s42.c0(s42Var2);
                        ((s42) this.b).S.setText(kh6.M0(2131747893, null));
                        ((s42) this.b).S.c();
                        s42 s42Var3 = (s42) this.b;
                        s42Var3.L.setAdapter(s42Var3.Q);
                        ((s42) this.b).Q.f();
                        if (c0 > 0) {
                            ((s42) this.b).M.g1(0, -c0);
                        }
                    }
                }
                o42 o42Var = ((s42) this.b).R;
                if (o42Var != null) {
                    if (o42Var.f != null) {
                        Utilities.g.a(o42Var.f);
                        o42Var.f = null;
                    }
                    int i13 = o42Var.h + 1;
                    o42Var.h = i13;
                    dr3 dr3Var = Utilities.g;
                    n42 n42Var = new n42(o42Var, obj, i13, (byte) 0);
                    o42Var.f = n42Var;
                    dr3Var.c(n42Var, 300L);
                    return;
                }
                return;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                c92 c92Var = (c92) this.b;
                cv cvVar = c92Var.L;
                n54 n54Var2 = c92Var.Q;
                z82 z82Var = c92Var.O;
                if (!isEmpty2) {
                    if (n54Var2 != null) {
                        n54Var2.setText(kh6.M0(2131747837, null));
                    }
                } else if (cvVar.getAdapter() != z82Var) {
                    int c02 = c92.c0(c92Var);
                    n54Var2.c();
                    cvVar.setAdapter(z82Var);
                    z82Var.f();
                    if (c02 > 0) {
                        c92Var.M.g1(0, -c02);
                    }
                }
                a92 a92Var = c92Var.P;
                if (a92Var != null) {
                    c92 c92Var2 = a92Var.f;
                    cv cvVar2 = c92Var2.L;
                    ArrayList arrayList3 = a92Var.d;
                    arrayList3.clear();
                    a92Var.e = obj2;
                    String L3 = bm.L3(obj2);
                    if (L3.startsWith("/")) {
                        L3 = L3.substring(1);
                    }
                    ArrayList arrayList4 = i99.f(njc.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        h99 h99Var = (h99) arrayList4.get(i14);
                        if (!i99.g(h99Var.b)) {
                            String L32 = bm.L3(h99Var.b);
                            if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                arrayList3.add(h99Var);
                            }
                        }
                    }
                    mf9 adapter2 = cvVar2.getAdapter();
                    a92 a92Var2 = c92Var2.P;
                    if (adapter2 != a92Var2) {
                        cvVar2.setAdapter(a92Var2);
                    }
                    a92Var.f();
                    return;
                }
                return;
            case 10:
                eb2 eb2Var = (eb2) this.b;
                eb2Var.r.j(5L, eb2Var.w.getText().toString(), null, null);
                uc0 uc0Var = eb2Var.e;
                if (uc0Var != null) {
                    uc0Var.invalidate();
                    return;
                }
                return;
            case 11:
                ((tb2) this.b).b0();
                return;
            case 12:
                of2 of2Var = (of2) this.b;
                pf2 pf2Var = of2Var.e;
                if (!of2Var.d) {
                    pf2Var.T = editable.toString();
                    ig9 L = pf2Var.b.L(pf2Var.v0);
                    if (L != null) {
                        pf2Var.r0(L.a);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ki2 ki2Var = (ki2) this.b;
                ki2Var.y = false;
                ei2 ei2Var = ki2Var.G;
                bm.r(ei2Var);
                if (TextUtils.isEmpty(ki2Var.f.getText())) {
                    ki2Var.E = null;
                    ki2Var.d.b();
                } else {
                    ki2Var.y = true;
                    bm.g3(ei2Var, 800L);
                }
                ki2Var.c.h3.O(true);
                ki2Var.g0();
                return;
            case 14:
                return;
            case 15:
                ((xp2) this.b).Z();
                return;
            case 16:
                y03 y03Var = (y03) this.b;
                y03Var.N0();
                y03Var.T1 = editable.toString();
                y03Var.U1.O(true);
                return;
            case 17:
                lp3 lp3Var = (lp3) this.b;
                if (!lp3Var.M) {
                    byte b = lp3Var.r;
                    if (b == 1) {
                        lp3Var.O = lp3Var.N.length();
                        lp3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z5 = true;
                        }
                        lp3Var.P = z5;
                        return;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        lp3Var.o();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 18:
                jw3 jw3Var = (jw3) this.b;
                if (jw3Var.Y1 != jw3Var.getLineCount()) {
                    if (!jw3Var.Z1 && jw3Var.getMeasuredWidth() > 0) {
                        jw3Var.H(jw3Var.Y1, jw3Var.getLineCount());
                    }
                    jw3Var.Y1 = jw3Var.getLineCount();
                    return;
                }
                return;
            case 19:
                ((vg7) this.b).run();
                return;
            case 20:
                fz3 fz3Var = (fz3) this.b;
                ImageView imageView = fz3Var.r;
                n7 n7Var = fz3Var.e;
                if (!fz3Var.s) {
                    fz3Var.d(false);
                    String obj3 = n7Var.getText().toString();
                    if (TextUtils.isEmpty(obj3)) {
                        str = null;
                    } else {
                        str = obj3;
                    }
                    zkc zkcVar = fz3Var.x;
                    if (zkcVar != null) {
                        zkcVar.a(str, -1);
                    }
                    ez3 ez3Var = fz3Var.h;
                    if (ez3Var != null) {
                        ez3Var.P1(null);
                        fz3Var.h.Q1(TextUtils.isEmpty(obj3), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        t63 t63Var = t63.h;
                        translationX.setInterpolator(t63Var).start();
                        if (imageView != null && fz3Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            fz3Var.n = !fz3Var.n;
                            imageView.animate().cancel();
                            if (fz3Var.n) {
                                imageView.setVisibility(0);
                            }
                            ViewPropertyAnimator animate = imageView.animate();
                            float f3 = 0.7f;
                            if (fz3Var.n) {
                                f = 1.0f;
                            } else {
                                f = 0.7f;
                            }
                            ViewPropertyAnimator scaleX = animate.scaleX(f);
                            if (fz3Var.n) {
                                f3 = 1.0f;
                            }
                            ViewPropertyAnimator scaleY = scaleX.scaleY(f3);
                            if (fz3Var.n) {
                                f2 = 1.0f;
                            }
                            ViewPropertyAnimator duration = scaleY.alpha(f2).withEndAction(new ux3(this, (byte) 5)).setInterpolator(t63Var).setDuration(320L);
                            if (fz3Var.n) {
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
                o44 o44Var = (o44) this.b;
                o44Var.g(false);
                m44 m44Var = o44Var.d;
                String obj4 = m44Var.getText().toString();
                o44Var.b(obj4, true);
                n44 n44Var = o44Var.r;
                if (n44Var != null) {
                    n44Var.P1(null);
                    n44Var.Q1(TextUtils.isEmpty(obj4), true);
                }
                o44Var.f(!TextUtils.isEmpty(obj4));
                if (m44Var != null) {
                    m44Var.clearAnimation();
                    m44Var.animate().translationX(0.0f).setInterpolator(t63.h).start();
                }
                o44Var.c(false);
                return;
            case 22:
                i64 i64Var = ((j64) this.b).c;
                if (i64Var != null) {
                    String trim = editable.toString().trim();
                    ip0 ip0Var = ((ap0) i64Var).a;
                    ip0Var.m2 = trim;
                    ip0Var.a1(false, false);
                    ip0Var.a1(true, true);
                    return;
                }
                return;
            case 23:
                zi4 zi4Var = ((wi4) this.b).e;
                if (!TextUtils.equals(editable, zi4Var.x)) {
                    zi4Var.n = !TextUtils.isEmpty(editable);
                    zi4Var.x = bn.onlyEmojiSpans(editable);
                    oi4 oi4Var = zi4Var.J;
                    if (oi4Var != null) {
                        oi4Var.e(bn.cloneSpans(zi4Var.x, -1, oi4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    pi4 pi4Var = zi4Var.K;
                    if (pi4Var != null) {
                        mj mjVar = pi4Var.r;
                        if (zi4.n0(zi4Var.x)) {
                            if (zi4Var.y) {
                                i4 = 2131750693;
                            } else {
                                i4 = 2131750692;
                            }
                            str2 = kh6.M0(i4, null);
                        } else {
                            str2 = null;
                        }
                        mjVar.setText(str2);
                    }
                    if (zi4Var.s && TextUtils.isEmpty(zi4Var.x)) {
                        zi4.d0(zi4Var).setTitle(kh6.M0(2131750686, null));
                    } else {
                        zi4.f0(zi4Var).setTitle(bn.cloneSpans(zi4Var.x, -1, zi4.e0(zi4Var).getTitleFontMetricsInt()));
                    }
                }
                zi4Var.l0(true);
                return;
            case 24:
                bu4 bu4Var = (bu4) this.b;
                if (!bu4Var.H.isEmpty() && editable.length() > 0 && bu4Var.K >= 0) {
                    bu4Var.K = -1;
                    bu4Var.f();
                }
                bu4Var.b();
                return;
            case 25:
                String lowerCase = editable.toString().trim().toLowerCase();
                g05 g05Var = (g05) this.b;
                if (!lowerCase.equals(g05Var.t1)) {
                    if (g05Var.H1 > 0) {
                        c = 0;
                    }
                    g05Var.t1 = lowerCase;
                    g05Var.z0();
                    ra6 ra6Var = g05Var.F1;
                    if (ra6Var != null) {
                        int i15 = g05Var.B1;
                        if (c == 0) {
                            i15 -= g05Var.H1;
                        }
                        ra6Var.g1(0, -i15);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                q05 q05Var = (q05) this.b;
                q05Var.y = editable.toString();
                i05 i05Var = q05Var.J;
                bm.r(i05Var);
                bm.g3(i05Var, 250L);
                q05Var.m();
                return;
            case 27:
                ei5 ei5Var = (ei5) this.b;
                if (ei5Var.f.r.length() != 0) {
                    ci5 ci5Var = ei5Var.w;
                    boolean z7 = ci5Var.n;
                    if (!z7) {
                        ei5Var.U = true;
                        ei5Var.T = true;
                        if (!z7) {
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
                ei5Var.u0(0);
                return;
            case 28:
                pi6 pi6Var = (pi6) this.b;
                if (!pi6Var.c) {
                    pi6Var.E = false;
                    pi6Var.y = editable.toString();
                    pi6Var.Z(true);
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
                ag1 ag1Var = (ag1) obj;
                gg1 gg1Var = ag1Var.c;
                String str = gg1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                gg1Var.r = charSequence2;
                gg1 gg1Var2 = ag1Var.c;
                cg1 cg1Var = gg1Var2.F;
                if (cg1Var != null && str != null) {
                    cg1Var.b(gg1Var2.r);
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
                return;
            case 14:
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
                ofFloat.addUpdateListener(new eq1(xl2Var, (byte) 16));
                boolean z2 = xl2Var.Y1;
                ValueAnimator valueAnimator = xl2Var.b2;
                if (!z2) {
                    k10.o(1.5f, valueAnimator);
                    xl2Var.b2.setDuration(350L);
                } else {
                    valueAnimator.setDuration(220L);
                }
                xl2Var.b2.start();
                xl2Var.m();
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
                return;
            default:
                al6 al6Var = (al6) obj;
                uk6 uk6Var = al6Var.T;
                if (al6Var.S) {
                    al6Var.removeCallbacks(uk6Var);
                    uk6Var.run();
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
                ag1 ag1Var = (ag1) obj;
                gg1 gg1Var = ag1Var.c;
                String str = gg1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                gg1Var.r = charSequence2;
                gg1 gg1Var2 = ag1Var.c;
                cg1 cg1Var = gg1Var2.F;
                if (cg1Var != null && str != null) {
                    cg1Var.b(gg1Var2.r);
                }
                if (!gg1Var.n) {
                    gg1Var.c0(gg1Var.r);
                    return;
                }
                return;
            case 6:
                rj1 rj1Var = (rj1) obj;
                rj1Var.e0(rj1Var.y.getText().toString());
                return;
            case 7:
            case 8:
            case 9:
            case 10:
                return;
            case 11:
                tb2 tb2Var = (tb2) obj;
                if (!tb2Var.n0) {
                    String obj2 = tb2Var.b.getText().toString();
                    cg1 cg1Var2 = tb2Var.P;
                    if (cg1Var2 != null) {
                        cg1Var2.b(obj2);
                    }
                    tb2Var.c0(obj2);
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

    private final void c(Editable editable) {
    }

    private final void d(Editable editable) {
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
