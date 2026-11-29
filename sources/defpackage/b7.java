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
        lab labVar;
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
        r14 = false;
        boolean z3 = false;
        int i4 = 0;
        z2 = false;
        z2 = false;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                return;
            case 1:
                String trim = editable.toString().trim();
                bd bdVar = ((xc) this.b).s;
                if (!TextUtils.equals(trim, bdVar.H)) {
                    bdVar.H = trim;
                    hm.r(bdVar.R);
                    hm.d3(bdVar.R, 300L);
                    return;
                }
                return;
            case 2:
                o oVar = (o) this.b;
                if (oVar.i0.a0 && (fbVar = oVar.j0) != null) {
                    if (editable != null) {
                        str3 = editable.toString();
                    }
                    fbVar.setInput(str3);
                    return;
                }
                return;
            case 3:
                au0 au0Var = (au0) this.b;
                nt0 nt0Var = au0Var.t0;
                TLRPC.TL_payments_starsRevenueStats h = ku0.g(au0.e0(au0Var)).h(au0Var.b, false);
                if (h == null) {
                    j = 0;
                } else {
                    j = h.status.available_balance.amount;
                }
                if (!TextUtils.isEmpty(editable)) {
                    j4 = Long.parseLong(editable.toString());
                }
                au0Var.Z = j4;
                if (j4 > j) {
                    au0Var.Z = j;
                    au0Var.X = true;
                    au0Var.a0.setText(Long.toString(j));
                    wc wcVar = au0Var.a0;
                    wcVar.setSelection(wcVar.getText().length());
                    au0Var.X = false;
                }
                if (au0Var.Z != j) {
                    z4 = false;
                }
                au0Var.Y = z4;
                hm.r(nt0Var);
                nt0Var.run();
                if (!au0Var.X) {
                    au0Var.Y = false;
                    return;
                }
                return;
            case 4:
                vc1 vc1Var = (vc1) this.b;
                if (vc1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z2 = true;
                }
                vc1Var.F(z2);
                return;
            case 5:
                md1 md1Var = (md1) this.b;
                if (!md1Var.H0 && md1Var.G0 && (labVar = md1Var.E0) != null) {
                    labVar.c = new SpannableStringBuilder(editable);
                    lab labVar2 = md1Var.E0;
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
                    int[] iArr2 = labVar2.d;
                    if (iArr2 != null && iArr2.length == (size << 2)) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j2 = iArr2[2];
                    } else {
                        j2 = labVar2.a;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j3 = iArr2[iArr2.length - 1];
                    } else {
                        j3 = labVar2.b;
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
                    labVar2.d = iArr3;
                    md1Var.E0.e = true;
                    return;
                }
                return;
            case 6:
                vf1 vf1Var = ((pf1) this.b).c;
                if (vf1Var.r.startsWith("@")) {
                    vf1Var.r = vf1Var.r.substring(1);
                }
                if (vf1Var.r.length() > 0) {
                    String str4 = "https://" + ye7.t1(vf1.b0(vf1Var)).N2 + "/" + vf1Var.r;
                    String a0 = nd6.a0("UsernameHelpLink", null, 2131743282, str4);
                    int indexOf = a0.indexOf(str4);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1((byte) 1, str4, vf1Var), indexOf, str4.length() + indexOf, 33);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                return;
            case 8:
                TextUtils.isEmpty(((y22) this.b).E);
                ((y22) this.b).E = editable.toString().trim();
                hm.r(((y22) this.b).b0);
                if (!TextUtils.isEmpty(((y22) this.b).E)) {
                    y22 y22Var = (y22) this.b;
                    String str5 = y22Var.E;
                    if (str5 != null && str5.length() >= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    y22Var.a0 = z;
                    y22 y22Var2 = (y22) this.b;
                    if (!TextUtils.equals(y22Var2.W, y22Var2.E)) {
                        ((y22) this.b).M.clear();
                        y22 y22Var3 = (y22) this.b;
                        y22Var3.c0 = 0;
                        y22Var3.d0 = false;
                    }
                    hm.d3(((y22) this.b).b0, 1500L);
                }
                hm.r(((y22) this.b).g0);
                if (!TextUtils.isEmpty(((y22) this.b).E)) {
                    y22 y22Var4 = (y22) this.b;
                    String str6 = y22Var4.E;
                    y22Var4.n0 = (str6 == null || str6.length() < 3 || TextUtils.isEmpty(ye7.t1(((y22) this.b).b.G3).m4.Q.f)) ? false : false;
                    y22 y22Var5 = (y22) this.b;
                    if (!TextUtils.equals(y22Var5.f0, y22Var5.E)) {
                        ((y22) this.b).N.clear();
                        ((y22) this.b).h0 = false;
                    }
                    hm.d3(((y22) this.b).g0, 1500L);
                }
                ((y22) this.b).S();
                return;
            case 9:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                c42 c42Var = (c42) this.b;
                if (!isEmpty) {
                    g44 g44Var = c42Var.H;
                    if (g44Var != null) {
                        g44Var.setText(nd6.M0(2131747866, null));
                    }
                } else {
                    aa9 adapter = c42Var.s.getAdapter();
                    c42 c42Var2 = (c42) this.b;
                    if (adapter != c42Var2.F) {
                        int O = c42.O(c42Var2);
                        ((c42) this.b).H.setText(nd6.M0(2131747922, null));
                        ((c42) this.b).H.c();
                        c42 c42Var3 = (c42) this.b;
                        c42Var3.s.setAdapter(c42Var3.F);
                        ((c42) this.b).F.f();
                        if (O > 0) {
                            ((c42) this.b).w.g1(0, -O);
                        }
                    }
                }
                y32 y32Var = ((c42) this.b).G;
                if (y32Var != null) {
                    if (y32Var.f != null) {
                        Utilities.g.a(y32Var.f);
                        y32Var.f = null;
                    }
                    int i11 = y32Var.h + 1;
                    y32Var.h = i11;
                    aq3 aq3Var = Utilities.g;
                    x32 x32Var = new x32(y32Var, obj, i11, (byte) 0);
                    y32Var.f = x32Var;
                    aq3Var.d(x32Var, 300L);
                    return;
                }
                return;
            case 10:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                i82 i82Var = (i82) this.b;
                fv fvVar = i82Var.s;
                g44 g44Var2 = i82Var.F;
                f82 f82Var = i82Var.y;
                if (!isEmpty2) {
                    if (g44Var2 != null) {
                        g44Var2.setText(nd6.M0(2131747866, null));
                    }
                } else if (fvVar.getAdapter() != f82Var) {
                    int O2 = i82.O(i82Var);
                    g44Var2.c();
                    fvVar.setAdapter(f82Var);
                    f82Var.f();
                    if (O2 > 0) {
                        i82Var.w.g1(0, -O2);
                    }
                }
                g82 g82Var = i82Var.E;
                if (g82Var != null) {
                    i82 i82Var2 = g82Var.f;
                    fv fvVar2 = i82Var2.s;
                    ArrayList arrayList3 = g82Var.d;
                    arrayList3.clear();
                    g82Var.e = obj2;
                    String I3 = hm.I3(obj2);
                    if (I3.startsWith("/")) {
                        I3 = I3.substring(1);
                    }
                    ArrayList arrayList4 = q39.f(aec.t0).b;
                    for (int i12 = 0; i12 < arrayList4.size(); i12++) {
                        p39 p39Var = (p39) arrayList4.get(i12);
                        if (!q39.g(p39Var.b)) {
                            String I32 = hm.I3(p39Var.b);
                            if (I32.startsWith(I3) || I32.contains(" ".concat(I3))) {
                                arrayList3.add(p39Var);
                            }
                        }
                    }
                    aa9 adapter2 = fvVar2.getAdapter();
                    g82 g82Var2 = i82Var2.E;
                    if (adapter2 != g82Var2) {
                        fvVar2.setAdapter(g82Var2);
                    }
                    g82Var.f();
                    return;
                }
                return;
            case 11:
                ja2 ja2Var = (ja2) this.b;
                ja2Var.r.j(5L, ja2Var.w.getText().toString(), null, null);
                mc0 mc0Var = ja2Var.e;
                if (mc0Var != null) {
                    mc0Var.invalidate();
                    return;
                }
                return;
            case 12:
                ((ya2) this.b).b0();
                return;
            case 13:
                ve2 ve2Var = (ve2) this.b;
                we2 we2Var = ve2Var.e;
                if (!ve2Var.d) {
                    we2Var.T = editable.toString();
                    xa9 L = we2Var.b.L(we2Var.v0);
                    if (L != null) {
                        we2Var.r0(L.a);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                sh2 sh2Var = (sh2) this.b;
                sh2Var.y = false;
                lh2 lh2Var = sh2Var.G;
                hm.r(lh2Var);
                if (TextUtils.isEmpty(sh2Var.f.getText())) {
                    sh2Var.E = null;
                    sh2Var.d.b();
                } else {
                    sh2Var.y = true;
                    hm.d3(lh2Var, 800L);
                }
                sh2Var.c.g3.O(true);
                sh2Var.g0();
                return;
            case 15:
                return;
            case 16:
                ((dp2) this.b).Z();
                return;
            case 17:
                xz2 xz2Var = (xz2) this.b;
                xz2Var.T0();
                xz2Var.X1 = editable.toString();
                xz2Var.Y1.O(true);
                return;
            case 18:
                io3 io3Var = (io3) this.b;
                if (!io3Var.M) {
                    byte b = io3Var.r;
                    if (b == 1) {
                        io3Var.O = io3Var.N.length();
                        io3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z3 = true;
                        }
                        io3Var.P = z3;
                        return;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        io3Var.o();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 19:
                gv3 gv3Var = (gv3) this.b;
                if (gv3Var.Y1 != gv3Var.getLineCount()) {
                    if (!gv3Var.Z1 && gv3Var.getMeasuredWidth() > 0) {
                        gv3Var.G(gv3Var.Y1, gv3Var.getLineCount());
                    }
                    gv3Var.Y1 = gv3Var.getLineCount();
                    return;
                }
                return;
            case 20:
                ((zc7) this.b).run();
                return;
            case 21:
                yx3 yx3Var = (yx3) this.b;
                ImageView imageView = yx3Var.r;
                l7 l7Var = yx3Var.e;
                if (!yx3Var.s) {
                    yx3Var.d(false);
                    String obj3 = l7Var.getText().toString();
                    if (TextUtils.isEmpty(obj3)) {
                        str = null;
                    } else {
                        str = obj3;
                    }
                    kfc kfcVar = yx3Var.x;
                    if (kfcVar != null) {
                        kfcVar.a(str, -1);
                    }
                    xx3 xx3Var = yx3Var.h;
                    if (xx3Var != null) {
                        xx3Var.K1(null);
                        yx3Var.h.L1(TextUtils.isEmpty(obj3), true);
                    }
                    if (l7Var != null) {
                        l7Var.animate().cancel();
                        ViewPropertyAnimator translationX = l7Var.animate().translationX(0.0f);
                        r53 r53Var = r53.h;
                        translationX.setInterpolator(r53Var).start();
                        if (imageView != null && yx3Var.n != (!TextUtils.isEmpty(l7Var.getText()))) {
                            yx3Var.n = !yx3Var.n;
                            imageView.animate().cancel();
                            if (yx3Var.n) {
                                imageView.setVisibility(0);
                            }
                            ViewPropertyAnimator animate = imageView.animate();
                            float f3 = 0.7f;
                            if (yx3Var.n) {
                                f = 1.0f;
                            } else {
                                f = 0.7f;
                            }
                            ViewPropertyAnimator scaleX = animate.scaleX(f);
                            if (yx3Var.n) {
                                f3 = 1.0f;
                            }
                            ViewPropertyAnimator scaleY = scaleX.scaleY(f3);
                            if (yx3Var.n) {
                                f2 = 1.0f;
                            }
                            ViewPropertyAnimator duration = scaleY.alpha(f2).withEndAction(new zw3(this, (byte) 3)).setInterpolator(r53Var).setDuration(320L);
                            if (yx3Var.n) {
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
            case 22:
                h34 h34Var = (h34) this.b;
                h34Var.g(false);
                f34 f34Var = h34Var.d;
                String obj4 = f34Var.getText().toString();
                h34Var.b(obj4, true);
                g34 g34Var = h34Var.r;
                if (g34Var != null) {
                    g34Var.K1(null);
                    g34Var.L1(TextUtils.isEmpty(obj4), true);
                }
                h34Var.f(!TextUtils.isEmpty(obj4));
                if (f34Var != null) {
                    f34Var.clearAnimation();
                    f34Var.animate().translationX(0.0f).setInterpolator(r53.h).start();
                }
                h34Var.c(false);
                return;
            case 23:
                c54 c54Var = ((d54) this.b).c;
                if (c54Var != null) {
                    String trim2 = editable.toString().trim();
                    ap0 ap0Var = ((so0) c54Var).a;
                    ap0Var.q2 = trim2;
                    ap0Var.g1(false, false);
                    ap0Var.g1(true, true);
                    return;
                }
                return;
            case 24:
                rg4 rg4Var = ((og4) this.b).e;
                if (!TextUtils.equals(editable, rg4Var.x)) {
                    rg4Var.n = !TextUtils.isEmpty(editable);
                    rg4Var.x = hn.onlyEmojiSpans(editable);
                    gg4 gg4Var = rg4Var.J;
                    if (gg4Var != null) {
                        gg4Var.e(hn.cloneSpans(rg4Var.x, -1, gg4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    hg4 hg4Var = rg4Var.K;
                    if (hg4Var != null) {
                        sj sjVar = hg4Var.r;
                        if (rg4.n0(rg4Var.x)) {
                            if (rg4Var.y) {
                                i3 = 2131750668;
                            } else {
                                i3 = 2131750667;
                            }
                            str2 = nd6.M0(i3, null);
                        } else {
                            str2 = null;
                        }
                        sjVar.setText(str2);
                    }
                    if (rg4Var.s && TextUtils.isEmpty(rg4Var.x)) {
                        rg4.d0(rg4Var).setTitle(nd6.M0(2131750661, null));
                    } else {
                        rg4.f0(rg4Var).setTitle(hn.cloneSpans(rg4Var.x, -1, rg4.e0(rg4Var).getTitleFontMetricsInt()));
                    }
                }
                rg4Var.l0(true);
                return;
            case 25:
                tr4 tr4Var = (tr4) this.b;
                if (!tr4Var.H.isEmpty() && editable.length() > 0 && tr4Var.K >= 0) {
                    tr4Var.K = -1;
                    tr4Var.f();
                }
                tr4Var.b();
                return;
            case 26:
                le5 le5Var = (le5) this.b;
                if (le5Var.f.r.length() != 0) {
                    je5 je5Var = le5Var.w;
                    boolean z5 = je5Var.n;
                    if (!z5) {
                        le5Var.U = true;
                        le5Var.T = true;
                        if (!z5) {
                            je5Var.n = true;
                            je5Var.f();
                        }
                        le5Var.n.setFastScrollVisible(false);
                        le5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    le5Var.w.L(le5Var.f.r.getText().toString());
                    le5Var.s.e(true, false);
                    return;
                }
                le5Var.U = false;
                le5Var.T = false;
                je5 je5Var2 = le5Var.w;
                if (je5Var2.n) {
                    je5Var2.n = false;
                    je5Var2.f();
                }
                le5Var.w.L(null);
                le5Var.n.setFastScrollVisible(true);
                le5Var.n.setVerticalScrollBarEnabled(false);
                le5Var.u0(0);
                return;
            case 27:
                se6 se6Var = (se6) this.b;
                if (!se6Var.c) {
                    se6Var.E = false;
                    se6Var.y = editable.toString();
                    se6Var.Z(true);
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
            case 5:
                return;
            case 6:
                pf1 pf1Var = (pf1) obj;
                vf1 vf1Var = pf1Var.c;
                String str = vf1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                vf1Var.r = charSequence2;
                vf1 vf1Var2 = pf1Var.c;
                rf1 rf1Var = vf1Var2.F;
                if (rf1Var != null && str != null) {
                    rf1Var.b(vf1Var2.r);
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
            case 14:
                return;
            case 15:
                gl2 gl2Var = (gl2) obj;
                if (charSequence.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                gl2Var.Y1 = z;
                gl2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                gl2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new ft1(gl2Var, (byte) 13));
                boolean z2 = gl2Var.Y1;
                ValueAnimator valueAnimator = gl2Var.b2;
                if (!z2) {
                    b10.o(1.5f, valueAnimator);
                    gl2Var.b2.setDuration(350L);
                } else {
                    valueAnimator.setDuration(220L);
                }
                gl2Var.b2.start();
                gl2Var.m();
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
                return;
            default:
                dh6 dh6Var = (dh6) obj;
                xg6 xg6Var = dh6Var.T;
                if (dh6Var.S) {
                    dh6Var.removeCallbacks(xg6Var);
                    xg6Var.run();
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
            case 5:
                return;
            case 6:
                pf1 pf1Var = (pf1) obj;
                vf1 vf1Var = pf1Var.c;
                String str = vf1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                vf1Var.r = charSequence2;
                vf1 vf1Var2 = pf1Var.c;
                rf1 rf1Var = vf1Var2.F;
                if (rf1Var != null && str != null) {
                    rf1Var.b(vf1Var2.r);
                }
                if (!vf1Var.n) {
                    vf1Var.c0(vf1Var.r);
                    return;
                }
                return;
            case 7:
                gj1 gj1Var = (gj1) obj;
                gj1Var.e0(gj1Var.y.getText().toString());
                return;
            case 8:
            case 9:
            case 10:
            case 11:
                return;
            case 12:
                ya2 ya2Var = (ya2) obj;
                if (!ya2Var.n0) {
                    String obj2 = ya2Var.b.getText().toString();
                    rf1 rf1Var2 = ya2Var.P;
                    if (rf1Var2 != null) {
                        rf1Var2.b(obj2);
                    }
                    ya2Var.c0(obj2);
                    return;
                }
                return;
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

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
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
