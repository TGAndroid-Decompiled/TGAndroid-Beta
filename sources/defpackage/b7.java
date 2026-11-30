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
        eb ebVar;
        long j;
        boolean z;
        boolean z2;
        dab dabVar;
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
                if (oVar.i0.a0 && (ebVar = oVar.j0) != null) {
                    if (editable != null) {
                        str3 = editable.toString();
                    }
                    ebVar.setInput(str3);
                    return;
                }
                return;
            case 2:
                at0 at0Var = (at0) this.b;
                ms0 ms0Var = at0Var.t0;
                TLRPC.TL_payments_starsRevenueStats h = kt0.g(at0.c0(at0Var)).h(at0Var.b, false);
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
                gl.r(ms0Var);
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
                mc1 mc1Var = (mc1) this.b;
                if (!mc1Var.H0 && mc1Var.G0 && (dabVar = mc1Var.E0) != null) {
                    dabVar.c = new SpannableStringBuilder(editable);
                    dab dabVar2 = mc1Var.E0;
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
                    int[] iArr2 = dabVar2.d;
                    if (iArr2 != null && iArr2.length == (size << 2)) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j2 = iArr2[2];
                    } else {
                        j2 = dabVar2.a;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j3 = iArr2[iArr2.length - 1];
                    } else {
                        j3 = dabVar2.b;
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
                    dabVar2.d = iArr3;
                    mc1Var.E0.e = true;
                    return;
                }
                return;
            case 5:
                xe1 xe1Var = ((re1) this.b).c;
                if (xe1Var.r.startsWith("@")) {
                    xe1Var.r = xe1Var.r.substring(1);
                }
                if (xe1Var.r.length() > 0) {
                    String str4 = "https://" + ce7.s1(xe1.Z(xe1Var)).N2 + "/" + xe1Var.r;
                    String a0 = sc6.a0("UsernameHelpLink", null, 2131743306, str4);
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
                gl.r(((c22) this.b).b0);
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
                    gl.e3(((c22) this.b).b0, 1500L);
                }
                gl.r(((c22) this.b).g0);
                if (!TextUtils.isEmpty(((c22) this.b).E)) {
                    c22 c22Var4 = (c22) this.b;
                    String str6 = c22Var4.E;
                    c22Var4.n0 = (str6 == null || str6.length() < 3 || TextUtils.isEmpty(ce7.s1(((c22) this.b).b.G3).l4.Q.f)) ? false : false;
                    c22 c22Var5 = (c22) this.b;
                    if (!TextUtils.equals(c22Var5.f0, c22Var5.E)) {
                        ((c22) this.b).N.clear();
                        ((c22) this.b).h0 = false;
                    }
                    gl.e3(((c22) this.b).g0, 1500L);
                }
                ((c22) this.b).S();
                return;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                g32 g32Var = (g32) this.b;
                if (!isEmpty) {
                    k34 k34Var = g32Var.H;
                    if (k34Var != null) {
                        k34Var.setText(sc6.M0(2131747890, null));
                    }
                } else {
                    r99 adapter = g32Var.s.getAdapter();
                    g32 g32Var2 = (g32) this.b;
                    if (adapter != g32Var2.F) {
                        int O = g32.O(g32Var2);
                        ((g32) this.b).H.setText(sc6.M0(2131747946, null));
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
                    dp3 dp3Var = Utilities.g;
                    b32 b32Var = new b32(c32Var, obj, i13, (byte) 0);
                    c32Var.f = b32Var;
                    dp3Var.d(b32Var, 300L);
                    return;
                }
                return;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                l72 l72Var = (l72) this.b;
                fu fuVar = l72Var.s;
                k34 k34Var2 = l72Var.F;
                i72 i72Var = l72Var.y;
                if (!isEmpty2) {
                    if (k34Var2 != null) {
                        k34Var2.setText(sc6.M0(2131747890, null));
                    }
                } else if (fuVar.getAdapter() != i72Var) {
                    int O2 = l72.O(l72Var);
                    k34Var2.c();
                    fuVar.setAdapter(i72Var);
                    i72Var.f();
                    if (O2 > 0) {
                        l72Var.w.g1(0, -O2);
                    }
                }
                j72 j72Var = l72Var.E;
                if (j72Var != null) {
                    l72 l72Var2 = j72Var.f;
                    fu fuVar2 = l72Var2.s;
                    ArrayList arrayList3 = j72Var.d;
                    arrayList3.clear();
                    j72Var.e = obj2;
                    String J3 = gl.J3(obj2);
                    if (J3.startsWith("/")) {
                        J3 = J3.substring(1);
                    }
                    ArrayList arrayList4 = j39.f(pdc.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        i39 i39Var = (i39) arrayList4.get(i14);
                        if (!j39.g(i39Var.b)) {
                            String J32 = gl.J3(i39Var.b);
                            if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                arrayList3.add(i39Var);
                            }
                        }
                    }
                    r99 adapter2 = fuVar2.getAdapter();
                    j72 j72Var2 = l72Var2.E;
                    if (adapter2 != j72Var2) {
                        fuVar2.setAdapter(j72Var2);
                    }
                    j72Var.f();
                    return;
                }
                return;
            case 10:
                m92 m92Var = (m92) this.b;
                m92Var.r.j(5L, m92Var.w.getText().toString(), null, null);
                mb0 mb0Var = m92Var.e;
                if (mb0Var != null) {
                    mb0Var.invalidate();
                    return;
                }
                return;
            case 11:
                ((ba2) this.b).Z();
                return;
            case 12:
                xd2 xd2Var = (xd2) this.b;
                yd2 yd2Var = xd2Var.e;
                if (!xd2Var.d) {
                    yd2Var.T = editable.toString();
                    na9 L = yd2Var.b.L(yd2Var.v0);
                    if (L != null) {
                        yd2Var.p0(L.a);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                vg2 vg2Var = (vg2) this.b;
                vg2Var.y = false;
                og2 og2Var = vg2Var.G;
                gl.r(og2Var);
                if (TextUtils.isEmpty(vg2Var.f.getText())) {
                    vg2Var.E = null;
                    vg2Var.d.b();
                } else {
                    vg2Var.y = true;
                    gl.e3(og2Var, 800L);
                }
                vg2Var.c.g3.O(true);
                vg2Var.e0();
                return;
            case 14:
                return;
            case 15:
                ((go2) this.b).X();
                return;
            case 16:
                az2 az2Var = (az2) this.b;
                az2Var.T0();
                az2Var.X1 = editable.toString();
                az2Var.Y1.O(true);
                return;
            case 17:
                ln3 ln3Var = (ln3) this.b;
                if (!ln3Var.M) {
                    byte b = ln3Var.r;
                    if (b == 1) {
                        ln3Var.O = ln3Var.N.length();
                        ln3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z5 = true;
                        }
                        ln3Var.P = z5;
                        return;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        ln3Var.o();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 18:
                hu3 hu3Var = (hu3) this.b;
                if (hu3Var.Y1 != hu3Var.getLineCount()) {
                    if (!hu3Var.Z1 && hu3Var.getMeasuredWidth() > 0) {
                        hu3Var.G(hu3Var.Y1, hu3Var.getLineCount());
                    }
                    hu3Var.Y1 = hu3Var.getLineCount();
                    return;
                }
                return;
            case 19:
                ((dc7) this.b).run();
                return;
            case 20:
                bx3 bx3Var = (bx3) this.b;
                ImageView imageView = bx3Var.r;
                l7 l7Var = bx3Var.e;
                if (!bx3Var.s) {
                    bx3Var.d(false);
                    String obj3 = l7Var.getText().toString();
                    if (TextUtils.isEmpty(obj3)) {
                        str = null;
                    } else {
                        str = obj3;
                    }
                    zec zecVar = bx3Var.x;
                    if (zecVar != null) {
                        zecVar.a(str, -1);
                    }
                    ax3 ax3Var = bx3Var.h;
                    if (ax3Var != null) {
                        ax3Var.L1(null);
                        bx3Var.h.M1(TextUtils.isEmpty(obj3), true);
                    }
                    if (l7Var != null) {
                        l7Var.animate().cancel();
                        ViewPropertyAnimator translationX = l7Var.animate().translationX(0.0f);
                        t43 t43Var = t43.h;
                        translationX.setInterpolator(t43Var).start();
                        if (imageView != null && bx3Var.n != (!TextUtils.isEmpty(l7Var.getText()))) {
                            bx3Var.n = !bx3Var.n;
                            imageView.animate().cancel();
                            if (bx3Var.n) {
                                imageView.setVisibility(0);
                            }
                            ViewPropertyAnimator animate = imageView.animate();
                            float f3 = 0.7f;
                            if (bx3Var.n) {
                                f = 1.0f;
                            } else {
                                f = 0.7f;
                            }
                            ViewPropertyAnimator scaleX = animate.scaleX(f);
                            if (bx3Var.n) {
                                f3 = 1.0f;
                            }
                            ViewPropertyAnimator scaleY = scaleX.scaleY(f3);
                            if (bx3Var.n) {
                                f2 = 1.0f;
                            }
                            ViewPropertyAnimator duration = scaleY.alpha(f2).withEndAction(new uw3(this, (byte) 1)).setInterpolator(t43Var).setDuration(320L);
                            if (bx3Var.n) {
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
                l24 l24Var = (l24) this.b;
                l24Var.g(false);
                j24 j24Var = l24Var.d;
                String obj4 = j24Var.getText().toString();
                l24Var.b(obj4, true);
                k24 k24Var = l24Var.r;
                if (k24Var != null) {
                    k24Var.L1(null);
                    k24Var.M1(TextUtils.isEmpty(obj4), true);
                }
                l24Var.f(!TextUtils.isEmpty(obj4));
                if (j24Var != null) {
                    j24Var.clearAnimation();
                    j24Var.animate().translationX(0.0f).setInterpolator(t43.h).start();
                }
                l24Var.c(false);
                return;
            case 22:
                g44 g44Var = ((h44) this.b).c;
                if (g44Var != null) {
                    String trim = editable.toString().trim();
                    ao0 ao0Var = ((sn0) g44Var).a;
                    ao0Var.q2 = trim;
                    ao0Var.g1(false, false);
                    ao0Var.g1(true, true);
                    return;
                }
                return;
            case 23:
                kg4 kg4Var = ((hg4) this.b).e;
                if (!TextUtils.equals(editable, kg4Var.x)) {
                    kg4Var.n = !TextUtils.isEmpty(editable);
                    kg4Var.x = gm.onlyEmojiSpans(editable);
                    zf4 zf4Var = kg4Var.J;
                    if (zf4Var != null) {
                        zf4Var.e(gm.cloneSpans(kg4Var.x, -1, zf4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    ag4 ag4Var = kg4Var.K;
                    if (ag4Var != null) {
                        ri riVar = ag4Var.r;
                        if (kg4.l0(kg4Var.x)) {
                            if (kg4Var.y) {
                                i4 = 2131750692;
                            } else {
                                i4 = 2131750691;
                            }
                            str2 = sc6.M0(i4, null);
                        } else {
                            str2 = null;
                        }
                        riVar.setText(str2);
                    }
                    if (kg4Var.s && TextUtils.isEmpty(kg4Var.x)) {
                        kg4.b0(kg4Var).setTitle(sc6.M0(2131750685, null));
                    } else {
                        kg4.d0(kg4Var).setTitle(gm.cloneSpans(kg4Var.x, -1, kg4.c0(kg4Var).getTitleFontMetricsInt()));
                    }
                }
                kg4Var.j0(true);
                return;
            case 24:
                or4 or4Var = (or4) this.b;
                if (!or4Var.H.isEmpty() && editable.length() > 0 && or4Var.K >= 0) {
                    or4Var.K = -1;
                    or4Var.f();
                }
                or4Var.b();
                return;
            case 25:
                pd5 pd5Var = (pd5) this.b;
                if (pd5Var.f.r.length() != 0) {
                    nd5 nd5Var = pd5Var.w;
                    boolean z7 = nd5Var.n;
                    if (!z7) {
                        pd5Var.U = true;
                        pd5Var.T = true;
                        if (!z7) {
                            nd5Var.n = true;
                            nd5Var.f();
                        }
                        pd5Var.n.setFastScrollVisible(false);
                        pd5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    pd5Var.w.L(pd5Var.f.r.getText().toString());
                    pd5Var.s.e(true, false);
                    return;
                }
                pd5Var.U = false;
                pd5Var.T = false;
                nd5 nd5Var2 = pd5Var.w;
                if (nd5Var2.n) {
                    nd5Var2.n = false;
                    nd5Var2.f();
                }
                pd5Var.w.L(null);
                pd5Var.n.setFastScrollVisible(true);
                pd5Var.n.setVerticalScrollBarEnabled(false);
                pd5Var.s0(0);
                return;
            case 26:
                xd6 xd6Var = (xd6) this.b;
                if (!xd6Var.c) {
                    xd6Var.E = false;
                    xd6Var.y = editable.toString();
                    xd6Var.X(true);
                    return;
                }
                return;
            case 27:
            case 28:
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
                hk2 hk2Var = (hk2) obj;
                if (charSequence.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                hk2Var.Y1 = z;
                hk2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                hk2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new dz1(hk2Var, (byte) 12));
                boolean z2 = hk2Var.Y1;
                ValueAnimator valueAnimator = hk2Var.b2;
                if (!z2) {
                    b00.o(1.5f, valueAnimator);
                    hk2Var.b2.setDuration(350L);
                } else {
                    valueAnimator.setDuration(220L);
                }
                hk2Var.b2.start();
                hk2Var.m();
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
                ig6 ig6Var = (ig6) obj;
                cg6 cg6Var = ig6Var.T;
                if (ig6Var.S) {
                    ig6Var.removeCallbacks(cg6Var);
                    cg6Var.run();
                    return;
                }
                return;
            case 28:
                ah6 ah6Var = (ah6) obj;
                yg6 yg6Var = ah6Var.y;
                if (ah6Var.x) {
                    ah6Var.removeCallbacks(yg6Var);
                    yg6Var.run();
                    return;
                }
                return;
            default:
                yh6 yh6Var = (yh6) obj;
                lh6 lh6Var = yh6Var.u0;
                if (yh6Var.t0) {
                    yh6Var.removeCallbacks(lh6Var);
                    lh6Var.run();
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
                    xe1Var.a0(xe1Var.r);
                    return;
                }
                return;
            case 6:
                ii1 ii1Var = (ii1) obj;
                ii1Var.c0(ii1Var.y.getText().toString());
                return;
            case 7:
            case 8:
            case 9:
            case 10:
                return;
            case 11:
                ba2 ba2Var = (ba2) obj;
                if (!ba2Var.n0) {
                    String obj2 = ba2Var.b.getText().toString();
                    te1 te1Var2 = ba2Var.P;
                    if (te1Var2 != null) {
                        te1Var2.b(obj2);
                    }
                    ba2Var.a0(obj2);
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
