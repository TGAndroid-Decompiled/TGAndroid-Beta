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
        idb idbVar;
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
                if (!ld1Var.H0 && ld1Var.G0 && (idbVar = ld1Var.E0) != null) {
                    idbVar.c = new SpannableStringBuilder(editable);
                    idb idbVar2 = ld1Var.E0;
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
                    int[] iArr2 = idbVar2.d;
                    if (iArr2 != null && iArr2.length == (size << 2)) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j2 = iArr2[2];
                    } else {
                        j2 = idbVar2.a;
                    }
                    if (iArr2 != null && iArr2.length >= 4) {
                        j3 = iArr2[iArr2.length - 1];
                    } else {
                        j3 = idbVar2.b;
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
                    idbVar2.d = iArr3;
                    ld1Var.E0.e = true;
                    return;
                }
                return;
            case 5:
                xf1 xf1Var = ((rf1) this.b).c;
                if (xf1Var.r.startsWith("@")) {
                    xf1Var.r = xf1Var.r.substring(1);
                }
                if (xf1Var.r.length() > 0) {
                    String str4 = "https://" + ah7.s1(xf1.b0(xf1Var)).P2 + "/" + xf1Var.r;
                    String a0 = qf6.a0("UsernameHelpLink", null, 2131743297, str4);
                    int indexOf = a0.indexOf(str4);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    if (indexOf >= 0) {
                        spannableStringBuilder.setSpan(new r1((byte) 1, str4, xf1Var), indexOf, str4.length() + indexOf, 33);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                return;
            case 7:
                TextUtils.isEmpty(((h32) this.b).P);
                ((h32) this.b).P = editable.toString().trim();
                pl.r(((h32) this.b).m0);
                if (!TextUtils.isEmpty(((h32) this.b).P)) {
                    h32 h32Var = (h32) this.b;
                    String str5 = h32Var.P;
                    if (str5 != null && str5.length() >= 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    h32Var.l0 = z3;
                    h32 h32Var2 = (h32) this.b;
                    if (!TextUtils.equals(h32Var2.k0, h32Var2.P)) {
                        ((h32) this.b).a0.clear();
                        h32 h32Var3 = (h32) this.b;
                        h32Var3.n0 = 0;
                        h32Var3.o0 = false;
                    }
                    pl.f3(((h32) this.b).m0, 1500L);
                }
                pl.r(((h32) this.b).r0);
                if (!TextUtils.isEmpty(((h32) this.b).P)) {
                    h32 h32Var4 = (h32) this.b;
                    String str6 = h32Var4.P;
                    h32Var4.y0 = (str6 == null || str6.length() < 3 || TextUtils.isEmpty(ah7.s1(((h32) this.b).d.N2).n4.R.f)) ? false : false;
                    h32 h32Var5 = (h32) this.b;
                    if (!TextUtils.equals(h32Var5.q0, h32Var5.P)) {
                        ((h32) this.b).b0.clear();
                        ((h32) this.b).s0 = false;
                    }
                    pl.f3(((h32) this.b).r0, 1500L);
                }
                ((h32) this.b).g0();
                return;
            case 8:
                String obj = editable.toString();
                boolean isEmpty = obj.isEmpty();
                k42 k42Var = (k42) this.b;
                if (!isEmpty) {
                    f54 f54Var = k42Var.S;
                    if (f54Var != null) {
                        f54Var.setText(qf6.M0(2131747885, null));
                    }
                } else {
                    sc9 adapter = k42Var.L.getAdapter();
                    k42 k42Var2 = (k42) this.b;
                    if (adapter != k42Var2.Q) {
                        int c0 = k42.c0(k42Var2);
                        ((k42) this.b).S.setText(qf6.M0(2131747941, null));
                        ((k42) this.b).S.c();
                        k42 k42Var3 = (k42) this.b;
                        k42Var3.L.setAdapter(k42Var3.Q);
                        ((k42) this.b).Q.f();
                        if (c0 > 0) {
                            ((k42) this.b).M.g1(0, -c0);
                        }
                    }
                }
                g42 g42Var = ((k42) this.b).R;
                if (g42Var != null) {
                    if (g42Var.f != null) {
                        Utilities.g.a(g42Var.f);
                        g42Var.f = null;
                    }
                    int i13 = g42Var.h + 1;
                    g42Var.h = i13;
                    vq3 vq3Var = Utilities.g;
                    f42 f42Var = new f42(g42Var, obj, i13, (byte) 0);
                    g42Var.f = f42Var;
                    vq3Var.c(f42Var, 300L);
                    return;
                }
                return;
            case 9:
                String obj2 = editable.toString();
                boolean isEmpty2 = obj2.isEmpty();
                u82 u82Var = (u82) this.b;
                su suVar = u82Var.L;
                f54 f54Var2 = u82Var.Q;
                r82 r82Var = u82Var.O;
                if (!isEmpty2) {
                    if (f54Var2 != null) {
                        f54Var2.setText(qf6.M0(2131747885, null));
                    }
                } else if (suVar.getAdapter() != r82Var) {
                    int c02 = u82.c0(u82Var);
                    f54Var2.c();
                    suVar.setAdapter(r82Var);
                    r82Var.f();
                    if (c02 > 0) {
                        u82Var.M.g1(0, -c02);
                    }
                }
                s82 s82Var = u82Var.P;
                if (s82Var != null) {
                    u82 u82Var2 = s82Var.f;
                    su suVar2 = u82Var2.L;
                    ArrayList arrayList3 = s82Var.d;
                    arrayList3.clear();
                    s82Var.e = obj2;
                    String K3 = pl.K3(obj2);
                    if (K3.startsWith("/")) {
                        K3 = K3.substring(1);
                    }
                    ArrayList arrayList4 = l69.f(ygc.t0).b;
                    for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                        k69 k69Var = (k69) arrayList4.get(i14);
                        if (!l69.g(k69Var.b)) {
                            String K32 = pl.K3(k69Var.b);
                            if (K32.startsWith(K3) || K32.contains(" ".concat(K3))) {
                                arrayList3.add(k69Var);
                            }
                        }
                    }
                    sc9 adapter2 = suVar2.getAdapter();
                    s82 s82Var2 = u82Var2.P;
                    if (adapter2 != s82Var2) {
                        suVar2.setAdapter(s82Var2);
                    }
                    s82Var.f();
                    return;
                }
                return;
            case 10:
                va2 va2Var = (va2) this.b;
                va2Var.r.j(5L, va2Var.w.getText().toString(), null, null);
                kc0 kc0Var = va2Var.e;
                if (kc0Var != null) {
                    kc0Var.invalidate();
                    return;
                }
                return;
            case 11:
                ((kb2) this.b).b0();
                return;
            case 12:
                gf2 gf2Var = (gf2) this.b;
                hf2 hf2Var = gf2Var.e;
                if (!gf2Var.d) {
                    hf2Var.T = editable.toString();
                    pd9 L = hf2Var.b.L(hf2Var.v0);
                    if (L != null) {
                        hf2Var.r0(L.a);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ci2 ci2Var = (ci2) this.b;
                ci2Var.y = false;
                wh2 wh2Var = ci2Var.G;
                pl.r(wh2Var);
                if (TextUtils.isEmpty(ci2Var.f.getText())) {
                    ci2Var.E = null;
                    ci2Var.d.b();
                } else {
                    ci2Var.y = true;
                    pl.f3(wh2Var, 800L);
                }
                ci2Var.c.g3.O(true);
                ci2Var.g0();
                return;
            case 14:
                return;
            case 15:
                ((op2) this.b).Z();
                return;
            case 16:
                p03 p03Var = (p03) this.b;
                p03Var.N0();
                p03Var.T1 = editable.toString();
                p03Var.U1.O(true);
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
                aw3 aw3Var = (aw3) this.b;
                if (aw3Var.Y1 != aw3Var.getLineCount()) {
                    if (!aw3Var.Z1 && aw3Var.getMeasuredWidth() > 0) {
                        aw3Var.H(aw3Var.Y1, aw3Var.getLineCount());
                    }
                    aw3Var.Y1 = aw3Var.getLineCount();
                    return;
                }
                return;
            case 19:
                ((af7) this.b).run();
                return;
            case 20:
                wy3 wy3Var = (wy3) this.b;
                ImageView imageView = wy3Var.r;
                l7 l7Var = wy3Var.e;
                if (!wy3Var.s) {
                    wy3Var.d(false);
                    String obj3 = l7Var.getText().toString();
                    if (TextUtils.isEmpty(obj3)) {
                        str = null;
                    } else {
                        str = obj3;
                    }
                    jic jicVar = wy3Var.x;
                    if (jicVar != null) {
                        jicVar.a(str, -1);
                    }
                    vy3 vy3Var = wy3Var.h;
                    if (vy3Var != null) {
                        vy3Var.P1(null);
                        wy3Var.h.Q1(TextUtils.isEmpty(obj3), true);
                    }
                    if (l7Var != null) {
                        l7Var.animate().cancel();
                        ViewPropertyAnimator translationX = l7Var.animate().translationX(0.0f);
                        k63 k63Var = k63.h;
                        translationX.setInterpolator(k63Var).start();
                        if (imageView != null && wy3Var.n != (!TextUtils.isEmpty(l7Var.getText()))) {
                            wy3Var.n = !wy3Var.n;
                            imageView.animate().cancel();
                            if (wy3Var.n) {
                                imageView.setVisibility(0);
                            }
                            ViewPropertyAnimator animate = imageView.animate();
                            float f3 = 0.7f;
                            if (wy3Var.n) {
                                f = 1.0f;
                            } else {
                                f = 0.7f;
                            }
                            ViewPropertyAnimator scaleX = animate.scaleX(f);
                            if (wy3Var.n) {
                                f3 = 1.0f;
                            }
                            ViewPropertyAnimator scaleY = scaleX.scaleY(f3);
                            if (wy3Var.n) {
                                f2 = 1.0f;
                            }
                            ViewPropertyAnimator duration = scaleY.alpha(f2).withEndAction(new yx3(this, (byte) 3)).setInterpolator(k63Var).setDuration(320L);
                            if (wy3Var.n) {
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
                    f44Var.P1(null);
                    f44Var.Q1(TextUtils.isEmpty(obj4), true);
                }
                g44Var.f(!TextUtils.isEmpty(obj4));
                if (e44Var != null) {
                    e44Var.clearAnimation();
                    e44Var.animate().translationX(0.0f).setInterpolator(k63.h).start();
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
                hi4 hi4Var = ((ei4) this.b).e;
                if (!TextUtils.equals(editable, hi4Var.x)) {
                    hi4Var.n = !TextUtils.isEmpty(editable);
                    hi4Var.x = pm.onlyEmojiSpans(editable);
                    vh4 vh4Var = hi4Var.J;
                    if (vh4Var != null) {
                        vh4Var.e(pm.cloneSpans(hi4Var.x, -1, vh4Var.s.getPaint().getFontMetricsInt(), 0.5f), true);
                    }
                    wh4 wh4Var = hi4Var.K;
                    if (wh4Var != null) {
                        aj ajVar = wh4Var.r;
                        if (hi4.n0(hi4Var.x)) {
                            if (hi4Var.y) {
                                i4 = 2131750692;
                            } else {
                                i4 = 2131750691;
                            }
                            str2 = qf6.M0(i4, null);
                        } else {
                            str2 = null;
                        }
                        ajVar.setText(str2);
                    }
                    if (hi4Var.s && TextUtils.isEmpty(hi4Var.x)) {
                        hi4.d0(hi4Var).setTitle(qf6.M0(2131750685, null));
                    } else {
                        hi4.f0(hi4Var).setTitle(pm.cloneSpans(hi4Var.x, -1, hi4.e0(hi4Var).getTitleFontMetricsInt()));
                    }
                }
                hi4Var.l0(true);
                return;
            case 24:
                kt4 kt4Var = (kt4) this.b;
                if (!kt4Var.H.isEmpty() && editable.length() > 0 && kt4Var.K >= 0) {
                    kt4Var.K = -1;
                    kt4Var.f();
                }
                kt4Var.b();
                return;
            case 25:
                ng5 ng5Var = (ng5) this.b;
                if (ng5Var.f.r.length() != 0) {
                    lg5 lg5Var = ng5Var.w;
                    boolean z7 = lg5Var.n;
                    if (!z7) {
                        ng5Var.U = true;
                        ng5Var.T = true;
                        if (!z7) {
                            lg5Var.n = true;
                            lg5Var.f();
                        }
                        ng5Var.n.setFastScrollVisible(false);
                        ng5Var.n.setVerticalScrollBarEnabled(true);
                    }
                    ng5Var.w.L(ng5Var.f.r.getText().toString());
                    ng5Var.s.e(true, false);
                    return;
                }
                ng5Var.U = false;
                ng5Var.T = false;
                lg5 lg5Var2 = ng5Var.w;
                if (lg5Var2.n) {
                    lg5Var2.n = false;
                    lg5Var2.f();
                }
                ng5Var.w.L(null);
                ng5Var.n.setFastScrollVisible(true);
                ng5Var.n.setVerticalScrollBarEnabled(false);
                ng5Var.u0(0);
                return;
            case 26:
                vg6 vg6Var = (vg6) this.b;
                if (!vg6Var.c) {
                    vg6Var.E = false;
                    vg6Var.y = editable.toString();
                    vg6Var.Z(true);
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
                rf1 rf1Var = (rf1) obj;
                xf1 xf1Var = rf1Var.c;
                String str = xf1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                xf1Var.r = charSequence2;
                xf1 xf1Var2 = rf1Var.c;
                tf1 tf1Var = xf1Var2.F;
                if (tf1Var != null && str != null) {
                    tf1Var.b(xf1Var2.r);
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
                pl2 pl2Var = (pl2) obj;
                if (charSequence.length() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                pl2Var.Y1 = z;
                pl2Var.W1 = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                pl2Var.b2 = ofFloat;
                ofFloat.addUpdateListener(new ht1(pl2Var, (byte) 15));
                boolean z2 = pl2Var.Y1;
                ValueAnimator valueAnimator = pl2Var.b2;
                if (!z2) {
                    a10.o(1.5f, valueAnimator);
                    pl2Var.b2.setDuration(350L);
                } else {
                    valueAnimator.setDuration(220L);
                }
                pl2Var.b2.start();
                pl2Var.m();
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
                gj6 gj6Var = (gj6) obj;
                aj6 aj6Var = gj6Var.T;
                if (gj6Var.S) {
                    gj6Var.removeCallbacks(aj6Var);
                    aj6Var.run();
                    return;
                }
                return;
            default:
                yj6 yj6Var = (yj6) obj;
                wj6 wj6Var = yj6Var.y;
                if (yj6Var.x) {
                    yj6Var.removeCallbacks(wj6Var);
                    wj6Var.run();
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
                rf1 rf1Var = (rf1) obj;
                xf1 xf1Var = rf1Var.c;
                String str = xf1Var.r;
                if (charSequence == null) {
                    charSequence2 = "";
                } else {
                    charSequence2 = charSequence.toString();
                }
                xf1Var.r = charSequence2;
                xf1 xf1Var2 = rf1Var.c;
                tf1 tf1Var = xf1Var2.F;
                if (tf1Var != null && str != null) {
                    tf1Var.b(xf1Var2.r);
                }
                if (!xf1Var.n) {
                    xf1Var.c0(xf1Var.r);
                    return;
                }
                return;
            case 6:
                ij1 ij1Var = (ij1) obj;
                ij1Var.e0(ij1Var.y.getText().toString());
                return;
            case 7:
            case 8:
            case 9:
            case 10:
                return;
            case 11:
                kb2 kb2Var = (kb2) obj;
                if (!kb2Var.n0) {
                    String obj2 = kb2Var.b.getText().toString();
                    tf1 tf1Var2 = kb2Var.P;
                    if (tf1Var2 != null) {
                        tf1Var2.b(obj2);
                    }
                    kb2Var.c0(obj2);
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
