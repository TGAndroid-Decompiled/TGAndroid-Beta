package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class qq9 extends e implements ax7 {
    public lc9 A0;
    public h16 B0;
    public ml3 C0;
    public sve D0;
    public u54 E0;
    public boolean F0;
    public boolean G0;
    public RectF H;
    public int H0;
    public boolean I;
    public int I0;
    public final int[] J;
    public int J0;
    public int[] K;
    public boolean K0;
    public int[] L;
    public dq9 L0;
    public float M;
    public int M0;
    public yv1 N;
    public boolean N0;
    public Runnable O;
    public int O0;
    public Runnable P;
    public boolean P0;
    public boolean Q;
    public final Runnable Q0;
    public final ArrayList R;
    public eq9 R0;
    public kq9 S;
    public be7 S0;
    public fs9 T;
    public ValueAnimator T0;
    public View U;
    public float U0;
    public View V;
    public wp9 V0;
    public FrameLayout W;
    public int W0;
    public ImageView X;
    public int X0;
    public LinearLayout Y;
    public int Y0;
    public ImageView Z;
    public boolean Z0;
    public final Editable a;
    public ImageView a0;
    public int a1;
    public final qoc b;
    public FrameLayout b0;
    public int b1;
    public int c;
    public FrameLayout c0;
    public int c1;
    public int d;
    public FrameLayout d0;
    public boolean d1;
    public boolean e;
    public LinearLayout e0;
    public final String f;
    public n02 f0;
    public ImageView g0;
    public CharSequence h;
    public pd4 h0;
    public LinearLayout i0;
    public final ArrayList j0;
    public ImageView k0;
    public mme l0;
    public LinearLayout m0;
    public CharSequence n;
    public lq9 n0;
    public int o0;
    public final ArrayList p0;
    public LinearLayout q0;
    public dc7 r;
    public LinearLayout r0;
    public ub2 s;
    public LinearLayout s0;
    public mq9 t0;
    public mq9 u0;
    public mq9 v0;
    public ts1 w;
    public mq9 w0;
    public final Rect x;
    public mq9 x0;
    public in0 y;
    public mq9 y0;
    public FrameLayout z0;

    public qq9(qoc qocVar) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = Integer.MAX_VALUE;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new zp9(this, (byte) 0);
        this.b = qocVar;
    }

    public static String l0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 7) {
                        if (i != 9) {
                            return null;
                        }
                        return fj6.M0(2131754864, null);
                    }
                    return fj6.M0(2131754859, null);
                }
                return fj6.M0(2131754850, null);
            }
            return fj6.M0(2131754855, null);
        }
        return fj6.M0(2131754849, null);
    }

    public static String n0(int i) {
        if (i == 1) {
            return fj6.M0(2131753626, null);
        }
        if (i == 2) {
            return fj6.M0(2131748729, null);
        }
        if (i == 16) {
            return fj6.M0(2131743304, null);
        }
        if (i == 8) {
            return fj6.M0(2131743852, null);
        }
        if (i == 256) {
            return fj6.M0(2131744682, null);
        }
        if (i == 4) {
            return fj6.M0(2131747951, null);
        }
        if (i == 65536) {
            return fj6.M0(2131748945, null);
        }
        if (i == 16384) {
            return fj6.M0(2131743840, null);
        }
        if (i != 32768) {
            return null;
        }
        return fj6.M0(2131743742, null);
    }

    public static void z0(ule uleVar, Context context, Runnable runnable, Runnable runnable2) {
        dz0 h = y69.h(1, uleVar, context, false);
        LinearLayout j = y69.j(context, 1);
        h.Q = j;
        ImageView l = sh4.l(context, 2131231612);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int M = nm.M(80.0f);
        int i = yle.xi;
        ShapeDrawable I = yle.I(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        l.setBackground(I);
        ane.j(l, I, M2, null, uleVar);
        j.addView(l, euh.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131753994, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        int i2 = yle.A6;
        ane.X(textView, i2, uleVar);
        TextView l2 = y69.l(j, textView, euh.t(-1, -2, 49, 25, 16, 25, 0), context);
        l2.setText(nm.X2(fj6.M0(2131753995, null)));
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        ane.X(l2, i2, uleVar);
        j.addView(l2, euh.t(-1, -2, 49, 25, 11, 25, 0));
        w61 h2 = mob.h(24, uleVar, context, true);
        h2.setText(fj6.M0(2131753996, null));
        j.addView(h2, euh.t(-1, 48, 49, 14, 31, 14, 0));
        w61 h3 = mob.h(24, uleVar, context, false);
        h3.setText(fj6.M0(2131753997, null));
        j.addView(h3, euh.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        h2.setOnClickListener(new aq9(h, runnable2, (byte) 0));
        h3.setOnClickListener(new aq9(h, runnable, (byte) 1));
    }

    public final boolean A0() {
        qoc n2;
        Runnable runnable;
        if (this.N == null || this.r != null || !this.T.v2()) {
            return false;
        }
        if (this.Q) {
            n2 = null;
        } else {
            n2 = this.T.n2();
        }
        if (n2 == null && (runnable = this.P) != null) {
            runnable.run();
        }
        ts1 ts1Var = this.N.e0;
        if (n2 != null && !this.Q) {
            fs9 fs9Var = this.T;
            if (fs9Var.p3() && !kt9.d(fs9Var.w3, fs9Var.x3) && ts1Var != null) {
                SpannableStringBuilder g = kt9.g(this.T.w3);
                yv1 yv1Var = ts1Var.H3;
                if (ts1Var.I0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                oz3.m(spannableStringBuilder, ts1Var.I0.getPaint().getFontMetricsInt(), false, null, 0);
                nn[] nnVarArr = (nn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nn.class);
                if (nnVarArr != null) {
                    for (nn nnVar : nnVarArr) {
                        nnVar.applyFontMetrics(ts1Var.I0.getPaint().getFontMetricsInt(), cn.f());
                    }
                }
                yb9.c(spannableStringBuilder);
                if (yv1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    zz6.e0(ts1Var.U).W1(yv1Var.a(), yv1Var.U5(yv1Var.K5), charSequenceArr[0], zz6.e0(ts1Var.U).Z(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ts1Var.setRichDraftPreview(null);
                if (ts1Var.I0.getText() != null) {
                    ts1Var.I0.getText().clear();
                }
                ts1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        zz6 mediaDataController = getMediaDataController();
        long a = this.N.a();
        yv1 yv1Var2 = this.N;
        mediaDataController.W1(a, yv1Var2.U5(yv1Var2.K5), "", null, null, null, null, 0L, false, false, n2);
        qoc qocVar = n2;
        if (ts1Var == null) {
            return true;
        }
        ts1Var.setRichDraftPreview(qocVar);
        return true;
    }

    public final wp9 B0() {
        wp9 focusedEditTextOrNull = this.T.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.V0 = focusedEditTextOrNull;
            this.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        wp9 wp9Var = this.V0;
        if (wp9Var != null) {
            return wp9Var;
        }
        return this.T.U2();
    }

    public final int C0(wp9 wp9Var) {
        if (wp9Var == this.V0 && this.T.getFocusedEditTextOrNull() != wp9Var) {
            return Math.min(this.W0, wp9Var.length());
        }
        return Math.max(0, wp9Var.getSelectionEnd());
    }

    public final void D0() {
        if (r0()) {
            Activity parentActivity = getParentActivity();
            fs9 fs9Var = this.T;
            Objects.requireNonNull(fs9Var);
            z0(getResourceProvider(), parentActivity, new c92(fs9Var, (byte) 0), new zp9(this, (byte) 4));
        } else if (q0()) {
            qk.I(getParentActivity(), this.N.a(), new v87(this, (byte) 18), getResourceProvider());
        } else {
            E0(0, 0, true);
        }
    }

    public final void E0(final int i, final int i2, final boolean z) {
        ts1 ts1Var;
        zz1 zz1Var;
        if (r0()) {
            Activity parentActivity = getParentActivity();
            fs9 fs9Var = this.T;
            Objects.requireNonNull(fs9Var);
            z0(getResourceProvider(), parentActivity, new c92(fs9Var, (byte) 0), new zp9(this, (byte) 4));
        } else if (this.N != null && this.T.p3() && !this.T.r3()) {
            if (!this.T.R3()) {
                O0();
            } else if (!mk7.w1(this.currentAccount).I4()) {
                ts1 ts1Var2 = this.N.e0;
                if (ts1Var2 != null) {
                    this.Q = true;
                    Runnable runnable = this.O;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ts1Var2.J1(kt9.g(this.T.w3), z, i, i2);
                    finishFragment();
                }
            } else {
                this.Q = true;
                final ArrayList e3 = this.T.e3();
                if (e3.isEmpty()) {
                    return;
                }
                final ArrayList G2 = this.T.G2();
                final ArrayList D2 = this.T.D2();
                final ArrayList a = jt9.a(this.currentAccount, e3);
                final long a2 = this.N.a();
                yv1 yv1Var = this.N;
                final dc7 dc7Var = yv1Var.K5;
                final dc7 dc7Var2 = yv1Var.q4;
                final pv1 pv1Var = yv1Var.I5;
                final long t7 = yv1Var.t7();
                final zea h7 = this.N.h7();
                final dc7 dc7Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        qq9.this.u0(dc7Var3, e3, G2, D2, a, a2, dc7Var, dc7Var2, pv1Var, z, i, i2, h7, t7);
                    }
                };
                Runnable runnable2 = this.O;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (dc7Var3 == null && (ts1Var = this.N.e0) != null && (zz1Var = ts1Var.R3) != null) {
                    zz1Var.o(null, z, i, i2, 0L);
                }
                if (i != 0 && dc7Var3 == null) {
                    this.R0 = r0;
                    finishFragment();
                    return;
                }
                r0.run();
                finishFragment();
            }
        }
    }

    public final void F0(boolean z) {
        ArrayList arrayList = this.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mq9 mq9Var = (mq9) obj;
            if (((Integer) mq9Var.getTag()).intValue() == 1) {
                mq9Var.setEnabled(z);
            }
        }
    }

    public final void G0(boolean z, boolean z2) {
        mq9 mq9Var = this.u0;
        if (mq9Var != null) {
            mq9Var.setEnabled(z);
        }
        mq9 mq9Var2 = this.v0;
        if (mq9Var2 != null) {
            mq9Var2.setEnabled(z2);
        }
        mq9 mq9Var3 = this.w0;
        if (mq9Var3 != null) {
            mq9Var3.setEnabled(z);
        }
        mq9 mq9Var4 = this.x0;
        if (mq9Var4 != null) {
            mq9Var4.setEnabled(z);
        }
    }

    public final void H0(boolean z, boolean z2) {
        float f;
        int i;
        if (this.N0 != z || !z2) {
            this.N0 = z;
            if (z) {
                f = 1.15f;
            } else {
                f = 1.0f;
            }
            lc9 lc9Var = this.A0;
            if (z2) {
                lc9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(i63.h).start();
            } else {
                lc9Var.animate().cancel();
                this.A0.setScaleX(f);
                this.A0.setScaleY(f);
            }
            lc9 lc9Var2 = this.A0;
            if (z) {
                i = yle.k7;
            } else {
                i = yle.A6;
            }
            ane.s(lc9Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            ic9 animatedDrawable = this.A0.getAnimatedDrawable();
            if (animatedDrawable != null) {
                if (z) {
                    if (animatedDrawable.e0 > 34) {
                        animatedDrawable.J(0, false, false);
                    }
                    animatedDrawable.L(33);
                } else {
                    animatedDrawable.L(0);
                }
                animatedDrawable.start();
            }
        }
    }

    public final void I0() {
        ub2 ub2Var = this.s;
        int[] iArr = this.J;
        ub2Var.getLocationInWindow(iArr);
        if (this.H == null) {
            this.H = new RectF();
        }
        RectF rectF = new RectF(this.y.getBounds());
        this.H = rectF;
        rectF.offset(iArr[0], iArr[1]);
        int[] iArr2 = this.K;
        if (iArr2 == null) {
            iArr2 = new int[2];
            this.K = iArr2;
        }
        this.w.getLocationInWindow(iArr2);
        int[] iArr3 = this.L;
        if (iArr3 == null) {
            iArr3 = new int[2];
            this.L = iArr3;
        }
        iArr3[0] = this.T.getPaddingLeft();
        this.L[1] = this.T.getPaddingTop();
        int[] iArr4 = this.L;
        iArr4[0] = (int) (iArr4[0] - (this.w.I0.getX() - nm.M(16.0f)));
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq9.J0():void");
    }

    public final void K0(int i, boolean z) {
        int i2;
        float f;
        float f2;
        float f3;
        float M;
        int i3;
        float f4;
        float f5;
        float f6;
        float M2;
        float f7;
        float f8;
        float f9;
        float f10;
        float M3;
        float f11;
        float f12;
        float f13;
        float M4;
        float f14;
        if (this.O0 == i) {
            return;
        }
        this.O0 = i;
        LinearLayout linearLayout = this.e0;
        int i4 = 0;
        float f15 = 0.0f;
        float f16 = 0.8f;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator animate = this.e0.animate();
            if (this.O0 == 0) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f8);
            if (this.O0 == 0) {
                f9 = 1.0f;
            } else {
                f9 = 0.8f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f9);
            if (this.O0 == 0) {
                f10 = 1.0f;
            } else {
                f10 = 0.8f;
            }
            ViewPropertyAnimator scaleY = scaleX.scaleY(f10);
            if (this.O0 == 0) {
                M3 = 0.0f;
            } else {
                M3 = nm.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).withEndAction(new zp9(this, (byte) 1)).start();
            this.l0.setVisibility(0);
            ViewPropertyAnimator animate2 = this.l0.animate();
            if (this.O0 == 1) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f11);
            if (this.O0 == 1) {
                f12 = 1.0f;
            } else {
                f12 = 0.8f;
            }
            ViewPropertyAnimator scaleX2 = alpha2.scaleX(f12);
            if (this.O0 == 1) {
                f13 = 1.0f;
            } else {
                f13 = 0.8f;
            }
            ViewPropertyAnimator scaleY2 = scaleX2.scaleY(f13);
            if (this.O0 == 1) {
                M4 = 0.0f;
            } else {
                M4 = nm.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(i63Var).withEndAction(new zp9(this, (byte) 2)).start();
            this.z0.setVisibility(0);
            ViewPropertyAnimator animate3 = this.z0.animate();
            if (this.O0 == 2) {
                f15 = 1.0f;
            }
            ViewPropertyAnimator alpha3 = animate3.alpha(f15);
            if (this.O0 == 2) {
                f14 = 1.0f;
            } else {
                f14 = 0.8f;
            }
            ViewPropertyAnimator scaleX3 = alpha3.scaleX(f14);
            if (this.O0 == 2) {
                f16 = 1.0f;
            }
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(i63Var).withEndAction(new zp9(this, (byte) 3)).start();
            return;
        }
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        LinearLayout linearLayout2 = this.e0;
        if (i == 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        linearLayout2.setAlpha(f);
        LinearLayout linearLayout3 = this.e0;
        if (i == 0) {
            f2 = 1.0f;
        } else {
            f2 = 0.8f;
        }
        linearLayout3.setScaleX(f2);
        LinearLayout linearLayout4 = this.e0;
        if (i == 0) {
            f3 = 1.0f;
        } else {
            f3 = 0.8f;
        }
        linearLayout4.setScaleY(f3);
        LinearLayout linearLayout5 = this.e0;
        if (i == 0) {
            M = 0.0f;
        } else {
            M = nm.M(30.0f);
        }
        linearLayout5.setTranslationY(M);
        mme mmeVar = this.l0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        mmeVar.setVisibility(i3);
        mme mmeVar2 = this.l0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        mmeVar2.setAlpha(f4);
        mme mmeVar3 = this.l0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        mmeVar3.setScaleX(f5);
        mme mmeVar4 = this.l0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        mmeVar4.setScaleY(f6);
        mme mmeVar5 = this.l0;
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = nm.M(30.0f);
        }
        mmeVar5.setTranslationY(M2);
        FrameLayout frameLayout = this.z0;
        if (i != 2) {
            i4 = 8;
        }
        frameLayout.setVisibility(i4);
        FrameLayout frameLayout2 = this.z0;
        if (i == 2) {
            f15 = 1.0f;
        }
        frameLayout2.setAlpha(f15);
        FrameLayout frameLayout3 = this.z0;
        if (i == 2) {
            f7 = 1.0f;
        } else {
            f7 = 0.8f;
        }
        frameLayout3.setScaleX(f7);
        FrameLayout frameLayout4 = this.z0;
        if (i == 2) {
            f16 = 1.0f;
        }
        frameLayout4.setScaleY(f16);
    }

    public final void L0() {
        boolean z;
        boolean z2;
        boolean g;
        boolean z3;
        boolean h;
        boolean z4;
        int max;
        int max2;
        boolean z5;
        boolean z6;
        boolean z7;
        wp9 wp9Var;
        int max3;
        boolean z8;
        boolean z9;
        yje textSelectionHelper = this.T.getTextSelectionHelper();
        ArrayList arrayList = this.p0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            mq9 mq9Var = this.y0;
            boolean z10 = false;
            if (mq9Var != null) {
                fs9 fs9Var = this.T;
                int[] M4 = fs9Var.M4();
                if (M4 != null && fs9Var.M3(M4[0], M4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                mq9Var.setSelected(z9);
            }
            boolean Q3 = this.T.Q3();
            fs9 fs9Var2 = this.T;
            if (Q3) {
                yje textSelectionHelper2 = fs9Var2.getTextSelectionHelper();
                int i = textSelectionHelper2.p0;
                int i2 = textSelectionHelper2.q0;
                int i3 = textSelectionHelper2.t0;
                int i4 = textSelectionHelper2.r0;
                int i5 = textSelectionHelper2.u0;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    mq9 mq9Var2 = (mq9) obj;
                    mq9Var2.setSelected(this.T.P3(((Integer) mq9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    wp9Var = this.T.Z4(i, i2);
                } else {
                    wp9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (wp9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), wp9Var.length()));
                }
                mq9 mq9Var3 = this.u0;
                if (mq9Var3 != null) {
                    if (wp9Var != null && max4 < max3 && dw9.h(wp9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    mq9Var3.setSelected(z8);
                }
                mq9 mq9Var4 = this.w0;
                if (mq9Var4 != null) {
                    if (wp9Var != null && max4 < max3 && dw9.g(wp9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    mq9Var4.setSelected(z10);
                }
                F0(true);
                G0(z7, this.T.p2());
            } else if (fs9Var2.B3()) {
                yje textSelectionHelper3 = this.T.getTextSelectionHelper();
                wp9 x2 = this.T.x2(textSelectionHelper3.p0);
                int i7 = textSelectionHelper3.r0;
                int i8 = textSelectionHelper3.u0;
                if (x2 == null) {
                    max2 = 0;
                    max = 0;
                } else {
                    max = Math.max(0, Math.min(Math.min(i7, i8), x2.length()));
                    max2 = Math.max(0, Math.min(Math.max(i7, i8), x2.length()));
                }
                int size2 = arrayList.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    mq9 mq9Var5 = (mq9) obj2;
                    int intValue = ((Integer) mq9Var5.getTag()).intValue();
                    if (x2 != null && max < max2 && (x2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    mq9Var5.setSelected(z6);
                }
                mq9 mq9Var6 = this.u0;
                if (mq9Var6 != null) {
                    if (x2 != null && max < max2 && dw9.h(x2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    mq9Var6.setSelected(z5);
                }
                mq9 mq9Var7 = this.w0;
                if (mq9Var7 != null) {
                    if (x2 != null && max < max2 && dw9.g(x2.getText(), max, max2)) {
                        z10 = true;
                    }
                    mq9Var7.setSelected(z10);
                }
                F0(true);
                G0(true, this.T.p2());
            } else {
                int i10 = textSelectionHelper.p0;
                int i11 = textSelectionHelper.s0;
                int i12 = textSelectionHelper.r0;
                int i13 = textSelectionHelper.u0;
                if (i10 >= 0 && i11 >= 0 && i11 >= i10 && i11 < this.T.A4.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int size3 = arrayList.size();
                int i14 = 0;
                while (i14 < size3) {
                    int i15 = i14 + 1;
                    mq9 mq9Var8 = (mq9) arrayList.get(i14);
                    int intValue2 = ((Integer) mq9Var8.getTag()).intValue();
                    if (z && this.T.O3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    mq9Var8.setSelected(z4);
                    i14 = i15;
                }
                F0(!this.T.N3());
                mq9 mq9Var9 = this.u0;
                if (mq9Var9 != null) {
                    if (z) {
                        Editable S4 = this.T.S4(i10, i12, i11, i13);
                        if (S4 == null) {
                            h = false;
                        } else {
                            h = dw9.h(S4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            mq9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    mq9Var9.setSelected(z3);
                }
                mq9 mq9Var10 = this.w0;
                if (mq9Var10 != null) {
                    if (z) {
                        Editable S42 = this.T.S4(i10, i12, i11, i13);
                        if (S42 == null) {
                            g = false;
                        } else {
                            g = dw9.g(S42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            mq9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    mq9Var10.setSelected(z2);
                }
                if (z && i10 == i11) {
                    z10 = true;
                }
                G0(z10, this.T.p2());
            }
        }
    }

    public final void M0() {
        boolean z;
        float f;
        boolean v2 = this.T.v2();
        uq9 uq9Var = this.T.U3;
        if (uq9Var != null && !uq9Var.c.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ImageView imageView = this.Z;
        float f2 = 0.35f;
        if (imageView != null) {
            imageView.setEnabled(v2);
            ImageView imageView2 = this.Z;
            if (v2) {
                f = 1.0f;
            } else {
                f = 0.35f;
            }
            imageView2.setAlpha(f);
        }
        ImageView imageView3 = this.a0;
        if (imageView3 != null) {
            imageView3.setEnabled(z);
            ImageView imageView4 = this.a0;
            if (z) {
                f2 = 1.0f;
            }
            imageView4.setAlpha(f2);
        }
    }

    public final void N0() {
        boolean z;
        int i = 0;
        if (!mk7.w1(this.currentAccount).I4() && !t9f.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mq9) obj).setPremiumLocked(z);
        }
    }

    public final void O0() {
        float f;
        if (this.C0 == null) {
            return;
        }
        boolean R3 = this.T.R3();
        this.C0.setEnabled(R3);
        ViewPropertyAnimator animate = this.C0.animate();
        if (R3) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        nu8.t(animate, f, 150L);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.R;
        arrayList.clear();
        this.S = new kq9(this, context);
        setHasOwnBackground(true);
        this.S.setFocusable(true);
        this.S.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.S.setDefaultFocusHighlightEnabled(false);
        }
        this.I0 = mk7.f1().getInt("kbd_height", nm.M(200.0f));
        this.J0 = mk7.f1().getInt("kbd_height_land3", nm.M(200.0f));
        ?? obj = new Object();
        this.L0 = obj;
        this.S.r.add(obj);
        fs9 fs9Var = new fs9(context, this.currentAccount, getResourceProvider(), new h39(this, (byte) 7));
        this.T = fs9Var;
        fs9Var.setFileRefParentObject(this.r);
        this.S.addView(this.T, euh.e(-1, -1, 119));
        this.S.addView(this.T.getOverlayView(), euh.c(-1.0f, -1));
        qoc qocVar = this.b;
        if (qocVar != null) {
            fs9 fs9Var2 = this.T;
            ArrayList arrayList2 = fs9Var2.w3;
            fs9Var2.v3 = qocVar;
            fs9.b3(arrayList2, qocVar.blocks, fs9Var2.x3);
            fs9Var2.b4();
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                fs9Var2.F4((nm0) arrayList2.get(i4));
            }
            fs9Var2.j3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                fs9 fs9Var3 = this.T;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = fs9Var3.x3;
                ArrayList arrayList3 = fs9Var3.w3;
                if (!TextUtils.isEmpty(charSequence)) {
                    fs9.b3(arrayList3, kt9.b(charSequence), hashMap);
                }
                arrayList3.addAll(fs9Var3.G4(ms9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    fs9.b3(arrayList3, kt9.b(charSequence2), hashMap);
                }
                fs9Var3.b4();
                fs9Var3.j3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.T.setInitialText(editable);
                }
            }
        }
        uq9 uq9Var = this.T.U3;
        if (uq9Var != null) {
            uq9Var.j();
        }
        View view = new View(context);
        this.U = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = yle.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i5), yle.q1(0.0f, getThemedColor(i5))}));
        this.S.addView(this.U, euh.e(-1, 68, 55));
        View view2 = new View(context);
        this.V = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{yle.q1(0.0f, getThemedColor(i5)), getThemedColor(i5)}));
        this.S.addView(this.V, euh.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClipChildren(false);
        this.W.setClipToPadding(false);
        this.S.addView(this.W, euh.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.X = imageView;
        imageView.setImageResource(2131231249);
        ImageView imageView2 = this.X;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.X;
        int themedColor = getThemedColor(i5);
        int themedColor2 = getThemedColor(i5);
        int i6 = yle.c6;
        imageView3.setBackground(new pq9(yle.X(themedColor, yle.s(themedColor2, getThemedColor(i6)), nm.M(22.0f), nm.M(22.0f))));
        ImageView imageView4 = this.X;
        int i7 = yle.A6;
        ule resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView4, i7, resourceProvider, mode);
        u0i.a(this.X);
        this.X.setContentDescription(fj6.M0(2131754874, null));
        this.X.setOnClickListener(new yp9(this, (byte) 2));
        this.W.addView(this.X, euh.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(0);
        this.Y.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i5))));
        this.W.addView(this.Y, euh.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.Z = imageView5;
        imageView5.setImageResource(2131231608);
        this.Z.setScaleType(scaleType);
        ane.R(this.Z, yle.d0(getThemedColor(i6), 1, -1), null, ane.M(i6), getResourceProvider());
        ane.s(this.Z, i7, getResourceProvider(), mode);
        u0i.a(this.Z);
        this.Z.setContentDescription(fj6.M0(2131743302, null));
        this.Z.setOnClickListener(new yp9(this, (byte) 3));
        this.Y.addView(this.Z, euh.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setImageResource(2131231591);
        this.a0.setScaleType(scaleType);
        ane.R(this.a0, yle.d0(getThemedColor(i6), 1, -1), null, ane.M(i6), getResourceProvider());
        ane.s(this.a0, i7, getResourceProvider(), mode);
        u0i.a(this.a0);
        this.a0.setContentDescription(fj6.M0(2131745873, null));
        this.a0.setOnClickListener(new yp9(this, (byte) 4));
        this.Y.addView(this.a0, euh.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.c0 = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.c0.setClipToPadding(false);
        this.S.addView(this.c0, euh.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.d0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.c0.addView(this.d0, euh.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.e0.setClipChildren(false);
        this.e0.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.d0.addView(this.e0, euh.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.b0 = frameLayout4;
        this.d0.addView(frameLayout4, euh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.g0 = imageView7;
        imageView7.setImageDrawable(new qd(context));
        this.g0.setScaleType(scaleType);
        ane.s(this.g0, i7, getResourceProvider(), mode);
        this.g0.setBackground(new pq9(yle.X(getThemedColor(i5), yle.s(getThemedColor(i5), getThemedColor(i6)), nm.M(22.0f), nm.M(22.0f))));
        this.e0.addView(this.g0, euh.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        u0i.a(this.g0);
        this.g0.setContentDescription(fj6.M0(2131755003, null));
        this.g0.setOnClickListener(new yp9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i5))));
        frameLayout5.addView(frameLayout6, euh.e(-2, 44, 81));
        pd4 pd4Var = new pd4(context, (byte) 1);
        this.h0 = pd4Var;
        pd4Var.setClipToOutline(true);
        this.h0.setOutlineProvider(new hk((byte) 12));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.i0 = linearLayout3;
        linearLayout3.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.i0.setOrientation(0);
        this.h0.addView(this.i0);
        frameLayout6.addView(this.h0, euh.c(-1.0f, -1));
        n02 n02Var = new n02(context, 24);
        this.f0 = n02Var;
        n02Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
        ane.s(this.f0, i7, getResourceProvider(), mode);
        ane.R(this.f0, yle.X(getThemedColor(i5), getThemedColor(i6), nm.M(20.0f), nm.M(20.0f)), ane.M(i5), ane.M(i6), getResourceProvider());
        this.f0.j(l02.e, false);
        this.i0.addView(this.f0, euh.r(38, 38, 16));
        u0i.a(this.f0);
        this.f0.setContentDescription(fj6.M0(2131754880, null));
        this.f0.setOnClickListener(new yp9(this, (byte) 6));
        h0(2131231605, 1, false).setOnClickListener(new rz8(this, context, (byte) 8));
        h0(2131231577, 2, true).setOnClickListener(new yp9(this, (byte) 7));
        h0(2131231594, 4, true).setOnClickListener(new yp9(this, (byte) 8));
        h0(2131231579, 7, true).setOnClickListener(new yp9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.k0 = imageView8;
        imageView8.setImageResource(2131232520);
        this.k0.setScaleType(scaleType);
        ane.s(this.k0, i7, getResourceProvider(), mode);
        ane.R(this.k0, yle.X(getThemedColor(i5), getThemedColor(i6), nm.M(20.0f), nm.M(20.0f)), ane.M(i5), ane.M(i6), getResourceProvider());
        this.i0.addView(this.k0, euh.t(38, 38, 16, 2, 0, 0, 0));
        u0i.a(this.k0);
        this.k0.setContentDescription(fj6.M0(2131754917, null));
        this.k0.setOnClickListener(new yp9(this, (byte) 11));
        this.e0.addView(frameLayout5, euh.l(1.0f, 0, 44));
        mme mmeVar = new mme((byte) 14, context, this);
        this.l0 = mmeVar;
        mmeVar.setOrientation(0);
        this.l0.setClipToPadding(false);
        this.l0.setClipChildren(false);
        this.l0.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.c0.addView(this.l0, euh.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.z0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.z0.setClipToPadding(false);
        this.z0.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        this.c0.addView(this.z0, euh.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.A0 = imageView9;
        imageView9.f(2131624059, nm.M(16.0f), nm.M(16.0f), null);
        ic9 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.A0.setScaleType(scaleType);
        ane.s(this.A0, i7, getResourceProvider(), mode);
        this.A0.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i5))));
        this.z0.addView(this.A0, euh.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i5))));
        this.l0.addView(frameLayout8, euh.c(44.0f, -2));
        lq9 lq9Var = new lq9(this, context);
        this.n0 = lq9Var;
        lq9Var.setHorizontalScrollBarEnabled(false);
        this.n0.setClipToOutline(true);
        this.n0.setOutlineProvider(new hk((byte) 13));
        frameLayout8.addView(this.n0, euh.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.m0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.m0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.n0.addView(this.m0, new FrameLayout.LayoutParams(-2, -1));
        i0(context, 2131231208, 1, false);
        i0(context, 2131231210, 2, false);
        i0(context, 2131231216, 16, false);
        i0(context, 2131231215, 8, false);
        i0(context, 2131231214, 256, false);
        i0(context, 2131231561, 4, false);
        i0(context, 2131231211, 65536, true);
        i0(context, 2131231592, 16384, true);
        i0(context, 2131231593, 32768, true);
        mq9 mq9Var = new mq9(2131231590, getResourceProvider(), context);
        this.y0 = mq9Var;
        mq9Var.setContentDescription(fj6.M0(2131745971, null));
        this.y0.setOnClickListener(new yp9(this, (byte) 12));
        LinearLayout linearLayout5 = this.m0;
        mq9 mq9Var2 = this.y0;
        if (linearLayout5.getChildCount() > 0) {
            i = 2;
        } else {
            i = 0;
        }
        linearLayout5.addView(mq9Var2, euh.t(38, 38, 16, i, 0, 0, 0));
        mq9 mq9Var3 = new mq9(2131231558, getResourceProvider(), context);
        this.v0 = mq9Var3;
        mq9Var3.setContentDescription(fj6.M0(2131745539, null));
        this.v0.setOnClickListener(new yp9(this, (byte) 13));
        LinearLayout linearLayout6 = this.m0;
        mq9 mq9Var4 = this.v0;
        if (linearLayout6.getChildCount() > 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        linearLayout6.addView(mq9Var4, euh.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.r0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.r0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.r0.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i5))));
        this.l0.addView(this.r0, euh.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mq9 mq9Var5 = new mq9(2131231758, getResourceProvider(), context);
        this.u0 = mq9Var5;
        mq9Var5.setContentDescription(fj6.M0(2131751667, null));
        this.u0.setOnClickListener(new yp9(this, (byte) 14));
        this.r0.addView(this.u0, euh.r(38, 38, 16));
        mq9 mq9Var6 = new mq9(2131232092, getResourceProvider(), context);
        this.w0 = mq9Var6;
        mq9Var6.setContentDescription(fj6.M0(2131754857, null));
        this.w0.setOnClickListener(new yp9(this, (byte) 15));
        this.r0.addView(this.w0, euh.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.s0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.s0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.s0.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i5))));
        this.l0.addView(this.s0, euh.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mq9 mq9Var7 = new mq9(2131231579, getResourceProvider(), context);
        this.x0 = mq9Var7;
        mq9Var7.d();
        arrayList.add(this.x0);
        this.x0.setContentDescription(fj6.M0(2131754859, null));
        this.x0.setOnClickListener(new yp9(this, (byte) 16));
        this.s0.addView(this.x0, euh.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.q0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.q0.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        this.q0.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i5))));
        this.l0.addView(this.q0, 0, euh.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        mq9 mq9Var8 = new mq9(0, getResourceProvider(), context);
        this.t0 = mq9Var8;
        mq9Var8.setImageDrawable(new qd(context));
        this.t0.setContentDescription(fj6.M0(2131755003, null));
        this.t0.setOnClickListener(new yp9(this, (byte) 0));
        this.q0.addView(this.t0, euh.r(38, 38, 16));
        if (this.r != null) {
            i3 = 2131231511;
        } else if (q0()) {
            i3 = 2131231521;
        } else {
            i3 = 2131232725;
        }
        ml3 ml3Var = new ml3(this, context, i3, getResourceProvider());
        this.C0 = ml3Var;
        ml3Var.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(yle.Je))));
        u0i.a(this.C0);
        this.e0.addView(this.C0, euh.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.C0.setContentDescription(fj6.M0(2131745163, null));
        this.C0.setOnClickListener(new yp9(this, (byte) 1));
        this.C0.setOnLongClickListener(new ku(this, (byte) 14));
        ml3 ml3Var2 = this.C0;
        if (ml3Var2 != null) {
            ml3Var2.setLocked(r0());
        }
        this.S.setPadding(0, nm.m, 0, 0);
        m0();
        K0(0, false);
        M0();
        this.S.getViewTreeObserver().addOnGlobalFocusChangeListener(new e92(this, (byte) 2));
        N0();
        if (this.e) {
            this.T.H2();
            this.e = false;
        }
        kq9 kq9Var = this.S;
        this.fragmentView = kq9Var;
        return kq9Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.o5) {
            ml3 ml3Var = this.C0;
            if (ml3Var != null) {
                ml3Var.setLocked(r0());
            }
            N0();
        }
    }

    public final mq9 h0(int i, int i2, boolean z) {
        int i3;
        mq9 mq9Var = new mq9(i, getResourceProvider(), this.i0.getContext());
        if (z) {
            mq9Var.d();
            this.R.add(mq9Var);
        }
        mq9Var.setTag(Integer.valueOf(i2));
        mq9Var.setContentDescription(l0(i2));
        this.j0.add(mq9Var);
        LinearLayout linearLayout = this.i0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(mq9Var, euh.t(38, 38, 16, i3, 0, 0, 0));
        return mq9Var;
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(Context context, int i, int i2, boolean z) {
        int i3;
        mq9 mq9Var = new mq9(i, getResourceProvider(), context);
        if (z) {
            mq9Var.d();
            this.R.add(mq9Var);
        }
        mq9Var.setTag(Integer.valueOf(i2));
        mq9Var.setContentDescription(n0(i2));
        mq9Var.setOnClickListener(new v0(this, i2, (byte) 24));
        this.p0.add(mq9Var);
        LinearLayout linearLayout = this.m0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(mq9Var, euh.t(38, 38, 16, i3, 0, 0, 0));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        fs9 fs9Var = this.T;
        if (fs9Var != null && fs9Var.y3.w()) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.U0, f);
        this.T0 = ofFloat;
        ofFloat.addUpdateListener(new bq9(this, (byte) 1));
        this.T0.setInterpolator(i63.h);
        this.T0.setDuration(250L);
        this.T0.start();
    }

    public final void k0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        u54 u54Var = this.E0;
        if (u54Var != null && (layoutParams = (FrameLayout.LayoutParams) u54Var.getLayoutParams()) != null) {
            int o0 = o0();
            kq9 kq9Var = this.S;
            if (kq9Var == null) {
                max = o0();
            } else {
                max = Math.max(o0(), ((kq9Var.getMeasuredHeight() - this.S.getPaddingTop()) - nm.M(240.0f)) - this.X0);
            }
            int round = Math.round(((max - o0) * this.U0) + o0);
            if (layoutParams.height != round) {
                layoutParams.height = round;
                this.E0.setLayoutParams(layoutParams);
            }
        }
    }

    public final void m0() {
        FrameLayout.LayoutParams layoutParams;
        u54 u54Var = this.E0;
        if (u54Var != null && (layoutParams = (FrameLayout.LayoutParams) u54Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.X0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.E0.setLayoutParams(layoutParams);
            }
        }
        k0();
        int max = Math.max(Math.max(this.H0, this.X0), this.Y0);
        this.T.setPadding(0, nm.M(60.0f), 0, nm.M(110.0f) + max);
        fs9 fs9Var = this.T;
        int i3 = this.X0;
        int i4 = this.Y0;
        int i5 = this.H0;
        fs9Var.Z3 = i3;
        fs9Var.a4 = i4;
        fs9Var.b4 = i5;
        int i6 = -max;
        this.c0.setTranslationY(i6);
        this.V.setTranslationY(i6 + this.X0);
    }

    public final int o0() {
        int i;
        Point point = nm.q;
        if (point.x > point.y) {
            i = this.J0;
        } else {
            i = this.I0;
        }
        if (i <= 0) {
            return nm.M(200.0f);
        }
        return i;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    fs9 fs9Var = this.T;
                    Uri data = intent.getData();
                    if (data == null) {
                        fs9Var.getClass();
                        return;
                    } else if (fs9Var.getContext() != null) {
                        Utilities.e.b(new po9(fs9Var, data, (byte) 1));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            } else if (i == 1 || i == 14) {
                if (intent != null && intent.getData() != null) {
                    this.T.i2(intent.getData());
                    return;
                }
                return;
            }
        }
        super.onActivityResultFragment(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        boolean z2 = this.G0;
        if (z2) {
            if (z2) {
                this.G0 = false;
                u54 u54Var = this.E0;
                if (u54Var != null) {
                    u54Var.r(false);
                    this.E0.y();
                }
                j0(false);
                return false;
            }
        } else if (this.F0) {
            p0(true);
            return false;
        } else if (!this.T.K2()) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        float f;
        if (!z && !this.Z0) {
            A0();
            this.Z0 = true;
        }
        if (!nm.S1() && this.s != null && this.w != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            ub2 ub2Var = this.s;
            this.y = ub2Var.r;
            ub2Var.e = false;
            ub2Var.invalidate();
            this.w.setAlpha(0.0f);
            this.w.s2.setVisibility(4);
            I0();
            float f2 = 1.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            this.M = f;
            if (!z) {
                f2 = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
            this.I = true;
            this.S.invalidate();
            ofFloat.addUpdateListener(new bq9(this, (byte) 0));
            ofFloat.addListener(new wa8(this, runnable, (byte) 12));
            FrameLayout frameLayout = this.W;
            if (!z) {
                Property property = View.ALPHA;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, property, 0.0f);
                FrameLayout frameLayout2 = this.W;
                Property property2 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, property2, -nm.M(16.0f)), ObjectAnimator.ofFloat(this.d0, property, 0.0f), ObjectAnimator.ofFloat(this.d0, property2, nm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.U, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.V, property, 1.0f, 0.0f));
            } else {
                Property property3 = View.ALPHA;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, property3, 0.0f, 1.0f);
                FrameLayout frameLayout3 = this.W;
                Property property4 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, property4, -nm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.d0, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.d0, property4, nm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.U, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.V, property3, 0.0f, 1.0f));
            }
            animatorSet.setDuration(420L);
            animatorSet.setInterpolator(i63.h);
            this.S.post(new lu(animatorSet, (byte) 1));
            return animatorSet;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.o5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        dq9 dq9Var;
        ex7.f(this.currentAccount).n(this, ex7.o5);
        if (!this.Z0) {
            A0();
            this.Z0 = true;
        }
        eq9 eq9Var = this.R0;
        if (eq9Var != null) {
            this.R0 = null;
            nm.h3(eq9Var);
        }
        be7 be7Var = this.S0;
        if (be7Var != null) {
            be7Var.g();
            this.S0 = null;
        }
        fs9 fs9Var = this.T;
        if (fs9Var != null) {
            fs9Var.L2();
        }
        sve sveVar = this.D0;
        if (sveVar != null) {
            sveVar.b();
        }
        super.onFragmentDestroy();
        u54 u54Var = this.E0;
        if (u54Var != null) {
            u54Var.z();
        }
        kq9 kq9Var = this.S;
        if (kq9Var != null && (dq9Var = this.L0) != null) {
            kq9Var.r.remove(dq9Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.X0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
        layoutParams.height = nm.M(68.0f) + this.X0;
        this.V.setLayoutParams(layoutParams);
        m0();
    }

    @Override
    public final b4g onInsetsInternal(View view, b4g b4gVar) {
        boolean z;
        h16 h16Var;
        ex5 f = b4gVar.a.f(3);
        int i = b4gVar.a.f(8).d;
        this.Y0 = i;
        int i2 = i - f.d;
        boolean z2 = this.K0;
        if (i2 > nm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (z && i2 > nm.M(50.0f) && !nm.E && !nm.S1()) {
            Point point = nm.q;
            if (point.x > point.y) {
                this.J0 = i2;
                mk7.f1().edit().putInt("kbd_height_land3", this.J0).commit();
            } else {
                this.I0 = i2;
                mk7.f1().edit().putInt("kbd_height", this.I0).commit();
            }
        }
        if (this.K0 && !z2 && this.F0 && !this.G0) {
            p0(false);
        }
        if (!this.K0 && z2 && (h16Var = this.B0) != null) {
            h16Var.v();
            this.B0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return b4g.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = yle.X5;
            int themedColor = getThemedColor(i);
            int i2 = yle.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = yle.Je;
            int themedColor3 = getThemedColor(i3);
            if (!this.d1 || themedColor != this.a1 || themedColor2 != this.b1 || themedColor3 != this.c1) {
                this.d1 = true;
                this.a1 = themedColor;
                this.b1 = themedColor2;
                this.c1 = themedColor3;
                View view = this.U;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), yle.q1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.V;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.setBackground(new pq9(yle.X(getThemedColor(i), yle.s(getThemedColor(i), getThemedColor(i2)), nm.M(22.0f), nm.M(22.0f))));
                }
                LinearLayout linearLayout = this.Y;
                if (linearLayout != null) {
                    linearLayout.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.g0;
                if (imageView2 != null) {
                    imageView2.setBackground(new pq9(yle.X(getThemedColor(i), yle.s(getThemedColor(i), getThemedColor(i2)), nm.M(22.0f), nm.M(22.0f))));
                }
                lc9 lc9Var = this.A0;
                if (lc9Var != null) {
                    lc9Var.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.r0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.s0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.q0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i))));
                }
                ml3 ml3Var = this.C0;
                if (ml3Var != null) {
                    ml3Var.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        fs9 fs9Var;
        int i;
        fs9 fs9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (fs9Var2 = this.T) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!fs9Var2.d2(i, i2)) {
                fs9Var2.post(new er9(fs9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (fs9Var = this.T) != null && !fs9Var.f3()) {
                fs9Var.post(new c92(fs9Var, (byte) 5));
            }
        }
    }

    public final void p0(boolean z) {
        if (this.G0) {
            this.G0 = false;
            u54 u54Var = this.E0;
            if (u54Var != null) {
                u54Var.r(false);
                this.E0.y();
            }
        }
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.T0 = null;
        }
        this.U0 = 0.0f;
        this.V0 = null;
        u54 u54Var2 = this.E0;
        if (u54Var2 != null) {
            u54Var2.setTranslationY(0.0f);
            this.E0.setVisibility(8);
        }
        if (this.F0 || this.H0 != 0) {
            this.F0 = false;
            this.H0 = 0;
            m0();
        }
        n02 n02Var = this.f0;
        if (n02Var != null) {
            n02Var.j(l02.e, z);
        }
    }

    public final boolean q0() {
        yv1 yv1Var;
        if (this.r == null && (yv1Var = this.N) != null && yv1Var.f8()) {
            return true;
        }
        return false;
    }

    public final boolean r0() {
        if (!mk7.w1(this.currentAccount).I4() && !t9f.h(this.currentAccount).p()) {
            fs9 fs9Var = this.T;
            if (kt9.d(fs9Var.w3, fs9Var.x3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void s0(Context context, View view) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        float f;
        float f2;
        boolean z9;
        boolean z10;
        boolean z11;
        float f3;
        float f4;
        boolean z12;
        boolean z13;
        float f5;
        h16 h16Var = this.B0;
        if (h16Var != null) {
            h16Var.v();
            this.B0 = null;
        }
        if (!mk7.w1(this.currentAccount).I4() && !t9f.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final nm0 V2 = this.T.V2();
        final h16 L = h16.L(this, view);
        L.h0 = true;
        h16 M = L.M();
        M.b(2131231249, fj6.M0(2131753710, null), new hp1(L, (byte) 7), false);
        M.k();
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockHeading1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        M.i(z2, 2131231568, null, fj6.M0(2131753983, null), new Runnable(this) {
            public final qq9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                h16 h16Var2 = L;
                nm0 nm0Var = V2;
                qq9 qq9Var = this.b;
                switch (b) {
                    case 0:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        h16Var2.v();
                        return;
                    case 1:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        h16Var2.v();
                        return;
                    case 2:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        h16Var2.v();
                        return;
                    case 3:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        h16Var2.v();
                        return;
                    case 4:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        h16Var2.v();
                        return;
                    default:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        h16Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, apa.S0 + 2);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockHeading2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        M.i(z3, 2131231569, null, fj6.M0(2131753982, null), new Runnable(this) {
            public final qq9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                h16 h16Var2 = L;
                nm0 nm0Var = V2;
                qq9 qq9Var = this.b;
                switch (b) {
                    case 0:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        h16Var2.v();
                        return;
                    case 1:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        h16Var2.v();
                        return;
                    case 2:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        h16Var2.v();
                        return;
                    case 3:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        h16Var2.v();
                        return;
                    case 4:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        h16Var2.v();
                        return;
                    default:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        h16Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, apa.S0 + 1);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockHeading3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        M.i(z4, 2131231570, null, fj6.M0(2131753981, null), new Runnable(this) {
            public final qq9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                h16 h16Var2 = L;
                nm0 nm0Var = V2;
                qq9 qq9Var = this.b;
                switch (b) {
                    case 0:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        h16Var2.v();
                        return;
                    case 1:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        h16Var2.v();
                        return;
                    case 2:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        h16Var2.v();
                        return;
                    case 3:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        h16Var2.v();
                        return;
                    case 4:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        h16Var2.v();
                        return;
                    default:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        h16Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, apa.S0);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockHeading4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        M.i(z5, 2131231571, null, fj6.M0(2131753980, null), new Runnable(this) {
            public final qq9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                h16 h16Var2 = L;
                nm0 nm0Var = V2;
                qq9 qq9Var = this.b;
                switch (b) {
                    case 0:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        h16Var2.v();
                        return;
                    case 1:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        h16Var2.v();
                        return;
                    case 2:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        h16Var2.v();
                        return;
                    case 3:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        h16Var2.v();
                        return;
                    case 4:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        h16Var2.v();
                        return;
                    default:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        h16Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, apa.S0 - 1);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockHeading5)) {
            z6 = true;
        } else {
            z6 = false;
        }
        M.i(z6, 2131231572, null, fj6.M0(2131753979, null), new Runnable(this) {
            public final qq9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                h16 h16Var2 = L;
                nm0 nm0Var = V2;
                qq9 qq9Var = this.b;
                switch (b) {
                    case 0:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        h16Var2.v();
                        return;
                    case 1:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        h16Var2.v();
                        return;
                    case 2:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        h16Var2.v();
                        return;
                    case 3:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        h16Var2.v();
                        return;
                    case 4:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        h16Var2.v();
                        return;
                    default:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        h16Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, apa.S0 - 2);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockHeading6)) {
            z7 = true;
        } else {
            z7 = false;
        }
        M.i(z7, 2131231573, null, fj6.M0(2131753978, null), new Runnable(this) {
            public final qq9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                h16 h16Var2 = L;
                nm0 nm0Var = V2;
                qq9 qq9Var = this.b;
                switch (b) {
                    case 0:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading1());
                        h16Var2.v();
                        return;
                    case 1:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading2());
                        h16Var2.v();
                        return;
                    case 2:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading3());
                        h16Var2.v();
                        return;
                    case 3:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading4());
                        h16Var2.v();
                        return;
                    case 4:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading5());
                        h16Var2.v();
                        return;
                    default:
                        qq9Var.T.h5(nm0Var, new TL_iv.pageBlockHeading6());
                        h16Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(nm.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, apa.S0 - 3);
        if (V2 != null && fs9.H3(V2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        oq9 oq9Var = new oq9(context, 2131231567);
        oq9Var.a(z);
        int i = yle.A8;
        oq9Var.d = i;
        L.i(z8, 0, oq9Var, fj6.M0(2131753984, null), new d30(L, M, (byte) 10));
        L.B().a.setTypeface(nm.o());
        a8 B = L.B();
        float f6 = 9.0f;
        if (fj6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int M2 = nm.M(f);
        if (fj6.a0) {
            f2 = 9.0f;
        } else {
            f2 = 18.0f;
        }
        B.setPadding(M2, 0, nm.M(f2), 0);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph)) {
            z9 = true;
        } else {
            z9 = false;
        }
        L.i(z9, 2131231606, null, fj6.M0(2131753941, null), new xp9(this, V2, (byte) 4));
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote)) {
            z10 = true;
        } else {
            z10 = false;
        }
        L.i(z10, 2131231590, null, fj6.M0(2131753949, null), new xp9(this, V2, (byte) 5));
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote)) {
            z11 = true;
        } else {
            z11 = false;
        }
        oq9 oq9Var2 = new oq9(context, 2131231589);
        oq9Var2.a(z);
        oq9Var2.d = i;
        L.i(z11, 0, oq9Var2, fj6.M0(2131753950, null), new xp9(this, V2, (byte) 1));
        a8 B2 = L.B();
        if (fj6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int M3 = nm.M(f3);
        if (fj6.a0) {
            f4 = 9.0f;
        } else {
            f4 = 18.0f;
        }
        B2.setPadding(M3, 0, nm.M(f4), 0);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted)) {
            z12 = true;
        } else {
            z12 = false;
        }
        L.i(z12, 2131231561, null, fj6.M0(2131754008, null), new xp9(this, V2, (byte) 2));
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockFooter)) {
            z13 = true;
        } else {
            z13 = false;
        }
        oq9 oq9Var3 = new oq9(context, 2131231564);
        oq9Var3.a(z);
        oq9Var3.d = i;
        L.i(z13, 0, oq9Var3, fj6.M0(2131753985, null), new xp9(this, V2, (byte) 3));
        a8 B3 = L.B();
        if (fj6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int M4 = nm.M(f5);
        if (!fj6.a0) {
            f6 = 18.0f;
        }
        B3.setPadding(M4, 0, nm.M(f6), 0);
        L.c0();
        this.B0 = L;
    }

    public final void t0() {
        tr9 tr9Var = this.T.y3;
        if (tr9Var != null && tr9Var.w()) {
            w0();
            return;
        }
        new qo9(this.currentAccount, getResourceProvider(), new fq9(this, (byte) 0), getParentActivity()).show();
    }

    public final void u0(dc7 dc7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, dc7 dc7Var2, dc7 dc7Var3, pv1 pv1Var, boolean z, int i, int i2, zea zeaVar, long j2) {
        int i3 = this.currentAccount;
        if (dc7Var != null) {
            j5 a = j5.a(i3);
            yv1 yv1Var = this.N;
            js3 js3Var = oha.M;
            if (arrayList.isEmpty()) {
                return;
            }
            qoc qocVar = new qoc();
            int i4 = 0;
            qocVar.rtl = false;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock != null) {
                    qocVar.blocks.add(pageBlock);
                }
            }
            if (qocVar.blocks.isEmpty()) {
                return;
            }
            if (!arrayList2.isEmpty()) {
                qocVar.photos.addAll(arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                qocVar.documents.addAll(arrayList3);
            }
            IdentityHashMap identityHashMap = new IdentityHashMap();
            ArrayList<TL_iv.PageBlock> arrayList5 = qocVar.blocks;
            int size2 = arrayList5.size();
            while (i4 < size2) {
                TL_iv.PageBlock pageBlock2 = arrayList5.get(i4);
                i4++;
                oha.j(pageBlock2, identityHashMap);
            }
            oha.B(a.a).u(dc7Var, qocVar, arrayList4, yv1Var, false);
            return;
        }
        oha.Q(j5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, dc7Var2, dc7Var3, pv1Var, z, i, i2, zeaVar, 0L, j2, 0L);
    }

    public final void v0() {
        if (!t9f.h(this.currentAccount).p()) {
            showDialog(new dv8((e) this, 43, true));
        }
    }

    public final void w0() {
        wr9 l2 = this.T.l2();
        if (l2 != null) {
            qoc a = l2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            a1 a1Var = new a1(getParentActivity(), getResourceProvider());
            a1Var.k1(a);
            a1Var.e2 = new ng2(l2, (byte) 20);
            a1Var.show();
        }
    }

    public final boolean x0(View view) {
        int i;
        yv1 yv1Var = this.N;
        if (yv1Var != null && this.r == null && !yv1Var.f8() && this.T.p3() && !this.T.r3()) {
            if (!this.T.R3()) {
                O0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> e3 = this.T.e3();
            if (!e3.isEmpty()) {
                be7 be7Var = this.S0;
                if (be7Var != null) {
                    be7Var.f(false);
                    this.S0 = null;
                }
                be7 be7Var2 = new be7(getParentActivity(), getResourceProvider());
                this.S0 = be7Var2;
                be7Var2.setOnDismissListener(new jk8(this, (byte) 5));
                long a = this.N.a();
                dc7 dc7Var = this.N.K5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = mk7.w1(this.currentAccount).C1(a);
                tL_message.from_id = mk7.w1(this.currentAccount).C1(t9f.h(this.currentAccount).e());
                tL_message.flags2 |= 8192;
                qoc qocVar = new qoc();
                tL_message.rich_message = qocVar;
                qocVar.blocks = e3;
                qocVar.photos = this.T.G2();
                tL_message.rich_message.documents = this.T.D2();
                if (dc7Var != null && !dc7Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = dc7Var.j1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                dc7 dc7Var2 = new dc7(this.currentAccount, tL_message, false, false);
                if (dc7Var != null && !dc7Var.p) {
                    dc7Var2.C = dc7Var;
                }
                dc7Var2.B0 = true;
                dc7Var2.d3 = Boolean.TRUE;
                dc7Var2.o0(null);
                dc7Var2.w1 = true;
                this.S0.r(zt6.t(dc7Var2));
                this.C0.setScaleX(1.0f);
                this.C0.setScaleY(1.0f);
                f02 s = this.S0.s(this.C0, true, new yp9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new pq9(yle.Z(nm.M(22.0f), getThemedColor(yle.xi))));
                    be7 be7Var3 = this.S0;
                    int M = nm.M(44.0f);
                    be7Var3.s0 = true;
                    be7Var3.b0 = M;
                }
                h16 K = h16.K(this, this.C0);
                boolean D = faf.D(this.N.i());
                if (this.N.T4()) {
                    if (D) {
                        i = 2131745037;
                    } else {
                        i = 2131745388;
                    }
                    K.b(2131232092, fj6.M0(i, null), new tu(this, a, (byte) 29), false);
                    if (!D && a > 0) {
                        K.b(2131232279, fj6.M0(2131745109, null), new zp9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(2131231518, fj6.M0(2131745106, null), new zp9(this, (byte) 6), false);
                }
                K.b0();
                this.S0.q(K);
                this.S0.show();
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                return true;
            }
        }
        return false;
    }

    public final void y0(int i, int i2) {
        fs9 fs9Var = this.T;
        fs9Var.n4 = fs9Var.V2();
        w22 w22Var = new w22(getParentActivity(), this, false, false, true, getResourceProvider());
        w22Var.g3 = new ul9(this, w22Var, (byte) 1);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.D0();
        w22Var.X0(1, true);
        w22Var.a0(i);
        w22Var.y4 = new hq9(this, w22Var);
        w22Var.c1 = new hq9(this, w22Var);
        w22Var.b1 = new iq9(this, w22Var);
        w22Var.v0();
        if (i2 != 0) {
            w22Var.I0(i2);
        }
        w22Var.u(true, false);
        w22Var.show();
    }

    public qq9(Editable editable) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = Integer.MAX_VALUE;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new zp9(this, (byte) 0);
        this.a = editable;
    }

    public qq9(String str) {
        super(null);
        this.c = -1;
        this.d = -1;
        this.x = new Rect();
        this.J = new int[2];
        this.M = 1.0f;
        this.R = new ArrayList();
        this.j0 = new ArrayList();
        this.o0 = Integer.MAX_VALUE;
        this.p0 = new ArrayList();
        this.M0 = 0;
        this.O0 = -1;
        this.Q0 = new zp9(this, (byte) 0);
        this.f = str;
    }
}
