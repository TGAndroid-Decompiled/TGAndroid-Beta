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
public final class b7 implements TextWatcher {
    public final byte a;
    public final Object b;

    public b7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        fb fbVar;
        long j;
        boolean z;
        boolean z2;
        kbb kbbVar;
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
        boolean z6 = true;
        switch (this.a) {
            case 0:
                return;
            case 1:
                o oVar = (o) this.b;
                if (oVar.i0.a0 && (fbVar = oVar.j0) != null) {
                    if (editable != null) {
                        str3 = editable.toString();
                    }
                    fbVar.setInput(str3);
                    return;
                }
                return;
            case 2:
                at0 at0Var = (at0) this.b;
                ms0 ms0Var = at0Var.t0;
                TLRPC.TL_payments_starsRevenueStats h = kt0.g(at0.d0(at0Var)).h(at0Var.b, false);
                if (h == null) {
                    j = 0;
                } else {
                    j = h.status.available_balance.amount;
                }
                if (!TextUtils.isEmpty(editable)) {
                    j4 = Long.parseLong(editable.toString());
                }
                at0Var.Z = j4;
                if (j4 > j) {
                    at0Var.Z = j;
                    z = true;
                    at0Var.X = true;
                    at0Var.a0.setText(Long.toString(j));
                    xs0 xs0Var = at0Var.a0;
                    xs0Var.setSelection(xs0Var.getText().length());
                    at0Var.X = false;
                } else {
                    z = true;
                }
                if (at0Var.Z == j) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                at0Var.Y = z2;
                hl.r(ms0Var);
                ms0Var.run();
                if (!at0Var.X) {
                    at0Var.Y = false;
                    return;
                }
                return;
            case 3:
                wb1 wb1Var = (wb1) this.b;
                if (wb1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z4 = true;
                }
                wb1Var.F(z4);
                return;
            case 4:
                nc1 nc1Var = (nc1) this.b;
                if (!nc1Var.H0 && nc1Var.G0 && (kbbVar = nc1Var.E0) != null) {
                    kbbVar.c = new SpannableStringBuilder(editable);
                    kbb kbbVar2 = nc1Var.E0;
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
                    int[] iArr2 = kbbVar2.d;
                    if (iArr2 != null && iArr2.length == (size << 2)) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j2 = iArr2[2];
                    } else {
                        j2 = kbbVar2.a;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j3 = iArr2[iArr2.length - 1];
                    } else {
                        j3 = kbbVar2.b;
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
                    kbbVar2.d = iArr3;
                    nc1Var.E0.e = true;
                    return;
                }
                return;
            case 5:
                xe1 xe1Var = ((re1) this.b).c;
                if (xe1Var.r.startsWith("@")) {
                    xe1Var.r = xe1Var.r.substring(1);
                }
                if (xe1Var.r.length() > 0) {
                    String str4 = "https://" + ef7.s1(xe1.a0(xe1Var)).N2 + "/" + xe1Var.r;
                    String a0 = xd6.a0("UsernameHelpLink", null, 2131743306, str4);
                    int indexOf = a0.indexOf(str4);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1((byte) 1, str4, xe1Var), indexOf, str4.length() + indexOf, 33);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                return;
            case 7:
                TextUtils.isEmpty(((c22) this.b).E);
                ((c22) this.b).E = editable.toString().trim();
                hl.r(((c22) this.b).b0);
                if (!TextUtils.isEmpty(((c22) this.b).E)) {
                    c22 c22Var = (c22) this.b;
                    String str5 = c22Var.E;
                    if (str5 != null && str5.length() >= 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c22Var.a0 = z3;
                    c22 c22Var2 = (c22) this.b;
                    if (!TextUtils.equals(c22Var2.W, c22Var2.E)) {
                        ((c22) this.b).M.clear();
                        c22 c22Var3 = (c22) this.b;
                        c22Var3.c0 = 0;
                        c22Var3.d0 = false;
                    }
                    hl.e3(((c22) this.b).b0, 1500L);
                }
                hl.r(((c22) this.b).g0);
                if (!TextUtils.isEmpty(((c22) this.b).E)) {
                    c22 c22Var4 = (c22) this.b;
                    String str6 = c22Var4.E;
                    c22Var4.n0 = (str6 == null || str6.length() < 3 || TextUtils.isEmpty(ef7.s1(((c22) this.b).b.G3).l4.Q.f)) ? false : false;
                    c22 c22Var5 = (c22) this.b;
                    if (!TextUtils.equals(c22Var5.f0, c22Var5.E)) {
                        ((c22) this.b).N.clear();
                        ((c22) this.b).h0 = false;
                    }
                    hl.e3(((c22) this.b).g0, 1500L);
                }
                ((c22) this.b).S();
                return;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                g32 g32Var = (g32) this.b;
                if (!isEmpty) {
                    n34 n34Var = g32Var.H;
                    if (n34Var != null) {
                        n34Var.setText(xd6.M0(2131747890, null));
                    }
                } else {
                    xa9 adapter = g32Var.s.getAdapter();
                    g32 g32Var2 = (g32) this.b;
                    if (adapter != g32Var2.F) {
                        int O = g32.O(g32Var2);
                        ((g32) this.b).H.setText(xd6.M0(2131747946, null));
                        ((g32) this.b).H.c();
                        g32 g32Var3 = (g32) this.b;
                        g32Var3.s.setAdapter(g32Var3.F);
                        ((g32) this.b).F.f();
                        if (O > 0) {
                            ((g32) this.b).w.g1(0, -O);
                        }
                    }
                }
                c32 c32Var = ((g32) this.b).G;
                if (c32Var != null) {
                    if (c32Var.f != null) {
                        Utilities.g.a(c32Var.f);
                        c32Var.f = null;
                    }
                    int i13 = c32Var.h + 1;
                    c32Var.h = i13;
                    gp3 gp3Var = Utilities.g;
                    b32 b32Var = new b32(c32Var, obj, i13, (byte) 0);
                    c32Var.f = b32Var;
                    gp3Var.d(b32Var, 300L);
                    return;
                }
                return;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                m72 m72Var = (m72) this.b;
                fu fuVar = m72Var.s;
                n34 n34Var2 = m72Var.F;
                j72 j72Var = m72Var.y;
                if (!isEmpty2) {
                    if (n34Var2 != null) {
                        n34Var2.setText(xd6.M0(2131747890, null));
                    }
                } else if (fuVar.getAdapter() != j72Var) {
                    int O2 = m72.O(m72Var);
                    n34Var2.c();
                    fuVar.setAdapter(j72Var);
                    j72Var.f();
                    if (O2 > 0) {
                        m72Var.w.g1(0, -O2);
                    }
                }
                k72 k72Var = m72Var.E;
                if (k72Var != null) {
                    m72 m72Var2 = k72Var.f;
                    fu fuVar2 = m72Var2.s;
                    ArrayList arrayList3 = k72Var.d;
                    arrayList3.clear();
                    k72Var.e = obj2;
                    String J3 = hl.J3(obj2);
                    if (J3.startsWith("/")) {
                        J3 = J3.substring(1);
                    }
                    ArrayList arrayList4 = p49.f(wec.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        o49 o49Var = (o49) arrayList4.get(i14);
                        if (!p49.g(o49Var.b)) {
                            String J32 = hl.J3(o49Var.b);
                            if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                arrayList3.add(o49Var);
                            }
                        }
                    }
                    xa9 adapter2 = fuVar2.getAdapter();
                    k72 k72Var2 = m72Var2.E;
                    if (adapter2 != k72Var2) {
                        fuVar2.setAdapter(k72Var2);
                    }
                    k72Var.f();
                    return;
                }
                return;
            case 10:
                n92 n92Var = (n92) this.b;
                n92Var.r.j(5L, n92Var.w.getText().toString(), null, null);
                mb0 mb0Var = n92Var.e;
                if (mb0Var != null) {
                    mb0Var.invalidate();
                    return;
                }
                return;
            case 11:
                ((ca2) this.b).a0();
                return;
            case 12:
                yd2 yd2Var = (yd2) this.b;
                zd2 zd2Var = yd2Var.e;
                if (!yd2Var.d) {
                    zd2Var.T = editable.toString();
                    ub9 L = zd2Var.b.L(zd2Var.v0);
                    if (L != null) {
                        zd2Var.q0(L.a);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                wg2 wg2Var = (wg2) this.b;
                wg2Var.y = false;
                pg2 pg2Var = wg2Var.G;
                hl.r(pg2Var);
                if (TextUtils.isEmpty(wg2Var.f.getText())) {
                    wg2Var.E = null;
                    wg2Var.d.b();
                } else {
                    wg2Var.y = true;
                    hl.e3(pg2Var, 800L);
                }
                wg2Var.c.g3.O(true);
                wg2Var.f0();
                return;
            case 14:
                return;
            case 15:
                ((ho2) this.b).Y();
                return;
            case 16:
                cz2 cz2Var = (cz2) this.b;
                cz2Var.T0();
                cz2Var.X1 = editable.toString();
                cz2Var.Y1.O(true);
                return;
            case 17:
                on3 on3Var = (on3) this.b;
                if (!on3Var.M) {
                    byte b = on3Var.r;
                    if (b == 1) {
                        on3Var.O = on3Var.N.length();
                        on3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z5 = true;
                        }
                        on3Var.P = z5;
                        return;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        on3Var.o();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 18:
                lu3 lu3Var = (lu3) this.b;
                if (lu3Var.Y1 != lu3Var.getLineCount()) {
                    if (!lu3Var.Z1 && lu3Var.getMeasuredWidth() > 0) {
                        lu3Var.G(lu3Var.Y1, lu3Var.getLineCount());
                    }
                    lu3Var.Y1 = lu3Var.getLineCount();
                    return;
                }
                return;
            case 19:
                ((fd7) this.b).run();
                return;
            case 20:
                ex3 ex3Var = (ex3) this.b;
                ImageView imageView = ex3Var.r;
                l7 l7Var = ex3Var.e;
                if (!ex3Var.s) {
                    ex3Var.d(false);
                    String obj3 = l7Var.getText().toString();
                    if (TextUtils.isEmpty(obj3)) {
                        str = null;
                    } else {
                        str = obj3;
                    }
                    ggc ggcVar = ex3Var.x;
                    if (ggcVar != null) {
                        ggcVar.a(str, -1);
                    }
                    dx3 dx3Var = ex3Var.h;
                    if (dx3Var != null) {
                        dx3Var.L1(null);
                        ex3Var.h.M1(TextUtils.isEmpty(obj3), true);
                    }
                    if (l7Var != null) {
                        l7Var.animate().cancel();
                        ViewPropertyAnimator translationX = l7Var.animate().translationX(0.0f);
                        v43 v43Var = v43.h;
                        translationX.setInterpolator(v43Var).start();
                        if (imageView != null && ex3Var.n != (!TextUtils.isEmpty(l7Var.getText()))) {
                            ex3Var.n = !ex3Var.n;
                            imageView.animate().cancel();
                            if (ex3Var.n) {
                                imageView.setVisibility(0);
                            }
                            ViewPropertyAnimator animate = imageView.animate();
                            float f3 = 0.7f;
                            if (ex3Var.n) {
                                f = 1.0f;
                            } else {
                                f = 0.7f;
                            }
                            ViewPropertyAnimator scaleX = animate.scaleX(f);
                            if (ex3Var.n) {
                                f3 = 1.0f;
                            }
                            ViewPropertyAnimator scaleY = scaleX.scaleY(f3);
                            if (ex3Var.n) {
                                f2 = 1.0f;
                            }
                            ViewPropertyAnimator duration = scaleY.alpha(f2).withEndAction(new xw3(this, (byte) 1)).setInterpolator(v43Var).setDuration(320L);
                            if (ex3Var.n) {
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
                o24 o24Var = (o24) this.b;
                o24Var.g(false);
                m24 m24Var = o24Var.d;
                String obj4 = m24Var.getText().toString();
                o24Var.b(obj4, true);
                n24 n24Var = o24Var.r;
                if (n24Var != null) {
                    n24Var.L1(null);
                    n24Var.M1(TextUtils.isEmpty(obj4), true);
                }
                o24Var.f(!TextUtils.isEmpty(obj4));
                if (m24Var != null) {
                    m24Var.clearAnimation();
                    m24Var.animate().translationX(0.0f).setInterpolator(v43.h).start();
                }
                o24Var.c(false);
                return;
            case 22:
                j44 j44Var = ((k44) this.b).c;
                if (j44Var != null) {
                    String trim = editable.toString().trim();
                    ao0 ao0Var = ((sn0) j44Var).a;
                    ao0Var.q2 = trim;
                    ao0Var.g1(false, false);
                    ao0Var.g1(true, true);
                    return;
                }
                return;
            case 23:
                qg4 qg4Var = ((ng4) this.b).e;
                if (!TextUtils.equals(editable, qg4Var.x)) {
                    qg4Var.n = !TextUtils.isEmpty(editable);
                    qg4Var.x = hm.onlyEmojiSpans(editable);
                    fg4 fg4Var = qg4Var.J;
                    if (fg4Var != null) {
                        fg4Var.e(hm.cloneSpans(qg4Var.x, -1, fg4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    gg4 gg4Var = qg4Var.K;
                    if (gg4Var != null) {
                        si siVar = gg4Var.r;
                        if (qg4.m0(qg4Var.x)) {
                            if (qg4Var.y) {
                                i4 = 2131750692;
                            } else {
                                i4 = 2131750691;
                            }
                            str2 = xd6.M0(i4, null);
                        } else {
                            str2 = null;
                        }
                        siVar.setText(str2);
                    }
                    if (qg4Var.s && TextUtils.isEmpty(qg4Var.x)) {
                        qg4.c0(qg4Var).setTitle(xd6.M0(2131750685, null));
                    } else {
                        qg4.e0(qg4Var).setTitle(hm.cloneSpans(qg4Var.x, -1, qg4.d0(qg4Var).getTitleFontMetricsInt()));
                    }
                }
                qg4Var.k0(true);
                return;
            case 24:
                tr4 tr4Var = (tr4) this.b;
                if (!tr4Var.H.isEmpty() && editable.length() > 0 && tr4Var.K >= 0) {
                    tr4Var.K = -1;
                    tr4Var.f();
                }
                tr4Var.b();
                return;
            case 25:
                te5 te5Var = (te5) this.b;
                if (te5Var.f.r.length() != 0) {
                    re5 re5Var = te5Var.w;
                    boolean z7 = re5Var.n;
                    if (!z7) {
                        te5Var.U = true;
                        te5Var.T = true;
                        if (!z7) {
                            re5Var.n = true;
                            re5Var.f();
                        }
                        te5Var.n.setFastScrollVisible(false);
                        te5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    te5Var.w.L(te5Var.f.r.getText().toString());
                    te5Var.s.e(true, false);
                    return;
                }
                te5Var.U = false;
                te5Var.T = false;
                re5 re5Var2 = te5Var.w;
                if (re5Var2.n) {
                    re5Var2.n = false;
                    re5Var2.f();
                }
                te5Var.w.L(null);
                te5Var.n.setFastScrollVisible(true);
                te5Var.n.setVerticalScrollBarEnabled(false);
                te5Var.t0(0);
                return;
            case 26:
                cf6 cf6Var = (cf6) this.b;
                if (!cf6Var.c) {
                    cf6Var.E = false;
                    cf6Var.y = editable.toString();
                    cf6Var.Y(true);
                    return;
                }
                return;
            case 27:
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
                re1 re1Var = (re1) obj;
                xe1 xe1Var = re1Var.c;
                String str = xe1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                xe1Var.r = charSequence2;
                xe1 xe1Var2 = re1Var.c;
                te1 te1Var = xe1Var2.F;
                if (te1Var != null && str != null) {
                    te1Var.b(xe1Var2.r);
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
                ik2 ik2Var = (ik2) obj;
                if (charSequence.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                ik2Var.Y1 = z;
                ik2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ik2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new dz1(ik2Var, (byte) 12));
                boolean z2 = ik2Var.Y1;
                ValueAnimator valueAnimator = ik2Var.b2;
                if (!z2) {
                    b00.o(1.5f, valueAnimator);
                    ik2Var.b2.setDuration(350L);
                } else {
                    valueAnimator.setDuration(220L);
                }
                ik2Var.b2.start();
                ik2Var.m();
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
                return;
            case 27:
                nh6 nh6Var = (nh6) obj;
                hh6 hh6Var = nh6Var.T;
                if (nh6Var.S) {
                    nh6Var.removeCallbacks(hh6Var);
                    hh6Var.run();
                    return;
                }
                return;
            default:
                fi6 fi6Var = (fi6) obj;
                di6 di6Var = fi6Var.y;
                if (fi6Var.x) {
                    fi6Var.removeCallbacks(di6Var);
                    di6Var.run();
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
                r7 r7Var = (r7) obj;
                n7 n7Var = r7Var.I;
                if (n7Var != null) {
                    n7Var.l(r7Var.e);
                }
                r7Var.k();
                if (!r7Var.h0.isEmpty() && !TextUtils.isEmpty(r7Var.e.getText()) && r7Var.i0 >= 0) {
                    r7Var.i0 = -1;
                    r7Var.E();
                    return;
                }
                return;
            case 1:
            case 2:
            case 3:
            case 4:
                return;
            case 5:
                re1 re1Var = (re1) obj;
                xe1 xe1Var = re1Var.c;
                String str = xe1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                xe1Var.r = charSequence2;
                xe1 xe1Var2 = re1Var.c;
                te1 te1Var = xe1Var2.F;
                if (te1Var != null && str != null) {
                    te1Var.b(xe1Var2.r);
                }
                if (!xe1Var.n) {
                    xe1Var.b0(xe1Var.r);
                    return;
                }
                return;
            case 6:
                ii1 ii1Var = (ii1) obj;
                ii1Var.d0(ii1Var.y.getText().toString());
                return;
            case 7:
            case 8:
            case 9:
            case 10:
                return;
            case 11:
                ca2 ca2Var = (ca2) obj;
                if (!ca2Var.n0) {
                    String obj2 = ca2Var.b.getText().toString();
                    te1 te1Var2 = ca2Var.P;
                    if (te1Var2 != null) {
                        te1Var2.b(obj2);
                    }
                    ca2Var.b0(obj2);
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
