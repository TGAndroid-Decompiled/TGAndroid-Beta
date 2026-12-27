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
public final class ey9 extends e implements a38 {
    public tj9 A0;
    public y66 B0;
    public jo3 C0;
    public r1e D0;
    public j94 E0;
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
    public px9 L0;
    public float M;
    public int M0;
    public rx1 N;
    public boolean N0;
    public Runnable O;
    public int O0;
    public Runnable P;
    public boolean P0;
    public boolean Q;
    public final Runnable Q0;
    public final ArrayList R;
    public qx9 R0;
    public xx9 S;
    public vj7 S0;
    public uz9 T;
    public ValueAnimator T0;
    public View U;
    public float U0;
    public View V;
    public ix9 V0;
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
    public final r7c b;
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
    public h22 f0;
    public ImageView g0;
    public CharSequence h;
    public hh4 h0;
    public LinearLayout i0;
    public final ArrayList j0;
    public ImageView k0;
    public csd l0;
    public LinearLayout m0;
    public CharSequence n;
    public yx9 n0;
    public int o0;
    public final ArrayList p0;
    public LinearLayout q0;
    public vh7 r;
    public LinearLayout r0;
    public wd2 s;
    public LinearLayout s0;
    public zx9 t0;
    public zx9 u0;
    public zx9 v0;
    public eu1 w;
    public zx9 w0;
    public final Rect x;
    public zx9 x0;
    public eo0 y;
    public zx9 y0;
    public FrameLayout z0;

    public ey9(r7c r7cVar) {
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
        this.Q0 = new lx9(this, (byte) 0);
        this.b = r7cVar;
    }

    public static String l0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 7) {
                        if (i != 9) {
                            return null;
                        }
                        return qo6.M0(2131754864, null);
                    }
                    return qo6.M0(2131754859, null);
                }
                return qo6.M0(2131754850, null);
            }
            return qo6.M0(2131754855, null);
        }
        return qo6.M0(2131754849, null);
    }

    public static String n0(int i) {
        if (i == 1) {
            return qo6.M0(2131753626, null);
        }
        if (i == 2) {
            return qo6.M0(2131748729, null);
        }
        if (i == 16) {
            return qo6.M0(2131743338, null);
        }
        if (i == 8) {
            return qo6.M0(2131743886, null);
        }
        if (i == 256) {
            return qo6.M0(2131744715, null);
        }
        if (i == 4) {
            return qo6.M0(2131747984, null);
        }
        if (i == 65536) {
            return qo6.M0(2131748945, null);
        }
        if (i == 16384) {
            return qo6.M0(2131743874, null);
        }
        if (i != 32768) {
            return null;
        }
        return qo6.M0(2131743776, null);
    }

    public static void z0(krd krdVar, Context context, Runnable runnable, Runnable runnable2) {
        d01 h = de9.h(1, krdVar, context, false);
        LinearLayout j = de9.j(context, 1);
        h.Q = j;
        ImageView l = kl4.l(context, 2131231612);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int M = an.M(80.0f);
        int i = ord.xi;
        ShapeDrawable I = ord.I(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        l.setBackground(I);
        qsd.j(l, I, M2, null, krdVar);
        j.addView(l, tzg.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131753994, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        int i2 = ord.A6;
        qsd.X(textView, i2, krdVar);
        TextView l2 = de9.l(j, textView, tzg.t(-1, -2, 49, 25, 16, 25, 0), context);
        l2.setText(an.X2(qo6.M0(2131753995, null)));
        l2.setTextSize(1, 14.0f);
        l2.setGravity(17);
        qsd.X(l2, i2, krdVar);
        j.addView(l2, tzg.t(-1, -2, 49, 25, 11, 25, 0));
        z71 g = ayb.g(24, krdVar, context, true);
        g.setText(qo6.M0(2131753996, null));
        j.addView(g, tzg.t(-1, 48, 49, 14, 31, 14, 0));
        z71 g2 = ayb.g(24, krdVar, context, false);
        g2.setText(qo6.M0(2131753997, null));
        j.addView(g2, tzg.t(-1, 48, 49, 14, 2, 14, 6));
        h.show();
        g.setOnClickListener(new mx9(h, runnable2, (byte) 0));
        g2.setOnClickListener(new mx9(h, runnable, (byte) 1));
    }

    public final boolean A0() {
        r7c n2;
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
        eu1 eu1Var = this.N.e0;
        if (n2 != null && !this.Q) {
            uz9 uz9Var = this.T;
            if (uz9Var.p3() && !z0a.d(uz9Var.w3, uz9Var.x3) && eu1Var != null) {
                SpannableStringBuilder g = z0a.g(this.T.w3);
                rx1 rx1Var = eu1Var.H3;
                if (eu1Var.I0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                p24.m(spannableStringBuilder, eu1Var.I0.getPaint().getFontMetricsInt(), false, null, 0);
                ao[] aoVarArr = (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class);
                if (aoVarArr != null) {
                    for (ao aoVar : aoVarArr) {
                        aoVar.applyFontMetrics(eu1Var.I0.getPaint().getFontMetricsInt(), pn.f());
                    }
                }
                gj9.c(spannableStringBuilder);
                if (rx1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    q57.e0(eu1Var.U).V1(rx1Var.a(), rx1Var.U5(rx1Var.K5), charSequenceArr[0], q57.e0(eu1Var.U).Z(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                eu1Var.setRichDraftPreview(null);
                if (eu1Var.I0.getText() != null) {
                    eu1Var.I0.getText().clear();
                }
                eu1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        q57 mediaDataController = getMediaDataController();
        long a = this.N.a();
        rx1 rx1Var2 = this.N;
        mediaDataController.V1(a, rx1Var2.U5(rx1Var2.K5), "", null, null, null, null, 0L, false, false, n2);
        r7c r7cVar = n2;
        if (eu1Var == null) {
            return true;
        }
        eu1Var.setRichDraftPreview(r7cVar);
        return true;
    }

    public final ix9 B0() {
        ix9 focusedEditTextOrNull = this.T.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.V0 = focusedEditTextOrNull;
            this.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        ix9 ix9Var = this.V0;
        if (ix9Var != null) {
            return ix9Var;
        }
        return this.T.U2();
    }

    public final int C0(ix9 ix9Var) {
        if (ix9Var == this.V0 && this.T.getFocusedEditTextOrNull() != ix9Var) {
            return Math.min(this.W0, ix9Var.length());
        }
        return Math.max(0, ix9Var.getSelectionEnd());
    }

    public final void D0() {
        if (r0()) {
            Activity parentActivity = getParentActivity();
            uz9 uz9Var = this.T;
            Objects.requireNonNull(uz9Var);
            z0(getResourceProvider(), parentActivity, new bb2(uz9Var, (byte) 0), new lx9(this, (byte) 4));
        } else if (q0()) {
            dl.I(getParentActivity(), this.N.a(), new qs8(this, (byte) 9), getResourceProvider());
        } else {
            E0(0, 0, true);
        }
    }

    public final void E0(final int i, final int i2, final boolean z) {
        eu1 eu1Var;
        t12 t12Var;
        if (r0()) {
            Activity parentActivity = getParentActivity();
            uz9 uz9Var = this.T;
            Objects.requireNonNull(uz9Var);
            z0(getResourceProvider(), parentActivity, new bb2(uz9Var, (byte) 0), new lx9(this, (byte) 4));
        } else if (this.N != null && this.T.p3() && !this.T.r3()) {
            if (!this.T.R3()) {
                O0();
            } else if (!kq7.w1(this.currentAccount).K4()) {
                eu1 eu1Var2 = this.N.e0;
                if (eu1Var2 != null) {
                    this.Q = true;
                    Runnable runnable = this.O;
                    if (runnable != null) {
                        runnable.run();
                    }
                    eu1Var2.J1(z0a.g(this.T.w3), z, i, i2);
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
                final ArrayList a = y0a.a(this.currentAccount, e3);
                final long a2 = this.N.a();
                rx1 rx1Var = this.N;
                final vh7 vh7Var = rx1Var.K5;
                final vh7 vh7Var2 = rx1Var.q4;
                final gx1 gx1Var = rx1Var.I5;
                final long t7 = rx1Var.t7();
                final hna h7 = this.N.h7();
                final vh7 vh7Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        ey9.this.u0(vh7Var3, e3, G2, D2, a, a2, vh7Var, vh7Var2, gx1Var, z, i, i2, h7, t7);
                    }
                };
                Runnable runnable2 = this.O;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (vh7Var3 == null && (eu1Var = this.N.e0) != null && (t12Var = eu1Var.R3) != null) {
                    t12Var.o(null, z, i, i2, 0L);
                }
                if (i != 0 && vh7Var3 == null) {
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
            zx9 zx9Var = (zx9) obj;
            if (((Integer) zx9Var.getTag()).intValue() == 1) {
                zx9Var.setEnabled(z);
            }
        }
    }

    public final void G0(boolean z, boolean z2) {
        zx9 zx9Var = this.u0;
        if (zx9Var != null) {
            zx9Var.setEnabled(z);
        }
        zx9 zx9Var2 = this.v0;
        if (zx9Var2 != null) {
            zx9Var2.setEnabled(z2);
        }
        zx9 zx9Var3 = this.w0;
        if (zx9Var3 != null) {
            zx9Var3.setEnabled(z);
        }
        zx9 zx9Var4 = this.x0;
        if (zx9Var4 != null) {
            zx9Var4.setEnabled(z);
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
            tj9 tj9Var = this.A0;
            if (z2) {
                tj9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(d93.h).start();
            } else {
                tj9Var.animate().cancel();
                this.A0.setScaleX(f);
                this.A0.setScaleY(f);
            }
            tj9 tj9Var2 = this.A0;
            if (z) {
                i = ord.k7;
            } else {
                i = ord.A6;
            }
            qsd.s(tj9Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            qj9 animatedDrawable = this.A0.getAnimatedDrawable();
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
        wd2 wd2Var = this.s;
        int[] iArr = this.J;
        wd2Var.getLocationInWindow(iArr);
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
        iArr4[0] = (int) (iArr4[0] - (this.w.I0.getX() - an.M(16.0f)));
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey9.J0():void");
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
                M3 = an.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).withEndAction(new lx9(this, (byte) 1)).start();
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
                M4 = an.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(d93Var).withEndAction(new lx9(this, (byte) 2)).start();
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(d93Var).withEndAction(new lx9(this, (byte) 3)).start();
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
            M = an.M(30.0f);
        }
        linearLayout5.setTranslationY(M);
        csd csdVar = this.l0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        csdVar.setVisibility(i3);
        csd csdVar2 = this.l0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        csdVar2.setAlpha(f4);
        csd csdVar3 = this.l0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        csdVar3.setScaleX(f5);
        csd csdVar4 = this.l0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        csdVar4.setScaleY(f6);
        csd csdVar5 = this.l0;
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = an.M(30.0f);
        }
        csdVar5.setTranslationY(M2);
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
        ix9 ix9Var;
        int max3;
        boolean z8;
        boolean z9;
        qpd textSelectionHelper = this.T.getTextSelectionHelper();
        ArrayList arrayList = this.p0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            zx9 zx9Var = this.y0;
            boolean z10 = false;
            if (zx9Var != null) {
                uz9 uz9Var = this.T;
                int[] M4 = uz9Var.M4();
                if (M4 != null && uz9Var.M3(M4[0], M4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                zx9Var.setSelected(z9);
            }
            boolean Q3 = this.T.Q3();
            uz9 uz9Var2 = this.T;
            if (Q3) {
                qpd textSelectionHelper2 = uz9Var2.getTextSelectionHelper();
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
                    zx9 zx9Var2 = (zx9) obj;
                    zx9Var2.setSelected(this.T.P3(((Integer) zx9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    ix9Var = this.T.Z4(i, i2);
                } else {
                    ix9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (ix9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), ix9Var.length()));
                }
                zx9 zx9Var3 = this.u0;
                if (zx9Var3 != null) {
                    if (ix9Var != null && max4 < max3 && r3a.h(ix9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zx9Var3.setSelected(z8);
                }
                zx9 zx9Var4 = this.w0;
                if (zx9Var4 != null) {
                    if (ix9Var != null && max4 < max3 && r3a.g(ix9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    zx9Var4.setSelected(z10);
                }
                F0(true);
                G0(z7, this.T.p2());
            } else if (uz9Var2.B3()) {
                qpd textSelectionHelper3 = this.T.getTextSelectionHelper();
                ix9 x2 = this.T.x2(textSelectionHelper3.p0);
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
                    zx9 zx9Var5 = (zx9) obj2;
                    int intValue = ((Integer) zx9Var5.getTag()).intValue();
                    if (x2 != null && max < max2 && (x2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zx9Var5.setSelected(z6);
                }
                zx9 zx9Var6 = this.u0;
                if (zx9Var6 != null) {
                    if (x2 != null && max < max2 && r3a.h(x2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zx9Var6.setSelected(z5);
                }
                zx9 zx9Var7 = this.w0;
                if (zx9Var7 != null) {
                    if (x2 != null && max < max2 && r3a.g(x2.getText(), max, max2)) {
                        z10 = true;
                    }
                    zx9Var7.setSelected(z10);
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
                    zx9 zx9Var8 = (zx9) arrayList.get(i14);
                    int intValue2 = ((Integer) zx9Var8.getTag()).intValue();
                    if (z && this.T.O3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zx9Var8.setSelected(z4);
                    i14 = i15;
                }
                F0(!this.T.N3());
                zx9 zx9Var9 = this.u0;
                if (zx9Var9 != null) {
                    if (z) {
                        Editable S4 = this.T.S4(i10, i12, i11, i13);
                        if (S4 == null) {
                            h = false;
                        } else {
                            h = r3a.h(S4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            zx9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    zx9Var9.setSelected(z3);
                }
                zx9 zx9Var10 = this.w0;
                if (zx9Var10 != null) {
                    if (z) {
                        Editable S42 = this.T.S4(i10, i12, i11, i13);
                        if (S42 == null) {
                            g = false;
                        } else {
                            g = r3a.g(S42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            zx9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    zx9Var10.setSelected(z2);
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
        iy9 iy9Var = this.T.U3;
        if (iy9Var != null && !iy9Var.c.isEmpty()) {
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
        if (!kq7.w1(this.currentAccount).K4() && !mfe.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zx9) obj).setPremiumLocked(z);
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
        g19.t(animate, f, 150L);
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
        this.S = new xx9(this, context);
        setHasOwnBackground(true);
        this.S.setFocusable(true);
        this.S.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.S.setDefaultFocusHighlightEnabled(false);
        }
        this.I0 = kq7.f1().getInt("kbd_height", an.M(200.0f));
        this.J0 = kq7.f1().getInt("kbd_height_land3", an.M(200.0f));
        ?? obj = new Object();
        this.L0 = obj;
        this.S.r.add(obj);
        uz9 uz9Var = new uz9(context, this.currentAccount, getResourceProvider(), new kc5(this, (byte) 27));
        this.T = uz9Var;
        uz9Var.setFileRefParentObject(this.r);
        this.S.addView(this.T, tzg.e(-1, -1, 119));
        this.S.addView(this.T.getOverlayView(), tzg.c(-1.0f, -1));
        r7c r7cVar = this.b;
        if (r7cVar != null) {
            uz9 uz9Var2 = this.T;
            ArrayList arrayList2 = uz9Var2.w3;
            uz9Var2.v3 = r7cVar;
            uz9.b3(arrayList2, r7cVar.blocks, uz9Var2.x3);
            uz9Var2.b4();
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                uz9Var2.F4((jn0) arrayList2.get(i4));
            }
            uz9Var2.j3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                uz9 uz9Var3 = this.T;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = uz9Var3.x3;
                ArrayList arrayList3 = uz9Var3.w3;
                if (!TextUtils.isEmpty(charSequence)) {
                    uz9.b3(arrayList3, z0a.b(charSequence), hashMap);
                }
                arrayList3.addAll(uz9Var3.G4(b0a.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    uz9.b3(arrayList3, z0a.b(charSequence2), hashMap);
                }
                uz9Var3.b4();
                uz9Var3.j3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.T.setInitialText(editable);
                }
            }
        }
        iy9 iy9Var = this.T.U3;
        if (iy9Var != null) {
            iy9Var.j();
        }
        View view = new View(context);
        this.U = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i5 = ord.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i5), ord.q1(0.0f, getThemedColor(i5))}));
        this.S.addView(this.U, tzg.e(-1, 68, 55));
        View view2 = new View(context);
        this.V = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{ord.q1(0.0f, getThemedColor(i5)), getThemedColor(i5)}));
        this.S.addView(this.V, tzg.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClipChildren(false);
        this.W.setClipToPadding(false);
        this.S.addView(this.W, tzg.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.X = imageView;
        imageView.setImageResource(2131231249);
        ImageView imageView2 = this.X;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.X;
        int themedColor = getThemedColor(i5);
        int themedColor2 = getThemedColor(i5);
        int i6 = ord.c6;
        imageView3.setBackground(new dy9(ord.X(themedColor, ord.s(themedColor2, getThemedColor(i6)), an.M(22.0f), an.M(22.0f))));
        ImageView imageView4 = this.X;
        int i7 = ord.A6;
        krd resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView4, i7, resourceProvider, mode);
        m6h.a(this.X);
        this.X.setContentDescription(qo6.M0(2131754874, null));
        this.X.setOnClickListener(new kx9(this, (byte) 2));
        this.W.addView(this.X, tzg.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(0);
        this.Y.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i5))));
        this.W.addView(this.Y, tzg.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.Z = imageView5;
        imageView5.setImageResource(2131231608);
        this.Z.setScaleType(scaleType);
        qsd.R(this.Z, ord.d0(getThemedColor(i6), 1, -1), null, qsd.M(i6), getResourceProvider());
        qsd.s(this.Z, i7, getResourceProvider(), mode);
        m6h.a(this.Z);
        this.Z.setContentDescription(qo6.M0(2131743336, null));
        this.Z.setOnClickListener(new kx9(this, (byte) 3));
        this.Y.addView(this.Z, tzg.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setImageResource(2131231591);
        this.a0.setScaleType(scaleType);
        qsd.R(this.a0, ord.d0(getThemedColor(i6), 1, -1), null, qsd.M(i6), getResourceProvider());
        qsd.s(this.a0, i7, getResourceProvider(), mode);
        m6h.a(this.a0);
        this.a0.setContentDescription(qo6.M0(2131745906, null));
        this.a0.setOnClickListener(new kx9(this, (byte) 4));
        this.Y.addView(this.a0, tzg.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.c0 = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.c0.setClipToPadding(false);
        this.S.addView(this.c0, tzg.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.d0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.c0.addView(this.d0, tzg.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.e0.setClipChildren(false);
        this.e0.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        this.d0.addView(this.e0, tzg.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.b0 = frameLayout4;
        this.d0.addView(frameLayout4, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.g0 = imageView7;
        imageView7.setImageDrawable(new ud(context));
        this.g0.setScaleType(scaleType);
        qsd.s(this.g0, i7, getResourceProvider(), mode);
        this.g0.setBackground(new dy9(ord.X(getThemedColor(i5), ord.s(getThemedColor(i5), getThemedColor(i6)), an.M(22.0f), an.M(22.0f))));
        this.e0.addView(this.g0, tzg.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        m6h.a(this.g0);
        this.g0.setContentDescription(qo6.M0(2131755003, null));
        this.g0.setOnClickListener(new kx9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i5))));
        frameLayout5.addView(frameLayout6, tzg.e(-2, 44, 81));
        hh4 hh4Var = new hh4(context, (byte) 1);
        this.h0 = hh4Var;
        hh4Var.setClipToOutline(true);
        this.h0.setOutlineProvider(new sk((byte) 11));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.i0 = linearLayout3;
        linearLayout3.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        this.i0.setOrientation(0);
        this.h0.addView(this.i0);
        frameLayout6.addView(this.h0, tzg.c(-1.0f, -1));
        h22 h22Var = new h22(context, 24);
        this.f0 = h22Var;
        h22Var.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        qsd.s(this.f0, i7, getResourceProvider(), mode);
        qsd.R(this.f0, ord.X(getThemedColor(i5), getThemedColor(i6), an.M(20.0f), an.M(20.0f)), qsd.M(i5), qsd.M(i6), getResourceProvider());
        this.f0.j(f22.e, false);
        this.i0.addView(this.f0, tzg.r(38, 38, 16));
        m6h.a(this.f0);
        this.f0.setContentDescription(qo6.M0(2131754880, null));
        this.f0.setOnClickListener(new kx9(this, (byte) 6));
        h0(2131231605, 1, false).setOnClickListener(new n69(this, context, (byte) 8));
        h0(2131231577, 2, true).setOnClickListener(new kx9(this, (byte) 7));
        h0(2131231594, 4, true).setOnClickListener(new kx9(this, (byte) 8));
        h0(2131231579, 7, true).setOnClickListener(new kx9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.k0 = imageView8;
        imageView8.setImageResource(2131232520);
        this.k0.setScaleType(scaleType);
        qsd.s(this.k0, i7, getResourceProvider(), mode);
        qsd.R(this.k0, ord.X(getThemedColor(i5), getThemedColor(i6), an.M(20.0f), an.M(20.0f)), qsd.M(i5), qsd.M(i6), getResourceProvider());
        this.i0.addView(this.k0, tzg.t(38, 38, 16, 2, 0, 0, 0));
        m6h.a(this.k0);
        this.k0.setContentDescription(qo6.M0(2131754917, null));
        this.k0.setOnClickListener(new kx9(this, (byte) 11));
        this.e0.addView(frameLayout5, tzg.l(1.0f, 0, 44));
        csd csdVar = new csd((byte) 13, context, this);
        this.l0 = csdVar;
        csdVar.setOrientation(0);
        this.l0.setClipToPadding(false);
        this.l0.setClipChildren(false);
        this.l0.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        this.c0.addView(this.l0, tzg.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.z0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.z0.setClipToPadding(false);
        this.z0.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        this.c0.addView(this.z0, tzg.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.A0 = imageView9;
        imageView9.f(2131624059, an.M(16.0f), an.M(16.0f), null);
        qj9 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.A0.setScaleType(scaleType);
        qsd.s(this.A0, i7, getResourceProvider(), mode);
        this.A0.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i5))));
        this.z0.addView(this.A0, tzg.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i5))));
        this.l0.addView(frameLayout8, tzg.c(44.0f, -2));
        yx9 yx9Var = new yx9(this, context);
        this.n0 = yx9Var;
        yx9Var.setHorizontalScrollBarEnabled(false);
        this.n0.setClipToOutline(true);
        this.n0.setOutlineProvider(new sk((byte) 12));
        frameLayout8.addView(this.n0, tzg.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.m0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.m0.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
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
        zx9 zx9Var = new zx9(2131231590, getResourceProvider(), context);
        this.y0 = zx9Var;
        zx9Var.setContentDescription(qo6.M0(2131746004, null));
        this.y0.setOnClickListener(new kx9(this, (byte) 12));
        LinearLayout linearLayout5 = this.m0;
        zx9 zx9Var2 = this.y0;
        if (linearLayout5.getChildCount() > 0) {
            i = 2;
        } else {
            i = 0;
        }
        linearLayout5.addView(zx9Var2, tzg.t(38, 38, 16, i, 0, 0, 0));
        zx9 zx9Var3 = new zx9(2131231558, getResourceProvider(), context);
        this.v0 = zx9Var3;
        zx9Var3.setContentDescription(qo6.M0(2131745572, null));
        this.v0.setOnClickListener(new kx9(this, (byte) 13));
        LinearLayout linearLayout6 = this.m0;
        zx9 zx9Var4 = this.v0;
        if (linearLayout6.getChildCount() > 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        linearLayout6.addView(zx9Var4, tzg.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.r0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.r0.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        this.r0.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i5))));
        this.l0.addView(this.r0, tzg.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        zx9 zx9Var5 = new zx9(2131231758, getResourceProvider(), context);
        this.u0 = zx9Var5;
        zx9Var5.setContentDescription(qo6.M0(2131751667, null));
        this.u0.setOnClickListener(new kx9(this, (byte) 14));
        this.r0.addView(this.u0, tzg.r(38, 38, 16));
        zx9 zx9Var6 = new zx9(2131232092, getResourceProvider(), context);
        this.w0 = zx9Var6;
        zx9Var6.setContentDescription(qo6.M0(2131754857, null));
        this.w0.setOnClickListener(new kx9(this, (byte) 15));
        this.r0.addView(this.w0, tzg.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.s0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.s0.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        this.s0.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i5))));
        this.l0.addView(this.s0, tzg.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        zx9 zx9Var7 = new zx9(2131231579, getResourceProvider(), context);
        this.x0 = zx9Var7;
        zx9Var7.d();
        arrayList.add(this.x0);
        this.x0.setContentDescription(qo6.M0(2131754859, null));
        this.x0.setOnClickListener(new kx9(this, (byte) 16));
        this.s0.addView(this.x0, tzg.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.q0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.q0.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        this.q0.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i5))));
        this.l0.addView(this.q0, 0, tzg.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        zx9 zx9Var8 = new zx9(0, getResourceProvider(), context);
        this.t0 = zx9Var8;
        zx9Var8.setImageDrawable(new ud(context));
        this.t0.setContentDescription(qo6.M0(2131755003, null));
        this.t0.setOnClickListener(new kx9(this, (byte) 0));
        this.q0.addView(this.t0, tzg.r(38, 38, 16));
        if (this.r != null) {
            i3 = 2131231511;
        } else if (q0()) {
            i3 = 2131231521;
        } else {
            i3 = 2131232725;
        }
        jo3 jo3Var = new jo3(this, context, i3, getResourceProvider());
        this.C0 = jo3Var;
        jo3Var.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(ord.Je))));
        m6h.a(this.C0);
        this.e0.addView(this.C0, tzg.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.C0.setContentDescription(qo6.M0(2131745196, null));
        this.C0.setOnClickListener(new kx9(this, (byte) 1));
        this.C0.setOnLongClickListener(new yu(this, (byte) 14));
        jo3 jo3Var2 = this.C0;
        if (jo3Var2 != null) {
            jo3Var2.setLocked(r0());
        }
        this.S.setPadding(0, an.m, 0, 0);
        m0();
        K0(0, false);
        M0();
        this.S.getViewTreeObserver().addOnGlobalFocusChangeListener(new db2(this, (byte) 2));
        N0();
        if (this.e) {
            this.T.H2();
            this.e = false;
        }
        xx9 xx9Var = this.S;
        this.fragmentView = xx9Var;
        return xx9Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.o5) {
            jo3 jo3Var = this.C0;
            if (jo3Var != null) {
                jo3Var.setLocked(r0());
            }
            N0();
        }
    }

    public final zx9 h0(int i, int i2, boolean z) {
        int i3;
        zx9 zx9Var = new zx9(i, getResourceProvider(), this.i0.getContext());
        if (z) {
            zx9Var.d();
            this.R.add(zx9Var);
        }
        zx9Var.setTag(Integer.valueOf(i2));
        zx9Var.setContentDescription(l0(i2));
        this.j0.add(zx9Var);
        LinearLayout linearLayout = this.i0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(zx9Var, tzg.t(38, 38, 16, i3, 0, 0, 0));
        return zx9Var;
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(Context context, int i, int i2, boolean z) {
        int i3;
        zx9 zx9Var = new zx9(i, getResourceProvider(), context);
        if (z) {
            zx9Var.d();
            this.R.add(zx9Var);
        }
        zx9Var.setTag(Integer.valueOf(i2));
        zx9Var.setContentDescription(n0(i2));
        zx9Var.setOnClickListener(new v0(this, i2, (byte) 24));
        this.p0.add(zx9Var);
        LinearLayout linearLayout = this.m0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(zx9Var, tzg.t(38, 38, 16, i3, 0, 0, 0));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        uz9 uz9Var = this.T;
        if (uz9Var != null && uz9Var.y3.w()) {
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
        ofFloat.addUpdateListener(new nx9(this, (byte) 1));
        this.T0.setInterpolator(d93.h);
        this.T0.setDuration(250L);
        this.T0.start();
    }

    public final void k0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        j94 j94Var = this.E0;
        if (j94Var != null && (layoutParams = (FrameLayout.LayoutParams) j94Var.getLayoutParams()) != null) {
            int o0 = o0();
            xx9 xx9Var = this.S;
            if (xx9Var == null) {
                max = o0();
            } else {
                max = Math.max(o0(), ((xx9Var.getMeasuredHeight() - this.S.getPaddingTop()) - an.M(240.0f)) - this.X0);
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
        j94 j94Var = this.E0;
        if (j94Var != null && (layoutParams = (FrameLayout.LayoutParams) j94Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.X0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.E0.setLayoutParams(layoutParams);
            }
        }
        k0();
        int max = Math.max(Math.max(this.H0, this.X0), this.Y0);
        this.T.setPadding(0, an.M(60.0f), 0, an.M(110.0f) + max);
        uz9 uz9Var = this.T;
        int i3 = this.X0;
        int i4 = this.Y0;
        int i5 = this.H0;
        uz9Var.Z3 = i3;
        uz9Var.a4 = i4;
        uz9Var.b4 = i5;
        int i6 = -max;
        this.c0.setTranslationY(i6);
        this.V.setTranslationY(i6 + this.X0);
    }

    public final int o0() {
        int i;
        Point point = an.q;
        if (point.x > point.y) {
            i = this.J0;
        } else {
            i = this.I0;
        }
        if (i <= 0) {
            return an.M(200.0f);
        }
        return i;
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    uz9 uz9Var = this.T;
                    Uri data = intent.getData();
                    if (data == null) {
                        uz9Var.getClass();
                        return;
                    } else if (uz9Var.getContext() != null) {
                        Utilities.e.b(new wg9(uz9Var, data, (byte) 29));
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
                j94 j94Var = this.E0;
                if (j94Var != null) {
                    j94Var.r(false);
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
        if (!an.S1() && this.s != null && this.w != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            wd2 wd2Var = this.s;
            this.y = wd2Var.r;
            wd2Var.e = false;
            wd2Var.invalidate();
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
            ofFloat.addUpdateListener(new nx9(this, (byte) 0));
            ofFloat.addListener(new ah8(this, runnable, (byte) 11));
            FrameLayout frameLayout = this.W;
            if (!z) {
                Property property = View.ALPHA;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, property, 0.0f);
                FrameLayout frameLayout2 = this.W;
                Property property2 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, property2, -an.M(16.0f)), ObjectAnimator.ofFloat(this.d0, property, 0.0f), ObjectAnimator.ofFloat(this.d0, property2, an.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.U, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.V, property, 1.0f, 0.0f));
            } else {
                Property property3 = View.ALPHA;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, property3, 0.0f, 1.0f);
                FrameLayout frameLayout3 = this.W;
                Property property4 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, property4, -an.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.d0, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.d0, property4, an.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.U, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.V, property3, 0.0f, 1.0f));
            }
            animatorSet.setDuration(420L);
            animatorSet.setInterpolator(d93.h);
            this.S.post(new zu(animatorSet, (byte) 1));
            return animatorSet;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.o5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        px9 px9Var;
        e38.f(this.currentAccount).n(this, e38.o5);
        if (!this.Z0) {
            A0();
            this.Z0 = true;
        }
        qx9 qx9Var = this.R0;
        if (qx9Var != null) {
            this.R0 = null;
            an.h3(qx9Var);
        }
        vj7 vj7Var = this.S0;
        if (vj7Var != null) {
            vj7Var.g();
            this.S0 = null;
        }
        uz9 uz9Var = this.T;
        if (uz9Var != null) {
            uz9Var.L2();
        }
        r1e r1eVar = this.D0;
        if (r1eVar != null) {
            r1eVar.b();
        }
        super.onFragmentDestroy();
        j94 j94Var = this.E0;
        if (j94Var != null) {
            j94Var.z();
        }
        xx9 xx9Var = this.S;
        if (xx9Var != null && (px9Var = this.L0) != null) {
            xx9Var.r.remove(px9Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.X0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
        layoutParams.height = an.M(68.0f) + this.X0;
        this.V.setLayoutParams(layoutParams);
        m0();
    }

    @Override
    public final w9f onInsetsInternal(View view, w9f w9fVar) {
        boolean z;
        y66 y66Var;
        t26 f = w9fVar.a.f(3);
        int i = w9fVar.a.f(8).d;
        this.Y0 = i;
        int i2 = i - f.d;
        boolean z2 = this.K0;
        if (i2 > an.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (z && i2 > an.M(50.0f) && !an.E && !an.S1()) {
            Point point = an.q;
            if (point.x > point.y) {
                this.J0 = i2;
                kq7.f1().edit().putInt("kbd_height_land3", this.J0).commit();
            } else {
                this.I0 = i2;
                kq7.f1().edit().putInt("kbd_height", this.I0).commit();
            }
        }
        if (this.K0 && !z2 && this.F0 && !this.G0) {
            p0(false);
        }
        if (!this.K0 && z2 && (y66Var = this.B0) != null) {
            y66Var.v();
            this.B0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return w9f.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = ord.X5;
            int themedColor = getThemedColor(i);
            int i2 = ord.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = ord.Je;
            int themedColor3 = getThemedColor(i3);
            if (!this.d1 || themedColor != this.a1 || themedColor2 != this.b1 || themedColor3 != this.c1) {
                this.d1 = true;
                this.a1 = themedColor;
                this.b1 = themedColor2;
                this.c1 = themedColor3;
                View view = this.U;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), ord.q1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.V;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.q1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.setBackground(new dy9(ord.X(getThemedColor(i), ord.s(getThemedColor(i), getThemedColor(i2)), an.M(22.0f), an.M(22.0f))));
                }
                LinearLayout linearLayout = this.Y;
                if (linearLayout != null) {
                    linearLayout.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.g0;
                if (imageView2 != null) {
                    imageView2.setBackground(new dy9(ord.X(getThemedColor(i), ord.s(getThemedColor(i), getThemedColor(i2)), an.M(22.0f), an.M(22.0f))));
                }
                tj9 tj9Var = this.A0;
                if (tj9Var != null) {
                    tj9Var.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.r0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.s0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.q0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i))));
                }
                jo3 jo3Var = this.C0;
                if (jo3Var != null) {
                    jo3Var.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        uz9 uz9Var;
        int i;
        uz9 uz9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (uz9Var2 = this.T) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!uz9Var2.d2(i, i2)) {
                uz9Var2.post(new sy9(uz9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (uz9Var = this.T) != null && !uz9Var.f3()) {
                uz9Var.post(new bb2(uz9Var, (byte) 5));
            }
        }
    }

    public final void p0(boolean z) {
        if (this.G0) {
            this.G0 = false;
            j94 j94Var = this.E0;
            if (j94Var != null) {
                j94Var.r(false);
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
        j94 j94Var2 = this.E0;
        if (j94Var2 != null) {
            j94Var2.setTranslationY(0.0f);
            this.E0.setVisibility(8);
        }
        if (this.F0 || this.H0 != 0) {
            this.F0 = false;
            this.H0 = 0;
            m0();
        }
        h22 h22Var = this.f0;
        if (h22Var != null) {
            h22Var.j(f22.e, z);
        }
    }

    public final boolean q0() {
        rx1 rx1Var;
        if (this.r == null && (rx1Var = this.N) != null && rx1Var.f8()) {
            return true;
        }
        return false;
    }

    public final boolean r0() {
        if (!kq7.w1(this.currentAccount).K4() && !mfe.h(this.currentAccount).p()) {
            uz9 uz9Var = this.T;
            if (z0a.d(uz9Var.w3, uz9Var.x3)) {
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
        y66 y66Var = this.B0;
        if (y66Var != null) {
            y66Var.v();
            this.B0 = null;
        }
        if (!kq7.w1(this.currentAccount).K4() && !mfe.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final jn0 V2 = this.T.V2();
        final y66 L = y66.L(this, view);
        L.h0 = true;
        y66 M = L.M();
        M.b(2131231249, qo6.M0(2131753710, null), new sq1(L, (byte) 7), false);
        M.k();
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockHeading1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        M.i(z2, 2131231568, null, qo6.M0(2131753983, null), new Runnable(this) {
            public final ey9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                y66 y66Var2 = L;
                jn0 jn0Var = V2;
                ey9 ey9Var = this.b;
                switch (b) {
                    case 0:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading1());
                        y66Var2.v();
                        return;
                    case 1:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading2());
                        y66Var2.v();
                        return;
                    case 2:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading3());
                        y66Var2.v();
                        return;
                    case 3:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading4());
                        y66Var2.v();
                        return;
                    case 4:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading5());
                        y66Var2.v();
                        return;
                    default:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading6());
                        y66Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, pxa.S0 + 2);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockHeading2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        M.i(z3, 2131231569, null, qo6.M0(2131753982, null), new Runnable(this) {
            public final ey9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                y66 y66Var2 = L;
                jn0 jn0Var = V2;
                ey9 ey9Var = this.b;
                switch (b) {
                    case 0:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading1());
                        y66Var2.v();
                        return;
                    case 1:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading2());
                        y66Var2.v();
                        return;
                    case 2:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading3());
                        y66Var2.v();
                        return;
                    case 3:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading4());
                        y66Var2.v();
                        return;
                    case 4:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading5());
                        y66Var2.v();
                        return;
                    default:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading6());
                        y66Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, pxa.S0 + 1);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockHeading3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        M.i(z4, 2131231570, null, qo6.M0(2131753981, null), new Runnable(this) {
            public final ey9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                y66 y66Var2 = L;
                jn0 jn0Var = V2;
                ey9 ey9Var = this.b;
                switch (b) {
                    case 0:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading1());
                        y66Var2.v();
                        return;
                    case 1:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading2());
                        y66Var2.v();
                        return;
                    case 2:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading3());
                        y66Var2.v();
                        return;
                    case 3:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading4());
                        y66Var2.v();
                        return;
                    case 4:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading5());
                        y66Var2.v();
                        return;
                    default:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading6());
                        y66Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, pxa.S0);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockHeading4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        M.i(z5, 2131231571, null, qo6.M0(2131753980, null), new Runnable(this) {
            public final ey9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                y66 y66Var2 = L;
                jn0 jn0Var = V2;
                ey9 ey9Var = this.b;
                switch (b) {
                    case 0:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading1());
                        y66Var2.v();
                        return;
                    case 1:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading2());
                        y66Var2.v();
                        return;
                    case 2:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading3());
                        y66Var2.v();
                        return;
                    case 3:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading4());
                        y66Var2.v();
                        return;
                    case 4:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading5());
                        y66Var2.v();
                        return;
                    default:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading6());
                        y66Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, pxa.S0 - 1);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockHeading5)) {
            z6 = true;
        } else {
            z6 = false;
        }
        M.i(z6, 2131231572, null, qo6.M0(2131753979, null), new Runnable(this) {
            public final ey9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                y66 y66Var2 = L;
                jn0 jn0Var = V2;
                ey9 ey9Var = this.b;
                switch (b) {
                    case 0:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading1());
                        y66Var2.v();
                        return;
                    case 1:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading2());
                        y66Var2.v();
                        return;
                    case 2:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading3());
                        y66Var2.v();
                        return;
                    case 3:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading4());
                        y66Var2.v();
                        return;
                    case 4:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading5());
                        y66Var2.v();
                        return;
                    default:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading6());
                        y66Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, pxa.S0 - 2);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockHeading6)) {
            z7 = true;
        } else {
            z7 = false;
        }
        M.i(z7, 2131231573, null, qo6.M0(2131753978, null), new Runnable(this) {
            public final ey9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                y66 y66Var2 = L;
                jn0 jn0Var = V2;
                ey9 ey9Var = this.b;
                switch (b) {
                    case 0:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading1());
                        y66Var2.v();
                        return;
                    case 1:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading2());
                        y66Var2.v();
                        return;
                    case 2:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading3());
                        y66Var2.v();
                        return;
                    case 3:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading4());
                        y66Var2.v();
                        return;
                    case 4:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading5());
                        y66Var2.v();
                        return;
                    default:
                        ey9Var.T.h5(jn0Var, new TL_iv.pageBlockHeading6());
                        y66Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(an.r1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, pxa.S0 - 3);
        if (V2 != null && uz9.H3(V2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        cy9 cy9Var = new cy9(context, 2131231567);
        cy9Var.a(z);
        int i = ord.A8;
        cy9Var.d = i;
        L.i(z8, 0, cy9Var, qo6.M0(2131753984, null), new s30(L, M, (byte) 10));
        L.B().a.setTypeface(an.o());
        c8 B = L.B();
        float f6 = 9.0f;
        if (qo6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int M2 = an.M(f);
        if (qo6.a0) {
            f2 = 9.0f;
        } else {
            f2 = 18.0f;
        }
        B.setPadding(M2, 0, an.M(f2), 0);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph)) {
            z9 = true;
        } else {
            z9 = false;
        }
        L.i(z9, 2131231606, null, qo6.M0(2131753941, null), new jx9(this, V2, (byte) 4));
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote)) {
            z10 = true;
        } else {
            z10 = false;
        }
        L.i(z10, 2131231590, null, qo6.M0(2131753949, null), new jx9(this, V2, (byte) 5));
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote)) {
            z11 = true;
        } else {
            z11 = false;
        }
        cy9 cy9Var2 = new cy9(context, 2131231589);
        cy9Var2.a(z);
        cy9Var2.d = i;
        L.i(z11, 0, cy9Var2, qo6.M0(2131753950, null), new jx9(this, V2, (byte) 1));
        c8 B2 = L.B();
        if (qo6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int M3 = an.M(f3);
        if (qo6.a0) {
            f4 = 9.0f;
        } else {
            f4 = 18.0f;
        }
        B2.setPadding(M3, 0, an.M(f4), 0);
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted)) {
            z12 = true;
        } else {
            z12 = false;
        }
        L.i(z12, 2131231561, null, qo6.M0(2131754008, null), new jx9(this, V2, (byte) 2));
        if (V2 != null && (V2.b instanceof TL_iv.pageBlockFooter)) {
            z13 = true;
        } else {
            z13 = false;
        }
        cy9 cy9Var3 = new cy9(context, 2131231564);
        cy9Var3.a(z);
        cy9Var3.d = i;
        L.i(z13, 0, cy9Var3, qo6.M0(2131753985, null), new jx9(this, V2, (byte) 3));
        c8 B3 = L.B();
        if (qo6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int M4 = an.M(f5);
        if (!qo6.a0) {
            f6 = 18.0f;
        }
        B3.setPadding(M4, 0, an.M(f6), 0);
        L.c0();
        this.B0 = L;
    }

    public final void t0() {
        iz9 iz9Var = this.T.y3;
        if (iz9Var != null && iz9Var.w()) {
            w0();
            return;
        }
        new cw9(this.currentAccount, getResourceProvider(), new rx9(this, (byte) 0), getParentActivity()).show();
    }

    public final void u0(vh7 vh7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, vh7 vh7Var2, vh7 vh7Var3, gx1 gx1Var, boolean z, int i, int i2, hna hnaVar, long j2) {
        int i3 = this.currentAccount;
        if (vh7Var != null) {
            k5 a = k5.a(i3);
            rx1 rx1Var = this.N;
            jv3 jv3Var = wpa.M;
            if (arrayList.isEmpty()) {
                return;
            }
            r7c r7cVar = new r7c();
            int i4 = 0;
            r7cVar.rtl = false;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock != null) {
                    r7cVar.blocks.add(pageBlock);
                }
            }
            if (r7cVar.blocks.isEmpty()) {
                return;
            }
            if (!arrayList2.isEmpty()) {
                r7cVar.photos.addAll(arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                r7cVar.documents.addAll(arrayList3);
            }
            IdentityHashMap identityHashMap = new IdentityHashMap();
            ArrayList<TL_iv.PageBlock> arrayList5 = r7cVar.blocks;
            int size2 = arrayList5.size();
            while (i4 < size2) {
                TL_iv.PageBlock pageBlock2 = arrayList5.get(i4);
                i4++;
                wpa.j(pageBlock2, identityHashMap);
            }
            wpa.B(a.a).u(vh7Var, r7cVar, arrayList4, rx1Var, false);
            return;
        }
        wpa.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, vh7Var2, vh7Var3, gx1Var, z, i, i2, hnaVar, 0L, j2, 0L);
    }

    public final void v0() {
        if (!mfe.h(this.currentAccount).p()) {
            showDialog(new w19((e) this, 43, true));
        }
    }

    public final void w0() {
        lz9 l2 = this.T.l2();
        if (l2 != null) {
            r7c a = l2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            a1 a1Var = new a1(getParentActivity(), getResourceProvider());
            a1Var.k1(a);
            a1Var.e2 = new yi2(l2, (byte) 20);
            a1Var.show();
        }
    }

    public final boolean x0(View view) {
        int i;
        rx1 rx1Var = this.N;
        if (rx1Var != null && this.r == null && !rx1Var.f8() && this.T.p3() && !this.T.r3()) {
            if (!this.T.R3()) {
                O0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> e3 = this.T.e3();
            if (!e3.isEmpty()) {
                vj7 vj7Var = this.S0;
                if (vj7Var != null) {
                    vj7Var.f(false);
                    this.S0 = null;
                }
                vj7 vj7Var2 = new vj7(getParentActivity(), getResourceProvider());
                this.S0 = vj7Var2;
                vj7Var2.setOnDismissListener(new ar8(this, (byte) 5));
                long a = this.N.a();
                vh7 vh7Var = this.N.K5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = kq7.w1(this.currentAccount).C1(a);
                tL_message.from_id = kq7.w1(this.currentAccount).C1(mfe.h(this.currentAccount).e());
                tL_message.flags2 |= 8192;
                r7c r7cVar = new r7c();
                tL_message.rich_message = r7cVar;
                r7cVar.blocks = e3;
                r7cVar.photos = this.T.G2();
                tL_message.rich_message.documents = this.T.D2();
                if (vh7Var != null && !vh7Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = vh7Var.i1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                vh7 vh7Var2 = new vh7(this.currentAccount, tL_message, false, false);
                if (vh7Var != null && !vh7Var.p) {
                    vh7Var2.C = vh7Var;
                }
                vh7Var2.B0 = true;
                vh7Var2.c3 = Boolean.TRUE;
                vh7Var2.o0(null);
                vh7Var2.w1 = true;
                this.S0.r(qz6.s(vh7Var2));
                this.C0.setScaleX(1.0f);
                this.C0.setScaleY(1.0f);
                z12 s = this.S0.s(this.C0, true, new kx9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new dy9(ord.Z(an.M(22.0f), getThemedColor(ord.xi))));
                    vj7 vj7Var3 = this.S0;
                    int M = an.M(44.0f);
                    vj7Var3.s0 = true;
                    vj7Var3.b0 = M;
                }
                y66 K = y66.K(this, this.C0);
                boolean D = zfe.D(this.N.j());
                if (this.N.T4()) {
                    if (D) {
                        i = 2131745070;
                    } else {
                        i = 2131745421;
                    }
                    K.b(2131232092, qo6.M0(i, null), new hv(this, a, (byte) 29), false);
                    if (!D && a > 0) {
                        K.b(2131232279, qo6.M0(2131745142, null), new lx9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(2131231518, qo6.M0(2131745139, null), new lx9(this, (byte) 6), false);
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
        uz9 uz9Var = this.T;
        uz9Var.n4 = uz9Var.V2();
        t42 t42Var = new t42(getParentActivity(), this, false, false, true, getResourceProvider());
        t42Var.g3 = new ux9(this, t42Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.D0();
        t42Var.X0(1, true);
        t42Var.Z(i);
        t42Var.y4 = new tx9(this, t42Var);
        t42Var.c1 = new tx9(this, t42Var);
        t42Var.b1 = new vx9(this, t42Var);
        t42Var.v0();
        if (i2 != 0) {
            t42Var.I0(i2);
        }
        t42Var.u(true, false);
        t42Var.show();
    }

    public ey9(Editable editable) {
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
        this.Q0 = new lx9(this, (byte) 0);
        this.a = editable;
    }

    public ey9(String str) {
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
        this.Q0 = new lx9(this, (byte) 0);
        this.f = str;
    }
}
