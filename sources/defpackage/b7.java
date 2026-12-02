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
        pcb pcbVar;
        Object[] objArr;
        long j2;
        long j3;
        ArrayList arrayList;
        int[] iArr;
        int i;
        int i2;
        boolean z3;
        String str;
        float f;
        String str2;
        int i3;
        long j4 = 0;
        float f2 = 0.0f;
        String str3 = null;
        boolean z4 = false;
        r13 = false;
        boolean z5 = false;
        int i4 = 0;
        z4 = false;
        z4 = false;
        int i5 = 1;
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
                mt0 mt0Var = (mt0) this.b;
                ys0 ys0Var = mt0Var.t0;
                TLRPC.TL_payments_starsRevenueStats h = wt0.g(mt0.e0(mt0Var)).h(mt0Var.b, false);
                if (h == null) {
                    j = 0;
                } else {
                    j = h.status.available_balance.amount;
                }
                if (!TextUtils.isEmpty(editable)) {
                    j4 = Long.parseLong(editable.toString());
                }
                mt0Var.Z = j4;
                if (j4 > j) {
                    mt0Var.Z = j;
                    z = true;
                    mt0Var.X = true;
                    mt0Var.a0.setText(Long.toString(j));
                    jt0 jt0Var = mt0Var.a0;
                    jt0Var.setSelection(jt0Var.getText().length());
                    mt0Var.X = false;
                } else {
                    z = true;
                }
                if (mt0Var.Z == j) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                mt0Var.Y = z2;
                gl.r(ys0Var);
                ys0Var.run();
                if (!mt0Var.X) {
                    mt0Var.Y = false;
                    return;
                }
                return;
            case 3:
                hc1 hc1Var = (hc1) this.b;
                if (hc1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z4 = true;
                }
                hc1Var.F(z4);
                return;
            case 4:
                yc1 yc1Var = (yc1) this.b;
                if (!yc1Var.H0 && yc1Var.G0 && (pcbVar = yc1Var.E0) != null) {
                    pcbVar.c = new SpannableStringBuilder(editable);
                    pcb pcbVar2 = yc1Var.E0;
                    ArrayList arrayList2 = new ArrayList();
                    int i6 = -1;
                    for (int i7 = 0; i7 <= editable.length(); i7++) {
                        if (i7 != editable.length() && !Character.isWhitespace(editable.charAt(i7))) {
                            if (i6 < 0) {
                                i6 = i7;
                            }
                        } else if (i6 >= 0) {
                            arrayList2.add(Integer.valueOf(i6));
                            arrayList2.add(Integer.valueOf(i7));
                            i6 = -1;
                        }
                    }
                    int size = arrayList2.size() / 2;
                    int[] iArr2 = pcbVar2.d;
                    if (iArr2 != null && iArr2.length == (size << 2)) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j2 = iArr2[2];
                    } else {
                        j2 = pcbVar2.a;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j3 = iArr2[iArr2.length - 1];
                    } else {
                        j3 = pcbVar2.b;
                    }
                    long max = Math.max(j2, j3);
                    int[] iArr3 = new int[size << 2];
                    while (i4 < size) {
                        int i8 = i4 << 2;
                        int i9 = i4 << 1;
                        iArr3[i8] = ((Integer) arrayList2.get(i9)).intValue();
                        iArr3[i8 + 1] = ((Integer) arrayList2.get(i9 + i5)).intValue();
                        int i10 = i8 + 2;
                        if (objArr != null) {
                            i = iArr2[i10];
                            arrayList = arrayList2;
                            iArr = iArr2;
                        } else {
                            arrayList = arrayList2;
                            iArr = iArr2;
                            i = (int) ((((max - j2) * i4) / size) + j2);
                        }
                        iArr3[i10] = i;
                        int i11 = i8 + 3;
                        if (objArr != null) {
                            i2 = iArr[i11];
                        } else {
                            i2 = (int) ((((i4 + 1) * (max - j2)) / size) + j2);
                        }
                        iArr3[i11] = i2;
                        i4++;
                        arrayList2 = arrayList;
                        iArr2 = iArr;
                        i5 = 1;
                    }
                    pcbVar2.d = iArr3;
                    yc1Var.E0.e = true;
                    return;
                }
                return;
            case 5:
                jf1 jf1Var = ((df1) this.b).c;
                if (jf1Var.r.startsWith("@")) {
                    jf1Var.r = jf1Var.r.substring(1);
                }
                if (jf1Var.r.length() > 0) {
                    String str4 = "https://" + fg7.s1(jf1.b0(jf1Var)).N2 + "/" + jf1Var.r;
                    String a0 = ue6.a0("UsernameHelpLink", null, 2131743301, str4);
                    int indexOf = a0.indexOf(str4);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1((byte) 1, str4, jf1Var), indexOf, str4.length() + indexOf, 33);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                return;
            case 7:
                TextUtils.isEmpty(((t22) this.b).P);
                ((t22) this.b).P = editable.toString().trim();
                gl.r(((t22) this.b).m0);
                if (!TextUtils.isEmpty(((t22) this.b).P)) {
                    t22 t22Var = (t22) this.b;
                    String str5 = t22Var.P;
                    if (str5 != null && str5.length() >= 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    t22Var.l0 = z3;
                    t22 t22Var2 = (t22) this.b;
                    if (!TextUtils.equals(t22Var2.k0, t22Var2.P)) {
                        ((t22) this.b).a0.clear();
                        t22 t22Var3 = (t22) this.b;
                        t22Var3.n0 = 0;
                        t22Var3.o0 = false;
                    }
                    gl.e3(((t22) this.b).m0, 1500L);
                }
                gl.r(((t22) this.b).r0);
                if (!TextUtils.isEmpty(((t22) this.b).P)) {
                    t22 t22Var4 = (t22) this.b;
                    String str6 = t22Var4.P;
                    t22Var4.y0 = (str6 == null || str6.length() < 3 || TextUtils.isEmpty(fg7.s1(((t22) this.b).d.N2).l4.Q.f)) ? false : false;
                    t22 t22Var5 = (t22) this.b;
                    if (!TextUtils.equals(t22Var5.q0, t22Var5.P)) {
                        ((t22) this.b).b0.clear();
                        ((t22) this.b).s0 = false;
                    }
                    gl.e3(((t22) this.b).r0, 1500L);
                }
                ((t22) this.b).g0();
                return;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                w32 w32Var = (w32) this.b;
                if (!isEmpty) {
                    j44 j44Var = w32Var.S;
                    if (j44Var != null) {
                        j44Var.setText(ue6.M0(2131747885, null));
                    }
                } else {
                    cc9 adapter = w32Var.L.getAdapter();
                    w32 w32Var2 = (w32) this.b;
                    if (adapter != w32Var2.Q) {
                        int c0 = w32.c0(w32Var2);
                        ((w32) this.b).S.setText(ue6.M0(2131747941, null));
                        ((w32) this.b).S.c();
                        w32 w32Var3 = (w32) this.b;
                        w32Var3.L.setAdapter(w32Var3.Q);
                        ((w32) this.b).Q.f();
                        if (c0 > 0) {
                            ((w32) this.b).M.g1(0, -c0);
                        }
                    }
                }
                s32 s32Var = ((w32) this.b).R;
                if (s32Var != null) {
                    if (s32Var.f != null) {
                        Utilities.g.a(s32Var.f);
                        s32Var.f = null;
                    }
                    int i12 = s32Var.h + 1;
                    s32Var.h = i12;
                    zp3 zp3Var = Utilities.g;
                    r32 r32Var = new r32(s32Var, obj, i12, (byte) 0);
                    s32Var.f = r32Var;
                    zp3Var.d(r32Var, 300L);
                    return;
                }
                return;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                g82 g82Var = (g82) this.b;
                eu euVar = g82Var.L;
                j44 j44Var2 = g82Var.Q;
                d82 d82Var = g82Var.O;
                if (!isEmpty2) {
                    if (j44Var2 != null) {
                        j44Var2.setText(ue6.M0(2131747885, null));
                    }
                } else if (euVar.getAdapter() != d82Var) {
                    int c02 = g82.c0(g82Var);
                    j44Var2.c();
                    euVar.setAdapter(d82Var);
                    d82Var.f();
                    if (c02 > 0) {
                        g82Var.M.g1(0, -c02);
                    }
                }
                e82 e82Var = g82Var.P;
                if (e82Var != null) {
                    g82 g82Var2 = e82Var.f;
                    eu euVar2 = g82Var2.L;
                    ArrayList arrayList3 = e82Var.d;
                    arrayList3.clear();
                    e82Var.e = obj2;
                    String J3 = gl.J3(obj2);
                    if (J3.startsWith("/")) {
                        J3 = J3.substring(1);
                    }
                    ArrayList arrayList4 = t59.f(dgc.t0).b;
                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                        s59 s59Var = (s59) arrayList4.get(i13);
                        if (!t59.g(s59Var.b)) {
                            String J32 = gl.J3(s59Var.b);
                            if (J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
                                arrayList3.add(s59Var);
                            }
                        }
                    }
                    cc9 adapter2 = euVar2.getAdapter();
                    e82 e82Var2 = g82Var2.P;
                    if (adapter2 != e82Var2) {
                        euVar2.setAdapter(e82Var2);
                    }
                    e82Var.f();
                    return;
                }
                return;
            case 10:
                ha2 ha2Var = (ha2) this.b;
                ha2Var.r.j(5L, ha2Var.w.getText().toString(), null, null);
                wb0 wb0Var = ha2Var.e;
                if (wb0Var != null) {
                    wb0Var.invalidate();
                    return;
                }
                return;
            case 11:
                ((wa2) this.b).b0();
                return;
            case 12:
                se2 se2Var = (se2) this.b;
                te2 te2Var = se2Var.e;
                if (!se2Var.d) {
                    te2Var.T = editable.toString();
                    zc9 L = te2Var.b.L(te2Var.v0);
                    if (L != null) {
                        te2Var.r0(L.a);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                oh2 oh2Var = (oh2) this.b;
                oh2Var.y = false;
                ih2 ih2Var = oh2Var.G;
                gl.r(ih2Var);
                if (TextUtils.isEmpty(oh2Var.f.getText())) {
                    oh2Var.E = null;
                    oh2Var.d.b();
                } else {
                    oh2Var.y = true;
                    gl.e3(ih2Var, 800L);
                }
                oh2Var.c.g3.O(true);
                oh2Var.g0();
                return;
            case 14:
                return;
            case 15:
                ((ap2) this.b).Z();
                return;
            case 16:
                vz2 vz2Var = (vz2) this.b;
                vz2Var.N0();
                vz2Var.T1 = editable.toString();
                vz2Var.U1.O(true);
                return;
            case 17:
                ho3 ho3Var = (ho3) this.b;
                if (!ho3Var.M) {
                    byte b = ho3Var.r;
                    if (b == 1) {
                        ho3Var.O = ho3Var.N.length();
                        ho3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z5 = true;
                        }
                        ho3Var.P = z5;
                        return;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        ho3Var.o();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 18:
                fv3 fv3Var = (fv3) this.b;
                if (fv3Var.Y1 != fv3Var.getLineCount()) {
                    if (!fv3Var.Z1 && fv3Var.getMeasuredWidth() > 0) {
                        fv3Var.G(fv3Var.Y1, fv3Var.getLineCount());
                    }
                    fv3Var.Y1 = fv3Var.getLineCount();
                    return;
                }
                return;
            case 19:
                ((ge7) this.b).run();
                return;
            case 20:
                by3 by3Var = (by3) this.b;
                ImageView imageView = by3Var.r;
                l7 l7Var = by3Var.e;
                if (!by3Var.s) {
                    by3Var.d(false);
                    String obj3 = l7Var.getText().toString();
                    if (TextUtils.isEmpty(obj3)) {
                        str = null;
                    } else {
                        str = obj3;
                    }
                    ohc ohcVar = by3Var.x;
                    if (ohcVar != null) {
                        ohcVar.a(str, -1);
                    }
                    ay3 ay3Var = by3Var.h;
                    if (ay3Var != null) {
                        ay3Var.O1(null);
                        by3Var.h.P1(TextUtils.isEmpty(obj3), true);
                    }
                    if (l7Var != null) {
                        l7Var.animate().cancel();
                        ViewPropertyAnimator translationX = l7Var.animate().translationX(0.0f);
                        q53 q53Var = q53.h;
                        translationX.setInterpolator(q53Var).start();
                        if (imageView != null && by3Var.n != (!TextUtils.isEmpty(l7Var.getText()))) {
                            by3Var.n = !by3Var.n;
                            imageView.animate().cancel();
                            if (by3Var.n) {
                                imageView.setVisibility(0);
                            }
                            ViewPropertyAnimator animate = imageView.animate();
                            float f3 = 0.7f;
                            if (by3Var.n) {
                                f = 1.0f;
                            } else {
                                f = 0.7f;
                            }
                            ViewPropertyAnimator scaleX = animate.scaleX(f);
                            if (by3Var.n) {
                                f3 = 1.0f;
                            }
                            ViewPropertyAnimator scaleY = scaleX.scaleY(f3);
                            if (by3Var.n) {
                                f2 = 1.0f;
                            }
                            ViewPropertyAnimator duration = scaleY.alpha(f2).withEndAction(new zw3(this, (byte) 4)).setInterpolator(q53Var).setDuration(320L);
                            if (by3Var.n) {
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
                k34 k34Var = (k34) this.b;
                k34Var.g(false);
                i34 i34Var = k34Var.d;
                String obj4 = i34Var.getText().toString();
                k34Var.b(obj4, true);
                j34 j34Var = k34Var.r;
                if (j34Var != null) {
                    j34Var.O1(null);
                    j34Var.P1(TextUtils.isEmpty(obj4), true);
                }
                k34Var.f(!TextUtils.isEmpty(obj4));
                if (i34Var != null) {
                    i34Var.clearAnimation();
                    i34Var.animate().translationX(0.0f).setInterpolator(q53.h).start();
                }
                k34Var.c(false);
                return;
            case 22:
                e54 e54Var = ((f54) this.b).c;
                if (e54Var != null) {
                    String trim = editable.toString().trim();
                    lo0 lo0Var = ((do0) e54Var).a;
                    lo0Var.m2 = trim;
                    lo0Var.a1(false, false);
                    lo0Var.a1(true, true);
                    return;
                }
                return;
            case 23:
                lh4 lh4Var = ((ih4) this.b).e;
                if (!TextUtils.equals(editable, lh4Var.x)) {
                    lh4Var.n = !TextUtils.isEmpty(editable);
                    lh4Var.x = gm.onlyEmojiSpans(editable);
                    zg4 zg4Var = lh4Var.J;
                    if (zg4Var != null) {
                        zg4Var.e(gm.cloneSpans(lh4Var.x, -1, zg4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    ah4 ah4Var = lh4Var.K;
                    if (ah4Var != null) {
                        ri riVar = ah4Var.r;
                        if (lh4.n0(lh4Var.x)) {
                            if (lh4Var.y) {
                                i3 = 2131750692;
                            } else {
                                i3 = 2131750691;
                            }
                            str2 = ue6.M0(i3, null);
                        } else {
                            str2 = null;
                        }
                        riVar.setText(str2);
                    }
                    if (lh4Var.s && TextUtils.isEmpty(lh4Var.x)) {
                        lh4.d0(lh4Var).setTitle(ue6.M0(2131750685, null));
                    } else {
                        lh4.f0(lh4Var).setTitle(gm.cloneSpans(lh4Var.x, -1, lh4.e0(lh4Var).getTitleFontMetricsInt()));
                    }
                }
                lh4Var.l0(true);
                return;
            case 24:
                ps4 ps4Var = (ps4) this.b;
                if (!ps4Var.H.isEmpty() && editable.length() > 0 && ps4Var.K >= 0) {
                    ps4Var.K = -1;
                    ps4Var.f();
                }
                ps4Var.b();
                return;
            case 25:
                rf5 rf5Var = (rf5) this.b;
                if (rf5Var.f.r.length() != 0) {
                    pf5 pf5Var = rf5Var.w;
                    boolean z7 = pf5Var.n;
                    if (!z7) {
                        rf5Var.U = true;
                        rf5Var.T = true;
                        if (!z7) {
                            pf5Var.n = true;
                            pf5Var.f();
                        }
                        rf5Var.n.setFastScrollVisible(false);
                        rf5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    rf5Var.w.L(rf5Var.f.r.getText().toString());
                    rf5Var.s.e(true, false);
                    return;
                }
                rf5Var.U = false;
                rf5Var.T = false;
                pf5 pf5Var2 = rf5Var.w;
                if (pf5Var2.n) {
                    pf5Var2.n = false;
                    pf5Var2.f();
                }
                rf5Var.w.L(null);
                rf5Var.n.setFastScrollVisible(true);
                rf5Var.n.setVerticalScrollBarEnabled(false);
                rf5Var.u0(0);
                return;
            case 26:
                zf6 zf6Var = (zf6) this.b;
                if (!zf6Var.c) {
                    zf6Var.E = false;
                    zf6Var.y = editable.toString();
                    zf6Var.Z(true);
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
                df1 df1Var = (df1) obj;
                jf1 jf1Var = df1Var.c;
                String str = jf1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                jf1Var.r = charSequence2;
                jf1 jf1Var2 = df1Var.c;
                ff1 ff1Var = jf1Var2.F;
                if (ff1Var != null && str != null) {
                    ff1Var.b(jf1Var2.r);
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
                bl2 bl2Var = (bl2) obj;
                if (charSequence.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                bl2Var.Y1 = z;
                bl2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                bl2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new ts1(bl2Var, (byte) 15));
                boolean z2 = bl2Var.Y1;
                ValueAnimator valueAnimator = bl2Var.b2;
                if (!z2) {
                    m00.o(1.5f, valueAnimator);
                    bl2Var.b2.setDuration(350L);
                } else {
                    valueAnimator.setDuration(220L);
                }
                bl2Var.b2.start();
                bl2Var.m();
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
                ki6 ki6Var = (ki6) obj;
                ei6 ei6Var = ki6Var.T;
                if (ki6Var.S) {
                    ki6Var.removeCallbacks(ei6Var);
                    ei6Var.run();
                    return;
                }
                return;
            default:
                cj6 cj6Var = (cj6) obj;
                aj6 aj6Var = cj6Var.y;
                if (cj6Var.x) {
                    cj6Var.removeCallbacks(aj6Var);
                    aj6Var.run();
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
                df1 df1Var = (df1) obj;
                jf1 jf1Var = df1Var.c;
                String str = jf1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                jf1Var.r = charSequence2;
                jf1 jf1Var2 = df1Var.c;
                ff1 ff1Var = jf1Var2.F;
                if (ff1Var != null && str != null) {
                    ff1Var.b(jf1Var2.r);
                }
                if (!jf1Var.n) {
                    jf1Var.c0(jf1Var.r);
                    return;
                }
                return;
            case 6:
                ui1 ui1Var = (ui1) obj;
                ui1Var.e0(ui1Var.y.getText().toString());
                return;
            case 7:
            case 8:
            case 9:
            case 10:
                return;
            case 11:
                wa2 wa2Var = (wa2) obj;
                if (!wa2Var.n0) {
                    String obj2 = wa2Var.b.getText().toString();
                    ff1 ff1Var2 = wa2Var.P;
                    if (ff1Var2 != null) {
                        ff1Var2.b(obj2);
                    }
                    wa2Var.c0(obj2);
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
