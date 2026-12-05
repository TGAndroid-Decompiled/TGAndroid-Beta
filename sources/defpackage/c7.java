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
public final class c7 implements TextWatcher {
    public final byte a;
    public final Object b;

    public c7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        fb fbVar;
        long j;
        boolean z;
        boolean z2;
        xeb xebVar;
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
                zt0 zt0Var = (zt0) this.b;
                lt0 lt0Var = zt0Var.t0;
                TLRPC.TL_payments_starsRevenueStats h = ju0.g(zt0.e0(zt0Var)).h(zt0Var.b, false);
                if (h == null) {
                    j = 0;
                } else {
                    j = h.status.available_balance.amount;
                }
                if (!TextUtils.isEmpty(editable)) {
                    j4 = Long.parseLong(editable.toString());
                }
                zt0Var.Z = j4;
                if (j4 > j) {
                    zt0Var.Z = j;
                    z = true;
                    zt0Var.X = true;
                    zt0Var.a0.setText(Long.toString(j));
                    wt0 wt0Var = zt0Var.a0;
                    wt0Var.setSelection(wt0Var.getText().length());
                    zt0Var.X = false;
                } else {
                    z = true;
                }
                if (zt0Var.Z == j) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                zt0Var.Y = z2;
                pl.r(lt0Var);
                lt0Var.run();
                if (!zt0Var.X) {
                    zt0Var.Y = false;
                    return;
                }
                return;
            case 3:
                uc1 uc1Var = (uc1) this.b;
                if (uc1Var.f.getEditText().getLineCount() > 2 && editable != null && !TextUtils.isEmpty(editable.toString().trim())) {
                    z4 = true;
                }
                uc1Var.F(z4);
                return;
            case 4:
                ld1 ld1Var = (ld1) this.b;
                if (!ld1Var.H0 && ld1Var.G0 && (xebVar = ld1Var.E0) != null) {
                    xebVar.c = new SpannableStringBuilder(editable);
                    xeb xebVar2 = ld1Var.E0;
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
                    int[] iArr2 = xebVar2.d;
                    if (iArr2 != null && iArr2.length == (size << 2)) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j2 = iArr2[2];
                    } else {
                        j2 = xebVar2.a;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j3 = iArr2[iArr2.length - 1];
                    } else {
                        j3 = xebVar2.b;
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
                    xebVar2.d = iArr3;
                    ld1Var.E0.e = true;
                    return;
                }
                return;
            case 5:
                wf1 wf1Var = ((qf1) this.b).c;
                if (wf1Var.r.startsWith("@")) {
                    wf1Var.r = wf1Var.r.substring(1);
                }
                if (wf1Var.r.length() > 0) {
                    String str4 = "https://" + kh7.s1(wf1.b0(wf1Var)).P2 + "/" + wf1Var.r;
                    String a0 = ag6.a0("UsernameHelpLink", null, 2131743255, str4);
                    int indexOf = a0.indexOf(str4);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1((byte) 1, str4, wf1Var), indexOf, str4.length() + indexOf, 33);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                return;
            case 7:
                TextUtils.isEmpty(((g32) this.b).P);
                ((g32) this.b).P = editable.toString().trim();
                pl.r(((g32) this.b).m0);
                if (!TextUtils.isEmpty(((g32) this.b).P)) {
                    g32 g32Var = (g32) this.b;
                    String str5 = g32Var.P;
                    if (str5 != null && str5.length() >= 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    g32Var.l0 = z3;
                    g32 g32Var2 = (g32) this.b;
                    if (!TextUtils.equals(g32Var2.k0, g32Var2.P)) {
                        ((g32) this.b).a0.clear();
                        g32 g32Var3 = (g32) this.b;
                        g32Var3.n0 = 0;
                        g32Var3.o0 = false;
                    }
                    pl.f3(((g32) this.b).m0, 1500L);
                }
                pl.r(((g32) this.b).r0);
                if (!TextUtils.isEmpty(((g32) this.b).P)) {
                    g32 g32Var4 = (g32) this.b;
                    String str6 = g32Var4.P;
                    g32Var4.y0 = (str6 == null || str6.length() < 3 || TextUtils.isEmpty(kh7.s1(((g32) this.b).d.N2).n4.S.f)) ? false : false;
                    g32 g32Var5 = (g32) this.b;
                    if (!TextUtils.equals(g32Var5.q0, g32Var5.P)) {
                        ((g32) this.b).b0.clear();
                        ((g32) this.b).s0 = false;
                    }
                    pl.f3(((g32) this.b).r0, 1500L);
                }
                ((g32) this.b).g0();
                return;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                j42 j42Var = (j42) this.b;
                if (!isEmpty) {
                    f54 f54Var = j42Var.S;
                    if (f54Var != null) {
                        f54Var.setText(ag6.M0(2131747845, null));
                    }
                } else {
                    yd9 adapter = j42Var.L.getAdapter();
                    j42 j42Var2 = (j42) this.b;
                    if (adapter != j42Var2.Q) {
                        int c0 = j42.c0(j42Var2);
                        ((j42) this.b).S.setText(ag6.M0(2131747901, null));
                        ((j42) this.b).S.c();
                        j42 j42Var3 = (j42) this.b;
                        j42Var3.L.setAdapter(j42Var3.Q);
                        ((j42) this.b).Q.f();
                        if (c0 > 0) {
                            ((j42) this.b).M.g1(0, -c0);
                        }
                    }
                }
                f42 f42Var = ((j42) this.b).R;
                if (f42Var != null) {
                    if (f42Var.f != null) {
                        Utilities.g.a(f42Var.f);
                        f42Var.f = null;
                    }
                    int i13 = f42Var.h + 1;
                    f42Var.h = i13;
                    vq3 vq3Var = Utilities.g;
                    e42 e42Var = new e42(f42Var, obj, i13, (byte) 0);
                    f42Var.f = e42Var;
                    vq3Var.c(e42Var, 300L);
                    return;
                }
                return;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                t82 t82Var = (t82) this.b;
                su suVar = t82Var.L;
                f54 f54Var2 = t82Var.Q;
                q82 q82Var = t82Var.O;
                if (!isEmpty2) {
                    if (f54Var2 != null) {
                        f54Var2.setText(ag6.M0(2131747845, null));
                    }
                } else if (suVar.getAdapter() != q82Var) {
                    int c02 = t82.c0(t82Var);
                    f54Var2.c();
                    suVar.setAdapter(q82Var);
                    q82Var.f();
                    if (c02 > 0) {
                        t82Var.M.g1(0, -c02);
                    }
                }
                r82 r82Var = t82Var.P;
                if (r82Var != null) {
                    t82 t82Var2 = r82Var.f;
                    su suVar2 = t82Var2.L;
                    ArrayList arrayList3 = r82Var.d;
                    arrayList3.clear();
                    r82Var.e = obj2;
                    String K3 = pl.K3(obj2);
                    if (K3.startsWith("/")) {
                        K3 = K3.substring(1);
                    }
                    ArrayList arrayList4 = u79.f(nic.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        t79 t79Var = (t79) arrayList4.get(i14);
                        if (!u79.g(t79Var.b)) {
                            String K32 = pl.K3(t79Var.b);
                            if (K32.startsWith(K3) || K32.contains(" ".concat(K3))) {
                                arrayList3.add(t79Var);
                            }
                        }
                    }
                    yd9 adapter2 = suVar2.getAdapter();
                    r82 r82Var2 = t82Var2.P;
                    if (adapter2 != r82Var2) {
                        suVar2.setAdapter(r82Var2);
                    }
                    r82Var.f();
                    return;
                }
                return;
            case 10:
                ua2 ua2Var = (ua2) this.b;
                ua2Var.r.j(5L, ua2Var.w.getText().toString(), null, null);
                kc0 kc0Var = ua2Var.e;
                if (kc0Var != null) {
                    kc0Var.invalidate();
                    return;
                }
                return;
            case 11:
                ((jb2) this.b).b0();
                return;
            case 12:
                ff2 ff2Var = (ff2) this.b;
                gf2 gf2Var = ff2Var.e;
                if (!ff2Var.d) {
                    gf2Var.T = editable.toString();
                    ue9 L = gf2Var.b.L(gf2Var.v0);
                    if (L != null) {
                        gf2Var.r0(L.a);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                bi2 bi2Var = (bi2) this.b;
                bi2Var.y = false;
                vh2 vh2Var = bi2Var.G;
                pl.r(vh2Var);
                if (TextUtils.isEmpty(bi2Var.f.getText())) {
                    bi2Var.E = null;
                    bi2Var.d.b();
                } else {
                    bi2Var.y = true;
                    pl.f3(vh2Var, 800L);
                }
                bi2Var.c.g3.O(true);
                bi2Var.g0();
                return;
            case 14:
                return;
            case 15:
                ((op2) this.b).Z();
                return;
            case 16:
                o03 o03Var = (o03) this.b;
                o03Var.N0();
                o03Var.T1 = editable.toString();
                o03Var.U1.O(true);
                return;
            case 17:
                dp3 dp3Var = (dp3) this.b;
                if (!dp3Var.M) {
                    byte b = dp3Var.r;
                    if (b == 1) {
                        dp3Var.O = dp3Var.N.length();
                        dp3Var.I = editable.length();
                        if (editable.length() > 0 && !Character.isWhitespace(editable.charAt(editable.length() - 1))) {
                            z5 = true;
                        }
                        dp3Var.P = z5;
                        return;
                    } else if (b == 3 && TextUtils.isEmpty(editable)) {
                        dp3Var.o();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 18:
                bw3 bw3Var = (bw3) this.b;
                if (bw3Var.Y1 != bw3Var.getLineCount()) {
                    if (!bw3Var.Z1 && bw3Var.getMeasuredWidth() > 0) {
                        bw3Var.H(bw3Var.Y1, bw3Var.getLineCount());
                    }
                    bw3Var.Y1 = bw3Var.getLineCount();
                    return;
                }
                return;
            case 19:
                ((kf7) this.b).run();
                return;
            case 20:
                xy3 xy3Var = (xy3) this.b;
                ImageView imageView = xy3Var.r;
                m7 m7Var = xy3Var.e;
                if (!xy3Var.s) {
                    xy3Var.d(false);
                    String obj3 = m7Var.getText().toString();
                    if (TextUtils.isEmpty(obj3)) {
                        str = null;
                    } else {
                        str = obj3;
                    }
                    yjc yjcVar = xy3Var.x;
                    if (yjcVar != null) {
                        yjcVar.a(str, -1);
                    }
                    wy3 wy3Var = xy3Var.h;
                    if (wy3Var != null) {
                        wy3Var.O1(null);
                        xy3Var.h.P1(TextUtils.isEmpty(obj3), true);
                    }
                    if (m7Var != null) {
                        m7Var.animate().cancel();
                        ViewPropertyAnimator translationX = m7Var.animate().translationX(0.0f);
                        j63 j63Var = j63.h;
                        translationX.setInterpolator(j63Var).start();
                        if (imageView != null && xy3Var.n != (!TextUtils.isEmpty(m7Var.getText()))) {
                            xy3Var.n = !xy3Var.n;
                            imageView.animate().cancel();
                            if (xy3Var.n) {
                                imageView.setVisibility(0);
                            }
                            ViewPropertyAnimator animate = imageView.animate();
                            float f3 = 0.7f;
                            if (xy3Var.n) {
                                f = 1.0f;
                            } else {
                                f = 0.7f;
                            }
                            ViewPropertyAnimator scaleX = animate.scaleX(f);
                            if (xy3Var.n) {
                                f3 = 1.0f;
                            }
                            ViewPropertyAnimator scaleY = scaleX.scaleY(f3);
                            if (xy3Var.n) {
                                f2 = 1.0f;
                            }
                            ViewPropertyAnimator duration = scaleY.alpha(f2).withEndAction(new zx3(this, (byte) 3)).setInterpolator(j63Var).setDuration(320L);
                            if (xy3Var.n) {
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
                g44 g44Var = (g44) this.b;
                g44Var.g(false);
                e44 e44Var = g44Var.d;
                String obj4 = e44Var.getText().toString();
                g44Var.b(obj4, true);
                f44 f44Var = g44Var.r;
                if (f44Var != null) {
                    f44Var.O1(null);
                    f44Var.P1(TextUtils.isEmpty(obj4), true);
                }
                g44Var.f(!TextUtils.isEmpty(obj4));
                if (e44Var != null) {
                    e44Var.clearAnimation();
                    e44Var.animate().translationX(0.0f).setInterpolator(j63.h).start();
                }
                g44Var.c(false);
                return;
            case 22:
                a64 a64Var = ((b64) this.b).c;
                if (a64Var != null) {
                    String trim = editable.toString().trim();
                    yo0 yo0Var = ((qo0) a64Var).a;
                    yo0Var.m2 = trim;
                    yo0Var.a1(false, false);
                    yo0Var.a1(true, true);
                    return;
                }
                return;
            case 23:
                ri4 ri4Var = ((oi4) this.b).e;
                if (!TextUtils.equals(editable, ri4Var.x)) {
                    ri4Var.n = !TextUtils.isEmpty(editable);
                    ri4Var.x = pm.onlyEmojiSpans(editable);
                    gi4 gi4Var = ri4Var.J;
                    if (gi4Var != null) {
                        gi4Var.e(pm.cloneSpans(ri4Var.x, -1, gi4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    hi4 hi4Var = ri4Var.K;
                    if (hi4Var != null) {
                        aj ajVar = hi4Var.r;
                        if (ri4.n0(ri4Var.x)) {
                            if (ri4Var.y) {
                                i4 = 2131750692;
                            } else {
                                i4 = 2131750691;
                            }
                            str2 = ag6.M0(i4, null);
                        } else {
                            str2 = null;
                        }
                        ajVar.setText(str2);
                    }
                    if (ri4Var.s && TextUtils.isEmpty(ri4Var.x)) {
                        ri4.d0(ri4Var).setTitle(ag6.M0(2131750685, null));
                    } else {
                        ri4.f0(ri4Var).setTitle(pm.cloneSpans(ri4Var.x, -1, ri4.e0(ri4Var).getTitleFontMetricsInt()));
                    }
                }
                ri4Var.l0(true);
                return;
            case 24:
                st4 st4Var = (st4) this.b;
                if (!st4Var.H.isEmpty() && editable.length() > 0 && st4Var.K >= 0) {
                    st4Var.K = -1;
                    st4Var.f();
                }
                st4Var.b();
                return;
            case 25:
                ug5 ug5Var = (ug5) this.b;
                if (ug5Var.f.r.length() != 0) {
                    sg5 sg5Var = ug5Var.w;
                    boolean z7 = sg5Var.n;
                    if (!z7) {
                        ug5Var.U = true;
                        ug5Var.T = true;
                        if (!z7) {
                            sg5Var.n = true;
                            sg5Var.f();
                        }
                        ug5Var.n.setFastScrollVisible(false);
                        ug5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    ug5Var.w.L(ug5Var.f.r.getText().toString());
                    ug5Var.s.e(true, false);
                    return;
                }
                ug5Var.U = false;
                ug5Var.T = false;
                sg5 sg5Var2 = ug5Var.w;
                if (sg5Var2.n) {
                    sg5Var2.n = false;
                    sg5Var2.f();
                }
                ug5Var.w.L(null);
                ug5Var.n.setFastScrollVisible(true);
                ug5Var.n.setVerticalScrollBarEnabled(false);
                ug5Var.u0(0);
                return;
            case 26:
                fh6 fh6Var = (fh6) this.b;
                if (!fh6Var.c) {
                    fh6Var.E = false;
                    fh6Var.y = editable.toString();
                    fh6Var.Z(true);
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
                qf1 qf1Var = (qf1) obj;
                wf1 wf1Var = qf1Var.c;
                String str = wf1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                wf1Var.r = charSequence2;
                wf1 wf1Var2 = qf1Var.c;
                sf1 sf1Var = wf1Var2.F;
                if (sf1Var != null && str != null) {
                    sf1Var.b(wf1Var2.r);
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
                ol2 ol2Var = (ol2) obj;
                if (charSequence.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                ol2Var.Y1 = z;
                ol2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ol2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new gt1(ol2Var, (byte) 15));
                boolean z2 = ol2Var.Y1;
                ValueAnimator valueAnimator = ol2Var.b2;
                if (!z2) {
                    a10.o(1.5f, valueAnimator);
                    ol2Var.b2.setDuration(350L);
                } else {
                    valueAnimator.setDuration(220L);
                }
                ol2Var.b2.start();
                ol2Var.m();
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
                qj6 qj6Var = (qj6) obj;
                kj6 kj6Var = qj6Var.T;
                if (qj6Var.S) {
                    qj6Var.removeCallbacks(kj6Var);
                    kj6Var.run();
                    return;
                }
                return;
            default:
                ik6 ik6Var = (ik6) obj;
                gk6 gk6Var = ik6Var.y;
                if (ik6Var.x) {
                    ik6Var.removeCallbacks(gk6Var);
                    gk6Var.run();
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
                s7 s7Var = (s7) obj;
                o7 o7Var = s7Var.I;
                if (o7Var != null) {
                    o7Var.l(s7Var.e);
                }
                s7Var.k();
                if (!s7Var.h0.isEmpty() && !TextUtils.isEmpty(s7Var.e.getText()) && s7Var.i0 >= 0) {
                    s7Var.i0 = -1;
                    s7Var.E();
                    return;
                }
                return;
            case 1:
            case 2:
            case 3:
            case 4:
                return;
            case 5:
                qf1 qf1Var = (qf1) obj;
                wf1 wf1Var = qf1Var.c;
                String str = wf1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                wf1Var.r = charSequence2;
                wf1 wf1Var2 = qf1Var.c;
                sf1 sf1Var = wf1Var2.F;
                if (sf1Var != null && str != null) {
                    sf1Var.b(wf1Var2.r);
                }
                if (!wf1Var.n) {
                    wf1Var.c0(wf1Var.r);
                    return;
                }
                return;
            case 6:
                hj1 hj1Var = (hj1) obj;
                hj1Var.e0(hj1Var.y.getText().toString());
                return;
            case 7:
            case 8:
            case 9:
            case 10:
                return;
            case 11:
                jb2 jb2Var = (jb2) obj;
                if (!jb2Var.n0) {
                    String obj2 = jb2Var.b.getText().toString();
                    sf1 sf1Var2 = jb2Var.P;
                    if (sf1Var2 != null) {
                        sf1Var2.b(obj2);
                    }
                    jb2Var.c0(obj2);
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
