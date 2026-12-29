package defpackage;

import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.l;
public final class u implements TextWatcher {
    public final byte a;
    public final Object b;

    public u(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        z0 z0Var;
        int i;
        gb gbVar;
        long j;
        qhb qhbVar;
        Object[] objArr;
        long j2;
        long j3;
        ArrayList arrayList;
        int[] iArr;
        int i2;
        int i3;
        boolean z;
        String str;
        float f;
        String str2;
        int i4;
        long j4 = 0;
        float f2 = 0.0f;
        String str3 = null;
        int i5 = 0;
        r14 = false;
        boolean z2 = false;
        int i6 = 0;
        r14 = false;
        r14 = false;
        boolean z3 = false;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                z0 z0Var2 = a1Var.s2;
                if (z0Var2 != null) {
                    i5 = z0Var2.getSelectedTab();
                }
                if (i5 == 1 && (z0Var = a1Var.t2) != null && (z0Var.getSelectedTone() instanceof t0)) {
                    a1Var.W0();
                    a1Var.q1();
                    a1Var.p1(true);
                    return;
                }
                return;
            case 1:
                return;
            case 2:
                kc kcVar = (kc) this.b;
                TextView textView = kcVar.g2;
                if (editable != null && editable.length() != 0) {
                    i = 8;
                } else {
                    i = 0;
                }
                textView.setVisibility(i);
                kcVar.Y0(false);
                kcVar.Z0();
                return;
            case 3:
                String trim = editable.toString().trim();
                bd bdVar = ((xc) this.b).w;
                if (!TextUtils.equals(trim, bdVar.K)) {
                    bdVar.K = trim;
                    nm.r(bdVar.U);
                    nm.i3(bdVar.U, 300L);
                    return;
                }
                return;
            case 4:
                l lVar = (l) this.b;
                if (lVar.l0.d0 && (gbVar = lVar.m0) != null) {
                    if (editable != null) {
                        str3 = editable.toString();
                    }
                    gbVar.setInput(str3);
                    return;
                }
                return;
            case 5:
                ru0 ru0Var = (ru0) this.b;
                eu0 eu0Var = ru0Var.w0;
                yid h = bv0.g(ru0.m0(ru0Var)).h(ru0Var.b, false);
                if (h == null) {
                    j = 0;
                } else {
                    j = h.status.available_balance.amount;
                }
                if (!TextUtils.isEmpty(editable)) {
                    j4 = Long.parseLong(editable.toString());
                }
                ru0Var.c0 = j4;
                if (j4 > j) {
                    ru0Var.c0 = j;
                    ru0Var.a0 = true;
                    ru0Var.d0.setText(Long.toString(j));
                    wc wcVar = ru0Var.d0;
                    wcVar.setSelection(wcVar.getText().length());
                    ru0Var.a0 = false;
                }
                if (ru0Var.c0 != j) {
                    z4 = false;
                }
                ru0Var.b0 = z4;
                nm.r(eu0Var);
                eu0Var.run();
                if (!ru0Var.a0) {
                    ru0Var.b0 = false;
                    return;
                }
                return;
            case 6:
                jd1 jd1Var = (jd1) this.b;
                if (jd1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z3 = true;
                }
                jd1Var.F(z3);
                return;
            case 7:
                be1 be1Var = (be1) this.b;
                if (!be1Var.K0 && be1Var.J0 && (qhbVar = be1Var.H0) != null) {
                    qhbVar.c = new SpannableStringBuilder(editable);
                    qhb qhbVar2 = be1Var.H0;
                    long[] jArr = uhb.S;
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
                    int[] iArr2 = qhbVar2.d;
                    if (iArr2 != null && iArr2.length == (size << 2)) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j2 = iArr2[2];
                    } else {
                        j2 = qhbVar2.a;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j3 = iArr2[iArr2.length - 1];
                    } else {
                        j3 = qhbVar2.b;
                    }
                    long max = Math.max(j2, j3);
                    int[] iArr3 = new int[size << 2];
                    while (i6 < size) {
                        int i9 = i6 << 2;
                        int i10 = i6 << 1;
                        iArr3[i9] = ((Integer) arrayList2.get(i10)).intValue();
                        iArr3[i9 + 1] = ((Integer) arrayList2.get(i10 + 1)).intValue();
                        int i11 = i9 + 2;
                        if (objArr != null) {
                            arrayList = arrayList2;
                            i2 = iArr2[i11];
                            iArr = iArr2;
                        } else {
                            arrayList = arrayList2;
                            iArr = iArr2;
                            i2 = (int) ((((max - j2) * i6) / size) + j2);
                        }
                        iArr3[i11] = i2;
                        int i12 = i9 + 3;
                        if (objArr != null) {
                            i3 = iArr[i12];
                        } else {
                            i3 = (int) ((((i6 + 1) * (max - j2)) / size) + j2);
                        }
                        iArr3[i12] = i3;
                        i6++;
                        arrayList2 = arrayList;
                        iArr2 = iArr;
                    }
                    qhbVar2.d = iArr3;
                    be1Var.H0.e = true;
                    return;
                }
                return;
            case 8:
                ng1 ng1Var = ((hg1) this.b).c;
                if (ng1Var.r.startsWith("@")) {
                    ng1Var.r = ng1Var.r.substring(1);
                }
                if (ng1Var.r.length() > 0) {
                    String str4 = "https://" + mk7.w1(ng1.j0(ng1Var)).S2 + "/" + ng1Var.r;
                    String a0 = fj6.a0("UsernameHelpLink", null, 2131743074, str4);
                    int indexOf = a0.indexOf(str4);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new q1((byte) 1, str4, ng1Var), indexOf, str4.length() + indexOf, 33);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                TextUtils.isEmpty(((g32) this.b).S);
                ((g32) this.b).S = editable.toString().trim();
                nm.r(((g32) this.b).p0);
                if (!TextUtils.isEmpty(((g32) this.b).S)) {
                    g32 g32Var = (g32) this.b;
                    String str5 = g32Var.S;
                    if (str5 != null && str5.length() >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    g32Var.o0 = z;
                    g32 g32Var2 = (g32) this.b;
                    if (!TextUtils.equals(g32Var2.n0, g32Var2.S)) {
                        ((g32) this.b).d0.clear();
                        g32 g32Var3 = (g32) this.b;
                        g32Var3.q0 = 0;
                        g32Var3.r0 = false;
                    }
                    nm.i3(((g32) this.b).p0, 1500L);
                }
                nm.r(((g32) this.b).u0);
                if (!TextUtils.isEmpty(((g32) this.b).S)) {
                    g32 g32Var4 = (g32) this.b;
                    String str6 = g32Var4.S;
                    g32Var4.B0 = (str6 == null || str6.length() < 3 || TextUtils.isEmpty((String) mk7.w1(((g32) this.b).d.Q2).r4.X.g)) ? false : false;
                    g32 g32Var5 = (g32) this.b;
                    if (!TextUtils.equals(g32Var5.t0, g32Var5.S)) {
                        ((g32) this.b).e0.clear();
                        ((g32) this.b).v0 = false;
                    }
                    nm.i3(((g32) this.b).u0, 1500L);
                }
                ((g32) this.b).h0();
                return;
            case 10:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                j42 j42Var = (j42) this.b;
                if (!isEmpty) {
                    h64 h64Var = j42Var.V;
                    if (h64Var != null) {
                        h64Var.setText(fj6.M0(2131747703, null));
                    }
                } else {
                    gh9 adapter = j42Var.O.getAdapter();
                    j42 j42Var2 = (j42) this.b;
                    if (adapter != j42Var2.T) {
                        int d0 = j42.d0(j42Var2);
                        ((j42) this.b).V.setText(fj6.M0(2131747759, null));
                        ((j42) this.b).V.c();
                        j42 j42Var3 = (j42) this.b;
                        j42Var3.O.setAdapter(j42Var3.T);
                        ((j42) this.b).T.f();
                        if (d0 > 0) {
                            ((j42) this.b).P.g1(0, -d0);
                        }
                    }
                }
                f42 f42Var = ((j42) this.b).U;
                if (f42Var != null) {
                    if (((e42) f42Var.n) != null) {
                        Utilities.g.a((e42) f42Var.n);
                        f42Var.n = null;
                    }
                    int i13 = f42Var.f + 1;
                    f42Var.f = i13;
                    js3 js3Var = Utilities.g;
                    e42 e42Var = new e42(f42Var, obj, i13, (byte) 0);
                    f42Var.n = e42Var;
                    js3Var.c(e42Var, 300L);
                    return;
                }
                return;
            case 11:
                ((n52) this.b).x0();
                return;
            case 12:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                u82 u82Var = (u82) this.b;
                ov ovVar = u82Var.O;
                h64 h64Var2 = u82Var.T;
                r82 r82Var = u82Var.R;
                if (!isEmpty2) {
                    if (h64Var2 != null) {
                        h64Var2.setText(fj6.M0(2131747703, null));
                    }
                } else if (ovVar.getAdapter() != r82Var) {
                    int d02 = u82.d0(u82Var);
                    h64Var2.c();
                    ovVar.setAdapter(r82Var);
                    r82Var.f();
                    if (d02 > 0) {
                        u82Var.P.g1(0, -d02);
                    }
                }
                s82 s82Var = u82Var.S;
                if (s82Var != null) {
                    u82 u82Var2 = (u82) s82Var.h;
                    ov ovVar2 = u82Var2.O;
                    ArrayList arrayList3 = (ArrayList) s82Var.e;
                    arrayList3.clear();
                    s82Var.f = obj2;
                    String N3 = nm.N3(obj2);
                    if (N3.startsWith("/")) {
                        N3 = N3.substring(1);
                    }
                    ArrayList arrayList4 = jb9.f(t9f.w0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        ib9 ib9Var = (ib9) arrayList4.get(i14);
                        if (!jb9.g(ib9Var.b)) {
                            String N32 = nm.N3(ib9Var.b);
                            if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                arrayList3.add(ib9Var);
                            }
                        }
                    }
                    gh9 adapter2 = ovVar2.getAdapter();
                    s82 s82Var2 = u82Var2.S;
                    if (adapter2 != s82Var2) {
                        ovVar2.setAdapter(s82Var2);
                    }
                    s82Var.f();
                    return;
                }
                return;
            case 13:
                bb2 bb2Var = (bb2) this.b;
                bb2Var.r.j(5L, bb2Var.w.getText().toString(), null, null);
                od0 od0Var = bb2Var.e;
                if (od0Var != null) {
                    od0Var.invalidate();
                    return;
                }
                return;
            case 14:
                ((ob2) this.b).j0();
                return;
            case 15:
                lf2 lf2Var = (lf2) this.b;
                mf2 mf2Var = lf2Var.e;
                if (!lf2Var.d) {
                    mf2Var.W = editable.toString();
                    ci9 N = mf2Var.b.N(mf2Var.y0);
                    if (N != null) {
                        mf2Var.z0(N.a);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ii2 ii2Var = (ii2) this.b;
                ii2Var.y = false;
                bi2 bi2Var = ii2Var.J;
                nm.r(bi2Var);
                if (TextUtils.isEmpty(ii2Var.f.getText())) {
                    ii2Var.H = null;
                    ii2Var.d.b();
                } else {
                    ii2Var.y = true;
                    nm.i3(bi2Var, 800L);
                }
                ii2Var.c.j3.O(true);
                ii2Var.o0();
                return;
            case 17:
                return;
            case 18:
                ((up2) this.b).h0();
                return;
            case 19:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                try {
                    String obj3 = editable.toString();
                    if (!obj3.isEmpty()) {
                        int intValue = Utilities.A(obj3).intValue();
                        if (intValue < 0) {
                            editTextBoldCursor.setText("0");
                            editTextBoldCursor.setSelection(editTextBoldCursor.length());
                        } else if (intValue > 300) {
                            editTextBoldCursor.setText("300");
                            editTextBoldCursor.setSelection(editTextBoldCursor.length());
                        } else if (!obj3.equals(String.valueOf(intValue))) {
                            editTextBoldCursor.setText(String.valueOf(intValue));
                            editTextBoldCursor.setSelection(editTextBoldCursor.length());
                        }
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 20:
                o03 o03Var = (o03) this.b;
                o03Var.O0();
                o03Var.W1 = editable.toString();
                o03Var.X1.O(true);
                return;
            case 21:
                nq3 nq3Var = (nq3) this.b;
                if (!nq3Var.P) {
                    byte b = nq3Var.r;
                    if (b == 1) {
                        nq3Var.R = nq3Var.Q.length();
                        nq3Var.L = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z2 = true;
                        }
                        nq3Var.S = z2;
                        return;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        nq3Var.m();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 22:
                ox3 ox3Var = (ox3) this.b;
                if (ox3Var.b2 != ox3Var.getLineCount()) {
                    if (!ox3Var.c2 && ox3Var.getMeasuredWidth() > 0) {
                        ox3Var.H(ox3Var.b2, ox3Var.getLineCount());
                    }
                    ox3Var.b2 = ox3Var.getLineCount();
                    return;
                }
                return;
            case 23:
                ((li7) this.b).run();
                return;
            case 24:
                p04 p04Var = (p04) this.b;
                ImageView imageView = p04Var.r;
                l7 l7Var = p04Var.e;
                if (!p04Var.s) {
                    p04Var.d(false);
                    String obj4 = l7Var.getText().toString();
                    if (TextUtils.isEmpty(obj4)) {
                        str = null;
                    } else {
                        str = obj4;
                    }
                    nbf nbfVar = p04Var.x;
                    if (nbfVar != null) {
                        nbfVar.a(str, -1);
                    }
                    o04 o04Var = p04Var.h;
                    if (o04Var != null) {
                        o04Var.R1(null);
                        p04Var.h.S1(TextUtils.isEmpty(obj4), true);
                    }
                    if (l7Var != null) {
                        l7Var.animate().cancel();
                        ViewPropertyAnimator translationX = l7Var.animate().translationX(0.0f);
                        i63 i63Var = i63.h;
                        translationX.setInterpolator(i63Var).start();
                        if (imageView != null && p04Var.n != (!TextUtils.isEmpty(l7Var.getText()))) {
                            p04Var.n = !p04Var.n;
                            imageView.animate().cancel();
                            if (p04Var.n) {
                                imageView.setVisibility(0);
                            }
                            ViewPropertyAnimator animate = imageView.animate();
                            float f3 = 0.7f;
                            if (p04Var.n) {
                                f = 1.0f;
                            } else {
                                f = 0.7f;
                            }
                            ViewPropertyAnimator scaleX = animate.scaleX(f);
                            if (p04Var.n) {
                                f3 = 1.0f;
                            }
                            ViewPropertyAnimator scaleY = scaleX.scaleY(f3);
                            if (p04Var.n) {
                                f2 = 1.0f;
                            }
                            ViewPropertyAnimator duration = scaleY.alpha(f2).withEndAction(new xy3(this, (byte) 7)).setInterpolator(i63Var).setDuration(320L);
                            if (p04Var.n) {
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
            case 25:
                i34 i34Var = (i34) this.b;
                i34Var.g(false);
                h54 h54Var = i34Var.d;
                String obj5 = h54Var.getText().toString();
                i34Var.b(obj5, true);
                i54 i54Var = i34Var.r;
                if (i54Var != null) {
                    i54Var.R1(null);
                    i54Var.S1(TextUtils.isEmpty(obj5), true);
                }
                i34Var.f(!TextUtils.isEmpty(obj5));
                if (h54Var != null) {
                    h54Var.clearAnimation();
                    h54Var.animate().translationX(0.0f).setInterpolator(i63.h).start();
                }
                i34Var.c(false);
                return;
            case 26:
                e74 e74Var = ((f74) this.b).c;
                if (e74Var != null) {
                    String trim2 = editable.toString().trim();
                    yp0 yp0Var = ((qp0) e74Var).a;
                    yp0Var.p2 = trim2;
                    yp0Var.b1(false, false);
                    yp0Var.b1(true, true);
                    return;
                }
                return;
            case 27:
                ik4 ik4Var = ((fk4) this.b).e;
                if (!TextUtils.equals(editable, ik4Var.x)) {
                    ik4Var.n = !TextUtils.isEmpty(editable);
                    ik4Var.x = nn.onlyEmojiSpans(editable);
                    yj4 yj4Var = ik4Var.M;
                    if (yj4Var != null) {
                        yj4Var.e(nn.cloneSpans(ik4Var.x, -1, yj4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    zj4 zj4Var = ik4Var.N;
                    if (zj4Var != null) {
                        ck ckVar = zj4Var.r;
                        if (ik4.v0(ik4Var.x)) {
                            if (ik4Var.y) {
                                i4 = 2131750658;
                            } else {
                                i4 = 2131750657;
                            }
                            str2 = fj6.M0(i4, null);
                        } else {
                            str2 = null;
                        }
                        ckVar.setText(str2);
                    }
                    if (ik4Var.s && TextUtils.isEmpty(ik4Var.x)) {
                        ik4.l0(ik4Var).setTitle(fj6.M0(2131750651, null));
                    } else {
                        ik4.n0(ik4Var).setTitle(nn.cloneSpans(ik4Var.x, -1, ik4.m0(ik4Var).getTitleFontMetricsInt()));
                    }
                }
                ik4Var.t0(true);
                return;
            case 28:
                jv4 jv4Var = (jv4) this.b;
                if (!jv4Var.K.isEmpty() && editable.length() > 0 && jv4Var.N >= 0) {
                    jv4Var.N = -1;
                    jv4Var.f();
                }
                jv4Var.b();
                return;
            default:
                String lowerCase = editable.toString().trim().toLowerCase();
                c25 c25Var = (c25) this.b;
                if (!lowerCase.equals(c25Var.u1)) {
                    if (c25Var.O1 > 0) {
                        z4 = false;
                    }
                    c25Var.u1 = lowerCase;
                    c25Var.A0();
                    xb6 xb6Var = c25Var.M1;
                    if (xb6Var != null) {
                        int i15 = c25Var.C1;
                        if (!z4) {
                            i15 -= c25Var.O1;
                        }
                        xb6Var.g1(0, -i15);
                        return;
                    }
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
            case 6:
            case 7:
                return;
            case 8:
                hg1 hg1Var = (hg1) obj;
                ng1 ng1Var = hg1Var.c;
                String str = ng1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                ng1Var.r = charSequence2;
                ng1 ng1Var2 = hg1Var.c;
                jg1 jg1Var = ng1Var2.I;
                if (jg1Var != null && str != null) {
                    jg1Var.b(ng1Var2.r);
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
                return;
            case 17:
                tl2 tl2Var = (tl2) obj;
                if (charSequence.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                tl2Var.b2 = z;
                tl2Var.Z1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                tl2Var.e2 = ofFloat;
                ofFloat.addUpdateListener(new jt1(tl2Var, (byte) 16));
                boolean z2 = tl2Var.b2;
                ValueAnimator valueAnimator = tl2Var.e2;
                if (!z2) {
                    h50.p(1.5f, valueAnimator);
                    tl2Var.e2.setDuration(350L);
                } else {
                    valueAnimator.setDuration(220L);
                }
                tl2Var.e2.start();
                tl2Var.m();
                return;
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
                return;
            case 1:
                r7 r7Var = (r7) obj;
                n7 n7Var = r7Var.L;
                if (n7Var != null) {
                    n7Var.l(r7Var.e);
                }
                r7Var.k();
                if (!r7Var.k0.isEmpty() && !TextUtils.isEmpty(r7Var.e.getText()) && r7Var.l0 >= 0) {
                    r7Var.l0 = -1;
                    r7Var.F();
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return;
            case 8:
                hg1 hg1Var = (hg1) obj;
                ng1 ng1Var = hg1Var.c;
                String str = ng1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                ng1Var.r = charSequence2;
                ng1 ng1Var2 = hg1Var.c;
                jg1 jg1Var = ng1Var2.I;
                if (jg1Var != null && str != null) {
                    jg1Var.b(ng1Var2.r);
                }
                if (!ng1Var.n) {
                    ng1Var.k0(ng1Var.r);
                    return;
                }
                return;
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return;
            case 14:
                ob2 ob2Var = (ob2) obj;
                if (!ob2Var.q0) {
                    String obj2 = ob2Var.b.getText().toString();
                    jg1 jg1Var2 = ob2Var.S;
                    if (jg1Var2 != null) {
                        jg1Var2.b(obj2);
                    }
                    ob2Var.k0(obj2);
                    return;
                }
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
