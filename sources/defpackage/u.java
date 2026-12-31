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
        ib ibVar;
        long j;
        long parseLong;
        boolean z;
        mab mabVar;
        Object[] objArr;
        long j2;
        long j3;
        int i2;
        int i3;
        ArrayList arrayList;
        int[] iArr;
        int i4;
        long parseLong2;
        boolean z2;
        String str;
        float f;
        long j4;
        String str2;
        int i5;
        float f2 = 0.0f;
        String str3 = null;
        int i6 = 0;
        r15 = false;
        boolean z3 = false;
        int i7 = 0;
        r15 = false;
        r15 = false;
        boolean z4 = false;
        int i8 = 1;
        boolean z5 = true;
        boolean z6 = true;
        switch (this.a) {
            case 0:
                a1 a1Var = (a1) this.b;
                z0 z0Var2 = a1Var.s2;
                if (z0Var2 != null) {
                    i6 = z0Var2.getSelectedTab();
                }
                if (i6 == 1 && (z0Var = a1Var.t2) != null && (z0Var.getSelectedTone() instanceof t0)) {
                    a1Var.W0();
                    a1Var.q1();
                    a1Var.p1(true);
                    return;
                }
                return;
            case 1:
                return;
            case 2:
                lc lcVar = (lc) this.b;
                TextView textView = lcVar.g2;
                if (editable != null && editable.length() != 0) {
                    i = 8;
                } else {
                    i = 0;
                }
                textView.setVisibility(i);
                lcVar.Y0(false);
                lcVar.Z0();
                return;
            case 3:
                String trim = editable.toString().trim();
                dd ddVar = ((zc) this.b).w;
                if (!TextUtils.equals(trim, ddVar.K)) {
                    ddVar.K = trim;
                    pm.r(ddVar.U);
                    pm.i3(ddVar.U, 300L);
                    return;
                }
                return;
            case 4:
                l lVar = (l) this.b;
                if (lVar.l0.d0 && (ibVar = lVar.m0) != null) {
                    if (editable != null) {
                        str3 = editable.toString();
                    }
                    ibVar.setInput(str3);
                    return;
                }
                return;
            case 5:
                gu0 gu0Var = (gu0) this.b;
                tt0 tt0Var = gu0Var.w0;
                rrd h = qu0.g(gu0.l0(gu0Var)).h(gu0Var.b, false);
                if (h == null) {
                    j = 0;
                } else {
                    j = h.status.available_balance.amount;
                }
                if (TextUtils.isEmpty(editable)) {
                    parseLong = 0;
                } else {
                    parseLong = Long.parseLong(editable.toString());
                }
                gu0Var.c0 = parseLong;
                if (parseLong > j) {
                    gu0Var.c0 = j;
                    gu0Var.a0 = true;
                    gu0Var.d0.setText(Long.toString(j));
                    yc ycVar = gu0Var.d0;
                    ycVar.setSelection(ycVar.getText().length());
                    gu0Var.a0 = false;
                }
                if (gu0Var.c0 == j) {
                    z = true;
                } else {
                    z = false;
                }
                gu0Var.b0 = z;
                pm.r(tt0Var);
                tt0Var.run();
                if (!gu0Var.a0) {
                    gu0Var.b0 = false;
                    return;
                }
                return;
            case 6:
                uc1 uc1Var = (uc1) this.b;
                if (uc1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z4 = true;
                }
                uc1Var.F(z4);
                return;
            case 7:
                md1 md1Var = (md1) this.b;
                if (!md1Var.K0 && md1Var.J0 && (mabVar = md1Var.H0) != null) {
                    mabVar.c = new SpannableStringBuilder(editable);
                    mab mabVar2 = md1Var.H0;
                    long[] jArr = qab.S;
                    ArrayList arrayList2 = new ArrayList();
                    int i9 = -1;
                    for (int i10 = 0; i10 <= editable.length(); i10++) {
                        if (i10 != editable.length() && !Character.isWhitespace(editable.charAt(i10))) {
                            if (i9 < 0) {
                                i9 = i10;
                            }
                        } else if (i9 >= 0) {
                            arrayList2.add(Integer.valueOf(i9));
                            arrayList2.add(Integer.valueOf(i10));
                            i9 = -1;
                        }
                    }
                    int size = arrayList2.size() / 2;
                    int[] iArr2 = mabVar2.d;
                    if (iArr2 != null && iArr2.length == (size << 2)) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j2 = iArr2[2];
                    } else {
                        j2 = mabVar2.a;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j3 = iArr2[iArr2.length - 1];
                    } else {
                        j3 = mabVar2.b;
                    }
                    long max = Math.max(j2, j3);
                    int[] iArr3 = new int[size << 2];
                    while (i7 < size) {
                        int i11 = i7 << 2;
                        int i12 = i7 << 1;
                        iArr3[i11] = ((Integer) arrayList2.get(i12)).intValue();
                        iArr3[i11 + 1] = ((Integer) arrayList2.get(i12 + i8)).intValue();
                        int i13 = i11 + 2;
                        if (objArr != null) {
                            i3 = iArr2[i13];
                            i2 = i11;
                        } else {
                            i2 = i11;
                            i3 = (int) ((((max - j2) * i7) / size) + j2);
                        }
                        iArr3[i13] = i3;
                        int i14 = i2 + 3;
                        if (objArr != null) {
                            i4 = iArr2[i14];
                            arrayList = arrayList2;
                            iArr = iArr2;
                        } else {
                            arrayList = arrayList2;
                            iArr = iArr2;
                            i4 = (int) ((((max - j2) * (i7 + 1)) / size) + j2);
                        }
                        iArr3[i14] = i4;
                        i7++;
                        arrayList2 = arrayList;
                        iArr2 = iArr;
                        i8 = 1;
                    }
                    mabVar2.d = iArr3;
                    md1Var.H0.e = true;
                    return;
                }
                return;
            case 8:
                yf1 yf1Var = ((sf1) this.b).c;
                if (yf1Var.r.startsWith("@")) {
                    yf1Var.r = yf1Var.r.substring(1);
                }
                if (yf1Var.r.length() > 0) {
                    String str4 = "https://" + gg7.w1(yf1.i0(yf1Var)).S2 + "/" + yf1Var.r;
                    String a0 = rf6.a0("UsernameHelpLink", null, 2131743072, str4);
                    int indexOf = a0.indexOf(str4);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new q1((byte) 1, str4, yf1Var), indexOf, str4.length() + indexOf, 33);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                gk1 gk1Var = (gk1) this.b;
                nj1 nj1Var = gk1Var.i1;
                yc ycVar2 = gk1Var.R0;
                if (!gk1Var.O0) {
                    if (TextUtils.isEmpty(editable)) {
                        parseLong2 = 0;
                    } else {
                        parseLong2 = Long.parseLong(editable.toString());
                    }
                    gk1Var.Q0 = parseLong2;
                    long j5 = gk1Var.G0.amount;
                    if (parseLong2 > j5) {
                        gk1Var.Q0 = j5;
                        gk1Var.O0 = true;
                        ycVar2.setText(Long.toString(j5));
                        ycVar2.setSelection(ycVar2.getText().length());
                        gk1Var.O0 = false;
                    }
                    if (gk1Var.Q0 != gk1Var.G0.amount) {
                        z6 = false;
                    }
                    gk1Var.P0 = z6;
                    pm.r(nj1Var);
                    nj1Var.run();
                    gk1Var.P0 = false;
                    return;
                }
                return;
            case 10:
                TextUtils.isEmpty(((c22) this.b).S);
                ((c22) this.b).S = editable.toString().trim();
                pm.r(((c22) this.b).p0);
                if (!TextUtils.isEmpty(((c22) this.b).S)) {
                    c22 c22Var = (c22) this.b;
                    String str5 = c22Var.S;
                    if (str5 != null && str5.length() >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c22Var.o0 = z2;
                    c22 c22Var2 = (c22) this.b;
                    if (!TextUtils.equals(c22Var2.n0, c22Var2.S)) {
                        ((c22) this.b).d0.clear();
                        c22 c22Var3 = (c22) this.b;
                        c22Var3.q0 = 0;
                        c22Var3.r0 = false;
                    }
                    pm.i3(((c22) this.b).p0, 1500L);
                }
                pm.r(((c22) this.b).u0);
                if (!TextUtils.isEmpty(((c22) this.b).S)) {
                    c22 c22Var4 = (c22) this.b;
                    String str6 = c22Var4.S;
                    c22Var4.B0 = (str6 == null || str6.length() < 3 || TextUtils.isEmpty((String) gg7.w1(((c22) this.b).d.Q2).r4.X.g)) ? false : false;
                    c22 c22Var5 = (c22) this.b;
                    if (!TextUtils.equals(c22Var5.t0, c22Var5.S)) {
                        ((c22) this.b).e0.clear();
                        ((c22) this.b).v0 = false;
                    }
                    pm.i3(((c22) this.b).u0, 1500L);
                }
                ((c22) this.b).g0();
                return;
            case 11:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                f32 f32Var = (f32) this.b;
                if (!isEmpty) {
                    j44 j44Var = f32Var.V;
                    if (j44Var != null) {
                        j44Var.setText(rf6.M0(2131747703, null));
                    }
                } else {
                    vb9 adapter = f32Var.O.getAdapter();
                    f32 f32Var2 = (f32) this.b;
                    if (adapter != f32Var2.T) {
                        int c0 = f32.c0(f32Var2);
                        ((f32) this.b).V.setText(rf6.M0(2131747759, null));
                        ((f32) this.b).V.c();
                        f32 f32Var3 = (f32) this.b;
                        f32Var3.O.setAdapter(f32Var3.T);
                        ((f32) this.b).T.f();
                        if (c0 > 0) {
                            ((f32) this.b).P.g1(0, -c0);
                        }
                    }
                }
                b32 b32Var = ((f32) this.b).U;
                if (b32Var != null) {
                    if (((a32) b32Var.n) != null) {
                        Utilities.g.a((a32) b32Var.n);
                        b32Var.n = null;
                    }
                    int i15 = b32Var.f + 1;
                    b32Var.f = i15;
                    tq3 tq3Var = Utilities.g;
                    a32 a32Var = new a32(b32Var, obj, i15, (byte) 0);
                    b32Var.n = a32Var;
                    tq3Var.c(a32Var, 300L);
                    return;
                }
                return;
            case 12:
                ((j42) this.b).w0();
                return;
            case 13:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                n72 n72Var = (n72) this.b;
                pv pvVar = n72Var.O;
                j44 j44Var2 = n72Var.T;
                k72 k72Var = n72Var.R;
                if (!isEmpty2) {
                    if (j44Var2 != null) {
                        j44Var2.setText(rf6.M0(2131747703, null));
                    }
                } else if (pvVar.getAdapter() != k72Var) {
                    int c02 = n72.c0(n72Var);
                    j44Var2.c();
                    pvVar.setAdapter(k72Var);
                    k72Var.f();
                    if (c02 > 0) {
                        n72Var.P.g1(0, -c02);
                    }
                }
                l72 l72Var = n72Var.S;
                if (l72Var != null) {
                    n72 n72Var2 = (n72) l72Var.h;
                    pv pvVar2 = n72Var2.O;
                    ArrayList arrayList3 = (ArrayList) l72Var.e;
                    arrayList3.clear();
                    l72Var.f = obj2;
                    String N3 = pm.N3(obj2);
                    if (N3.startsWith("/")) {
                        N3 = N3.substring(1);
                    }
                    ArrayList arrayList4 = c69.f(zhf.w0).b;
                    for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                        b69 b69Var = (b69) arrayList4.get(i16);
                        if (!c69.g(b69Var.b)) {
                            String N32 = pm.N3(b69Var.b);
                            if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                arrayList3.add(b69Var);
                            }
                        }
                    }
                    vb9 adapter2 = pvVar2.getAdapter();
                    l72 l72Var2 = n72Var2.S;
                    if (adapter2 != l72Var2) {
                        pvVar2.setAdapter(l72Var2);
                    }
                    l72Var.f();
                    return;
                }
                return;
            case 14:
                u92 u92Var = (u92) this.b;
                u92Var.r.j(5L, u92Var.w.getText().toString(), null, null);
                jd0 jd0Var = u92Var.e;
                if (jd0Var != null) {
                    jd0Var.invalidate();
                    return;
                }
                return;
            case 15:
                ((ga2) this.b).i0();
                return;
            case 16:
                be2 be2Var = (be2) this.b;
                ce2 ce2Var = be2Var.e;
                if (!be2Var.d) {
                    ce2Var.W = editable.toString();
                    rc9 N = ce2Var.b.N(ce2Var.y0);
                    if (N != null) {
                        ce2Var.y0(N.a);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                vg2 vg2Var = (vg2) this.b;
                vg2Var.y = false;
                og2 og2Var = vg2Var.J;
                pm.r(og2Var);
                if (TextUtils.isEmpty(vg2Var.f.getText())) {
                    vg2Var.H = null;
                    vg2Var.d.b();
                } else {
                    vg2Var.y = true;
                    pm.i3(og2Var, 800L);
                }
                vg2Var.c.j3.O(true);
                vg2Var.n0();
                return;
            case 18:
                return;
            case 19:
                ((go2) this.b).e0();
                return;
            case 20:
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
                    qe4.g(e, true);
                    return;
                }
            case 21:
                zy2 zy2Var = (zy2) this.b;
                zy2Var.O0();
                zy2Var.W1 = editable.toString();
                zy2Var.X1.O(true);
                return;
            case 22:
                xo3 xo3Var = (xo3) this.b;
                if (!xo3Var.P) {
                    byte b = xo3Var.r;
                    if (b == 1) {
                        xo3Var.R = xo3Var.Q.length();
                        xo3Var.L = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z3 = true;
                        }
                        xo3Var.S = z3;
                        return;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        xo3Var.n();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 23:
                xv3 xv3Var = (xv3) this.b;
                if (xv3Var.b2 != xv3Var.getLineCount()) {
                    if (!xv3Var.c2 && xv3Var.getMeasuredWidth() > 0) {
                        xv3Var.H(xv3Var.b2, xv3Var.getLineCount());
                    }
                    xv3Var.b2 = xv3Var.getLineCount();
                    return;
                }
                return;
            case 24:
                ((sd7) this.b).run();
                return;
            case 25:
                yy3 yy3Var = (yy3) this.b;
                ImageView imageView = yy3Var.r;
                n7 n7Var = yy3Var.e;
                if (!yy3Var.s) {
                    yy3Var.d(false);
                    String obj4 = n7Var.getText().toString();
                    if (TextUtils.isEmpty(obj4)) {
                        str = null;
                    } else {
                        str = obj4;
                    }
                    rjf rjfVar = yy3Var.x;
                    if (rjfVar != null) {
                        rjfVar.a(str, -1);
                    }
                    xy3 xy3Var = yy3Var.h;
                    if (xy3Var != null) {
                        xy3Var.R1(null);
                        yy3Var.h.S1(TextUtils.isEmpty(obj4), true);
                    }
                    if (n7Var != null) {
                        n7Var.animate().cancel();
                        ViewPropertyAnimator translationX = n7Var.animate().translationX(0.0f);
                        t43 t43Var = t43.h;
                        translationX.setInterpolator(t43Var).start();
                        if (imageView != null && yy3Var.n != (!TextUtils.isEmpty(n7Var.getText()))) {
                            yy3Var.n = !yy3Var.n;
                            imageView.animate().cancel();
                            if (yy3Var.n) {
                                imageView.setVisibility(0);
                            }
                            ViewPropertyAnimator animate = imageView.animate();
                            float f3 = 0.7f;
                            if (yy3Var.n) {
                                f = 1.0f;
                            } else {
                                f = 0.7f;
                            }
                            ViewPropertyAnimator scaleX = animate.scaleX(f);
                            if (yy3Var.n) {
                                f3 = 1.0f;
                            }
                            ViewPropertyAnimator scaleY = scaleX.scaleY(f3);
                            if (yy3Var.n) {
                                f2 = 1.0f;
                            }
                            ViewPropertyAnimator duration = scaleY.alpha(f2).withEndAction(new xx3(this, (byte) 4)).setInterpolator(t43Var).setDuration(320L);
                            if (yy3Var.n) {
                                j4 = 240;
                            } else {
                                j4 = 0;
                            }
                            duration.setStartDelay(j4).start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 26:
                o14 o14Var = (o14) this.b;
                o14Var.g(false);
                k34 k34Var = o14Var.d;
                String obj5 = k34Var.getText().toString();
                o14Var.b(obj5, true);
                l34 l34Var = o14Var.r;
                if (l34Var != null) {
                    l34Var.R1(null);
                    l34Var.S1(TextUtils.isEmpty(obj5), true);
                }
                o14Var.f(!TextUtils.isEmpty(obj5));
                if (k34Var != null) {
                    k34Var.clearAnimation();
                    k34Var.animate().translationX(0.0f).setInterpolator(t43.h).start();
                }
                o14Var.c(false);
                return;
            case 27:
                g54 g54Var = ((h54) this.b).c;
                if (g54Var != null) {
                    String trim2 = editable.toString().trim();
                    rp0 rp0Var = ((jp0) g54Var).a;
                    rp0Var.p2 = trim2;
                    rp0Var.b1(false, false);
                    rp0Var.b1(true, true);
                    return;
                }
                return;
            case 28:
                yh4 yh4Var = (yh4) ((f81) this.b).f;
                if (!TextUtils.equals(editable, yh4Var.x)) {
                    yh4Var.n = !TextUtils.isEmpty(editable);
                    yh4Var.x = pn.onlyEmojiSpans(editable);
                    rh4 rh4Var = yh4Var.M;
                    if (rh4Var != null) {
                        rh4Var.e(pn.cloneSpans(yh4Var.x, -1, rh4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    sh4 sh4Var = yh4Var.N;
                    if (sh4Var != null) {
                        ek ekVar = sh4Var.r;
                        if (yh4.u0(yh4Var.x)) {
                            if (yh4Var.y) {
                                i5 = 2131750658;
                            } else {
                                i5 = 2131750657;
                            }
                            str2 = rf6.M0(i5, null);
                        } else {
                            str2 = null;
                        }
                        ekVar.setText(str2);
                    }
                    if (yh4Var.s && TextUtils.isEmpty(yh4Var.x)) {
                        yh4.k0(yh4Var).setTitle(rf6.M0(2131750651, null));
                    } else {
                        yh4.m0(yh4Var).setTitle(pn.cloneSpans(yh4Var.x, -1, yh4.l0(yh4Var).getTitleFontMetricsInt()));
                    }
                }
                yh4Var.s0(true);
                return;
            default:
                vs4 vs4Var = (vs4) this.b;
                if (!vs4Var.K.isEmpty() && editable.length() > 0 && vs4Var.N >= 0) {
                    vs4Var.N = -1;
                    vs4Var.f();
                }
                vs4Var.b();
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
                sf1 sf1Var = (sf1) obj;
                yf1 yf1Var = sf1Var.c;
                String str = yf1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                yf1Var.r = charSequence2;
                yf1 yf1Var2 = sf1Var.c;
                uf1 uf1Var = yf1Var2.I;
                if (uf1Var != null && str != null) {
                    uf1Var.b(yf1Var2.r);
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
                return;
            case 18:
                gk2 gk2Var = (gk2) obj;
                if (charSequence.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                gk2Var.b2 = z;
                gk2Var.Z1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                gk2Var.e2 = ofFloat;
                ofFloat.addUpdateListener(new ls1(gk2Var, (byte) 16));
                boolean z2 = gk2Var.b2;
                ValueAnimator valueAnimator = gk2Var.e2;
                if (!z2) {
                    c50.p(1.5f, valueAnimator);
                    gk2Var.e2.setDuration(350L);
                } else {
                    valueAnimator.setDuration(220L);
                }
                gk2Var.e2.start();
                gk2Var.m();
                return;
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
                t7 t7Var = (t7) obj;
                p7 p7Var = t7Var.L;
                if (p7Var != null) {
                    p7Var.l(t7Var.e);
                }
                t7Var.k();
                if (!t7Var.k0.isEmpty() && !TextUtils.isEmpty(t7Var.e.getText()) && t7Var.l0 >= 0) {
                    t7Var.l0 = -1;
                    t7Var.F();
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
                sf1 sf1Var = (sf1) obj;
                yf1 yf1Var = sf1Var.c;
                String str = yf1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                yf1Var.r = charSequence2;
                yf1 yf1Var2 = sf1Var.c;
                uf1 uf1Var = yf1Var2.I;
                if (uf1Var != null && str != null) {
                    uf1Var.b(yf1Var2.r);
                }
                if (!yf1Var.n) {
                    yf1Var.j0(yf1Var.r);
                    return;
                }
                return;
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                return;
            case 15:
                ga2 ga2Var = (ga2) obj;
                if (!ga2Var.q0) {
                    String obj2 = ga2Var.b.getText().toString();
                    uf1 uf1Var2 = ga2Var.S;
                    if (uf1Var2 != null) {
                        uf1Var2.b(obj2);
                    }
                    ga2Var.j0(obj2);
                    return;
                }
                return;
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
