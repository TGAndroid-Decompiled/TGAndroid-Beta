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
public final class tw9 extends e implements r18 {
    public ei9 A0;
    public y56 B0;
    public ln3 C0;
    public igc D0;
    public i84 E0;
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
    public fw9 L0;
    public float M;
    public int M0;
    public zw1 N;
    public boolean N0;
    public Runnable O;
    public int O0;
    public Runnable P;
    public boolean P0;
    public boolean Q;
    public final Runnable Q0;
    public final ArrayList R;
    public gw9 R0;
    public nw9 S;
    public ui7 S0;
    public ky9 T;
    public ValueAnimator T0;
    public View U;
    public float U0;
    public View V;
    public yv9 V0;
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
    public final TL_iv.RichMessage b;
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
    public r12 f0;
    public ImageView g0;
    public CharSequence h;
    public jg4 h0;
    public LinearLayout i0;
    public final ArrayList j0;
    public ImageView k0;
    public y6c l0;
    public LinearLayout m0;
    public CharSequence n;
    public ow9 n0;
    public int o0;
    public final ArrayList p0;
    public LinearLayout q0;
    public ug7 r;
    public LinearLayout r0;
    public dd2 s;
    public LinearLayout s0;
    public pw9 t0;
    public pw9 u0;
    public pw9 v0;
    public ot1 w;
    public pw9 w0;
    public final Rect x;
    public pw9 x0;
    public hn0 y;
    public pw9 y0;
    public FrameLayout z0;

    public tw9(Editable editable) {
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
        this.Q0 = new bw9(this, (byte) 0);
        this.a = editable;
    }

    public static String k0(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 7) {
                        if (i != 9) {
                            return null;
                        }
                        return on6.M0(2131754864, null);
                    }
                    return on6.M0(2131754859, null);
                }
                return on6.M0(2131754850, null);
            }
            return on6.M0(2131754855, null);
        }
        return on6.M0(2131754849, null);
    }

    public static String m0(int i) {
        if (i == 1) {
            return on6.M0(2131753658, null);
        }
        if (i == 2) {
            return on6.M0(2131748772, null);
        }
        if (i == 16) {
            return on6.M0(2131743411, null);
        }
        if (i == 8) {
            return on6.M0(2131743957, null);
        }
        if (i == 256) {
            return on6.M0(2131744786, null);
        }
        if (i == 4) {
            return on6.M0(2131748025, null);
        }
        if (i == 65536) {
            return on6.M0(2131748988, null);
        }
        if (i == 16384) {
            return on6.M0(2131743945, null);
        }
        if (i != 32768) {
            return null;
        }
        return on6.M0(2131743847, null);
    }

    public static void y0(f6c f6cVar, Context context, Runnable runnable, Runnable runnable2) {
        jz0 i = le9.i(1, f6cVar, context, false);
        LinearLayout k = le9.k(context, 1);
        i.Q = k;
        ImageView l = nk4.l(context, 2131231611);
        l.setScaleType(ImageView.ScaleType.CENTER);
        int M = cm.M(80.0f);
        int i2 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.u0(i2, f6cVar));
        i7c M2 = m7c.M(i2);
        l.setBackground(H);
        m7c.j(l, H, M2, null, f6cVar);
        k.addView(l, zdf.t(80, 80, 1, 0, 18, 0, 0));
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131754026, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        int i3 = j6c.A6;
        m7c.X(textView, i3, f6cVar);
        TextView m = wz8.m(k, textView, zdf.t(-1, -2, 49, 25, 16, 25, 0), context);
        m.setText(cm.V2(on6.M0(2131754027, null)));
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m7c.X(m, i3, f6cVar);
        k.addView(m, zdf.t(-1, -2, 49, 25, 11, 25, 0));
        f71 f = cyb.f(24, f6cVar, context, true);
        f.setText(on6.M0(2131754028, null));
        k.addView(f, zdf.t(-1, 48, 49, 14, 31, 14, 0));
        f71 f2 = cyb.f(24, f6cVar, context, false);
        f2.setText(on6.M0(2131754029, null));
        k.addView(f2, zdf.t(-1, 48, 49, 14, 2, 14, 6));
        i.show();
        f.setOnClickListener(new cw9(i, runnable2, (byte) 0));
        f2.setOnClickListener(new cw9(i, runnable, (byte) 1));
    }

    public final boolean A0() {
        TL_iv.RichMessage l2;
        Runnable runnable;
        if (this.N == null || this.r != null || !this.T.t2()) {
            return false;
        }
        if (this.Q) {
            l2 = null;
        } else {
            l2 = this.T.l2();
        }
        if (l2 == null && (runnable = this.P) != null) {
            runnable.run();
        }
        ot1 ot1Var = this.N.d0;
        if (l2 != null && !this.Q) {
            ky9 ky9Var = this.T;
            if (ky9Var.n3() && !pz9.d(ky9Var.x3, ky9Var.y3) && ot1Var != null) {
                SpannableStringBuilder g = pz9.g(this.T.x3);
                zw1 zw1Var = ot1Var.H3;
                if (ot1Var.I0 == null) {
                    return true;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g);
                m14.m(spannableStringBuilder, ot1Var.I0.getPaint().getFontMetricsInt(), false, null, 0);
                cn[] cnVarArr = (cn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cn.class);
                if (cnVarArr != null) {
                    for (cn cnVar : cnVarArr) {
                        cnVar.applyFontMetrics(ot1Var.I0.getPaint().getFontMetricsInt(), rm.f());
                    }
                }
                rh9.c(spannableStringBuilder);
                if (zw1Var != null) {
                    CharSequence[] charSequenceArr = {new SpannableStringBuilder(spannableStringBuilder)};
                    l47.d0(ot1Var.U).U1(zw1Var.a(), zw1Var.T5(zw1Var.I5), charSequenceArr[0], l47.d0(ot1Var.U).Y(charSequenceArr, true, false), null, null, null, 0L, false, false, null);
                }
                ot1Var.setRichDraftPreview(null);
                if (ot1Var.I0.getText() != null) {
                    ot1Var.I0.getText().clear();
                }
                ot1Var.setFieldText(spannableStringBuilder);
                return true;
            }
        }
        l47 mediaDataController = getMediaDataController();
        long a = this.N.a();
        zw1 zw1Var2 = this.N;
        mediaDataController.U1(a, zw1Var2.T5(zw1Var2.I5), "", null, null, null, null, 0L, false, false, l2);
        TL_iv.RichMessage richMessage = l2;
        if (ot1Var == null) {
            return true;
        }
        ot1Var.setRichDraftPreview(richMessage);
        return true;
    }

    public final yv9 B0() {
        yv9 focusedEditTextOrNull = this.T.getFocusedEditTextOrNull();
        if (focusedEditTextOrNull != null) {
            this.V0 = focusedEditTextOrNull;
            this.W0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
            return focusedEditTextOrNull;
        }
        yv9 yv9Var = this.V0;
        if (yv9Var != null) {
            return yv9Var;
        }
        return this.T.S2();
    }

    public final int C0(yv9 yv9Var) {
        if (yv9Var == this.V0 && this.T.getFocusedEditTextOrNull() != yv9Var) {
            return Math.min(this.W0, yv9Var.length());
        }
        return Math.max(0, yv9Var.getSelectionEnd());
    }

    public final void D0() {
        if (q0()) {
            Activity parentActivity = getParentActivity();
            ky9 ky9Var = this.T;
            Objects.requireNonNull(ky9Var);
            y0(getResourceProvider(), parentActivity, new la2(ky9Var, (byte) 0), new bw9(this, (byte) 4));
        } else if (p0()) {
            ek.I(getParentActivity(), this.N.a(), new pf9(this, (byte) 4), getResourceProvider());
        } else {
            E0(0, 0, true);
        }
    }

    public final void E0(final int i, final int i2, final boolean z) {
        ot1 ot1Var;
        c12 c12Var;
        if (q0()) {
            Activity parentActivity = getParentActivity();
            ky9 ky9Var = this.T;
            Objects.requireNonNull(ky9Var);
            y0(getResourceProvider(), parentActivity, new la2(ky9Var, (byte) 0), new bw9(this, (byte) 4));
        } else if (this.N != null && this.T.n3() && !this.T.p3()) {
            if (!this.T.P3()) {
                O0();
            } else if (!ep7.s1(this.currentAccount).E4()) {
                ot1 ot1Var2 = this.N.d0;
                if (ot1Var2 != null) {
                    this.Q = true;
                    Runnable runnable = this.O;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ot1Var2.F1(pz9.g(this.T.x3), z, i, i2);
                    finishFragment();
                }
            } else {
                this.Q = true;
                final ArrayList c3 = this.T.c3();
                if (c3.isEmpty()) {
                    return;
                }
                final ArrayList E2 = this.T.E2();
                final ArrayList B2 = this.T.B2();
                final ArrayList a = oz9.a(this.currentAccount, c3);
                final long a2 = this.N.a();
                zw1 zw1Var = this.N;
                final ug7 ug7Var = zw1Var.I5;
                final ug7 ug7Var2 = zw1Var.p4;
                final ow1 ow1Var = zw1Var.G5;
                final long p7 = zw1Var.p7();
                final yla d7 = this.N.d7();
                final ug7 ug7Var3 = this.r;
                ?? r0 = new Runnable() {
                    @Override
                    public final void run() {
                        tw9.this.t0(ug7Var3, c3, E2, B2, a, a2, ug7Var, ug7Var2, ow1Var, z, i, i2, d7, p7);
                    }
                };
                Runnable runnable2 = this.O;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (ug7Var3 == null && (ot1Var = this.N.d0) != null && (c12Var = ot1Var.R3) != null) {
                    c12Var.o(null, z, i, i2, 0L);
                }
                if (i != 0 && ug7Var3 == null) {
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
            pw9 pw9Var = (pw9) obj;
            if (((Integer) pw9Var.getTag()).intValue() == 1) {
                pw9Var.setEnabled(z);
            }
        }
    }

    public final void G0(boolean z, boolean z2) {
        pw9 pw9Var = this.u0;
        if (pw9Var != null) {
            pw9Var.setEnabled(z);
        }
        pw9 pw9Var2 = this.v0;
        if (pw9Var2 != null) {
            pw9Var2.setEnabled(z2);
        }
        pw9 pw9Var3 = this.w0;
        if (pw9Var3 != null) {
            pw9Var3.setEnabled(z);
        }
        pw9 pw9Var4 = this.x0;
        if (pw9Var4 != null) {
            pw9Var4.setEnabled(z);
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
            ei9 ei9Var = this.A0;
            if (z2) {
                ei9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(i83.h).start();
            } else {
                ei9Var.animate().cancel();
                this.A0.setScaleX(f);
                this.A0.setScaleY(f);
            }
            ei9 ei9Var2 = this.A0;
            if (z) {
                i = j6c.k7;
            } else {
                i = j6c.A6;
            }
            m7c.s(ei9Var2, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
            bi9 animatedDrawable = this.A0.getAnimatedDrawable();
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
        dd2 dd2Var = this.s;
        int[] iArr = this.J;
        dd2Var.getLocationInWindow(iArr);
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
        iArr4[0] = (int) (iArr4[0] - (this.w.I0.getX() - cm.M(16.0f)));
    }

    public final void J0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw9.J0():void");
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
                M3 = cm.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).withEndAction(new bw9(this, (byte) 1)).start();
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
                M4 = cm.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(i83Var).withEndAction(new bw9(this, (byte) 2)).start();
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(i83Var).withEndAction(new bw9(this, (byte) 3)).start();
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
            M = cm.M(30.0f);
        }
        linearLayout5.setTranslationY(M);
        y6c y6cVar = this.l0;
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        y6cVar.setVisibility(i3);
        y6c y6cVar2 = this.l0;
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        y6cVar2.setAlpha(f4);
        y6c y6cVar3 = this.l0;
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        y6cVar3.setScaleX(f5);
        y6c y6cVar4 = this.l0;
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        y6cVar4.setScaleY(f6);
        y6c y6cVar5 = this.l0;
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = cm.M(30.0f);
        }
        y6cVar5.setTranslationY(M2);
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
        yv9 yv9Var;
        int max3;
        boolean z8;
        boolean z9;
        k4c textSelectionHelper = this.T.getTextSelectionHelper();
        ArrayList arrayList = this.p0;
        if (!arrayList.isEmpty() && textSelectionHelper != null && textSelectionHelper.w()) {
            pw9 pw9Var = this.y0;
            boolean z10 = false;
            if (pw9Var != null) {
                ky9 ky9Var = this.T;
                int[] K4 = ky9Var.K4();
                if (K4 != null && ky9Var.K3(K4[0], K4[1])) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                pw9Var.setSelected(z9);
            }
            boolean O3 = this.T.O3();
            ky9 ky9Var2 = this.T;
            if (O3) {
                k4c textSelectionHelper2 = ky9Var2.getTextSelectionHelper();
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
                    pw9 pw9Var2 = (pw9) obj;
                    pw9Var2.setSelected(this.T.N3(((Integer) pw9Var2.getTag()).intValue(), i, i2, i4, i3, i5));
                }
                if (i2 == i3) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    yv9Var = this.T.X4(i, i2);
                } else {
                    yv9Var = null;
                }
                int max4 = Math.max(0, Math.min(i4, i5));
                if (yv9Var == null) {
                    max3 = 0;
                } else {
                    max3 = Math.max(0, Math.min(Math.max(i4, i5), yv9Var.length()));
                }
                pw9 pw9Var3 = this.u0;
                if (pw9Var3 != null) {
                    if (yv9Var != null && max4 < max3 && i2a.h(yv9Var.getText(), max4, max3)) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    pw9Var3.setSelected(z8);
                }
                pw9 pw9Var4 = this.w0;
                if (pw9Var4 != null) {
                    if (yv9Var != null && max4 < max3 && i2a.g(yv9Var.getText(), max4, max3)) {
                        z10 = true;
                    }
                    pw9Var4.setSelected(z10);
                }
                F0(true);
                G0(z7, this.T.n2());
            } else if (ky9Var2.z3()) {
                k4c textSelectionHelper3 = this.T.getTextSelectionHelper();
                yv9 v2 = this.T.v2(textSelectionHelper3.p0);
                int i7 = textSelectionHelper3.r0;
                int i8 = textSelectionHelper3.u0;
                if (v2 == null) {
                    max2 = 0;
                    max = 0;
                } else {
                    max = Math.max(0, Math.min(Math.min(i7, i8), v2.length()));
                    max2 = Math.max(0, Math.min(Math.max(i7, i8), v2.length()));
                }
                int size2 = arrayList.size();
                int i9 = 0;
                while (i9 < size2) {
                    Object obj2 = arrayList.get(i9);
                    i9++;
                    pw9 pw9Var5 = (pw9) obj2;
                    int intValue = ((Integer) pw9Var5.getTag()).intValue();
                    if (v2 != null && max < max2 && (v2.c(max, max2) & intValue) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    pw9Var5.setSelected(z6);
                }
                pw9 pw9Var6 = this.u0;
                if (pw9Var6 != null) {
                    if (v2 != null && max < max2 && i2a.h(v2.getText(), max, max2)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    pw9Var6.setSelected(z5);
                }
                pw9 pw9Var7 = this.w0;
                if (pw9Var7 != null) {
                    if (v2 != null && max < max2 && i2a.g(v2.getText(), max, max2)) {
                        z10 = true;
                    }
                    pw9Var7.setSelected(z10);
                }
                F0(true);
                G0(true, this.T.n2());
            } else {
                int i10 = textSelectionHelper.p0;
                int i11 = textSelectionHelper.s0;
                int i12 = textSelectionHelper.r0;
                int i13 = textSelectionHelper.u0;
                if (i10 >= 0 && i11 >= 0 && i11 >= i10 && i11 < this.T.B4.size()) {
                    z = true;
                } else {
                    z = false;
                }
                int size3 = arrayList.size();
                int i14 = 0;
                while (i14 < size3) {
                    int i15 = i14 + 1;
                    pw9 pw9Var8 = (pw9) arrayList.get(i14);
                    int intValue2 = ((Integer) pw9Var8.getTag()).intValue();
                    if (z && this.T.M3(intValue2, i10, i12, i11, i13)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    pw9Var8.setSelected(z4);
                    i14 = i15;
                }
                F0(!this.T.L3());
                pw9 pw9Var9 = this.u0;
                if (pw9Var9 != null) {
                    if (z) {
                        Editable Q4 = this.T.Q4(i10, i12, i11, i13);
                        if (Q4 == null) {
                            h = false;
                        } else {
                            h = i2a.h(Q4, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (h) {
                            z3 = true;
                            pw9Var9.setSelected(z3);
                        }
                    }
                    z3 = false;
                    pw9Var9.setSelected(z3);
                }
                pw9 pw9Var10 = this.w0;
                if (pw9Var10 != null) {
                    if (z) {
                        Editable Q42 = this.T.Q4(i10, i12, i11, i13);
                        if (Q42 == null) {
                            g = false;
                        } else {
                            g = i2a.g(Q42, Math.max(0, Math.min(i12, i13)), Math.max(i12, i13));
                        }
                        if (g) {
                            z2 = true;
                            pw9Var10.setSelected(z2);
                        }
                    }
                    z2 = false;
                    pw9Var10.setSelected(z2);
                }
                if (z && i10 == i11) {
                    z10 = true;
                }
                G0(z10, this.T.n2());
            }
        }
    }

    public final void M0() {
        boolean z;
        float f;
        boolean t2 = this.T.t2();
        xw9 xw9Var = this.T.V3;
        if (xw9Var != null && !xw9Var.c.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ImageView imageView = this.Z;
        float f2 = 0.35f;
        if (imageView != null) {
            imageView.setEnabled(t2);
            ImageView imageView2 = this.Z;
            if (t2) {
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
        if (!ep7.s1(this.currentAccount).E4() && !ztc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pw9) obj).setPremiumLocked(z);
        }
    }

    public final void O0() {
        float f;
        if (this.C0 == null) {
            return;
        }
        boolean P3 = this.T.P3();
        this.C0.setEnabled(P3);
        ViewPropertyAnimator animate = this.C0.animate();
        if (P3) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        wz8.t(animate, f, 150L);
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setCastShadows(false);
        this.actionBar.setAddToContainer(false);
        ArrayList arrayList = this.R;
        arrayList.clear();
        this.S = new nw9(this, context);
        setHasOwnBackground(true);
        this.S.setFocusable(true);
        this.S.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            this.S.setDefaultFocusHighlightEnabled(false);
        }
        this.I0 = ep7.d1().getInt("kbd_height", cm.M(200.0f));
        this.J0 = ep7.d1().getInt("kbd_height_land3", cm.M(200.0f));
        ?? obj = new Object();
        this.L0 = obj;
        this.S.r.add(obj);
        ky9 ky9Var = new ky9(context, this.currentAccount, getResourceProvider(), new kf8(this, (byte) 16));
        this.T = ky9Var;
        ky9Var.setFileRefParentObject(this.r);
        this.S.addView(this.T, zdf.e(-1, -1, 119));
        this.S.addView(this.T.getOverlayView(), zdf.c(-1.0f, -1));
        TL_iv.RichMessage richMessage = this.b;
        if (richMessage != null) {
            ky9 ky9Var2 = this.T;
            ArrayList arrayList2 = ky9Var2.x3;
            ky9Var2.w3 = richMessage;
            ky9.Z2(arrayList2, richMessage.blocks, ky9Var2.y3);
            ky9Var2.Z3();
            for (int i = 0; i < arrayList2.size(); i++) {
                ky9Var2.D4((mm0) arrayList2.get(i));
            }
            ky9Var2.k3.O(false);
        } else {
            String str = this.f;
            if (str != null) {
                ky9 ky9Var3 = this.T;
                CharSequence charSequence = this.h;
                CharSequence charSequence2 = this.n;
                HashMap hashMap = ky9Var3.y3;
                ArrayList arrayList3 = ky9Var3.x3;
                if (!TextUtils.isEmpty(charSequence)) {
                    ky9.Z2(arrayList3, pz9.b(charSequence), hashMap);
                }
                arrayList3.addAll(ky9Var3.E4(ry9.z(str, hashMap)));
                if (!TextUtils.isEmpty(charSequence2)) {
                    ky9.Z2(arrayList3, pz9.b(charSequence2), hashMap);
                }
                ky9Var3.Z3();
                ky9Var3.k3.O(false);
            } else {
                Editable editable = this.a;
                if (editable != null) {
                    this.T.setInitialText(editable);
                }
            }
        }
        xw9 xw9Var = this.T.V3;
        if (xw9Var != null) {
            xw9Var.j();
        }
        View view = new View(context);
        this.U = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i2 = j6c.X5;
        view.setBackground(new GradientDrawable(orientation, new int[]{getThemedColor(i2), j6c.p1(0.0f, getThemedColor(i2))}));
        this.S.addView(this.U, zdf.e(-1, 68, 55));
        View view2 = new View(context);
        this.V = view2;
        view2.setBackground(new GradientDrawable(orientation, new int[]{j6c.p1(0.0f, getThemedColor(i2)), getThemedColor(i2)}));
        this.S.addView(this.V, zdf.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClipChildren(false);
        this.W.setClipToPadding(false);
        this.S.addView(this.W, zdf.e(-1, 68, 55));
        ImageView imageView = new ImageView(context);
        this.X = imageView;
        imageView.setImageResource(2131231248);
        ImageView imageView2 = this.X;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.X;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = j6c.c6;
        imageView3.setBackground(new sw9(j6c.W(themedColor, j6c.s(themedColor2, getThemedColor(i3)), cm.M(22.0f), cm.M(22.0f))));
        ImageView imageView4 = this.X;
        int i4 = j6c.A6;
        f6c resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(imageView4, i4, resourceProvider, mode);
        nkf.a(this.X);
        this.X.setContentDescription(on6.M0(2131754874, null));
        this.X.setOnClickListener(new aw9(this, (byte) 2));
        this.W.addView(this.X, zdf.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(0);
        this.Y.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(i2))));
        this.W.addView(this.Y, zdf.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView5 = new ImageView(context);
        this.Z = imageView5;
        imageView5.setImageResource(2131231607);
        this.Z.setScaleType(scaleType);
        m7c.R(this.Z, j6c.c0(getThemedColor(i3), 1, -1), null, m7c.M(i3), getResourceProvider());
        m7c.s(this.Z, i4, getResourceProvider(), mode);
        nkf.a(this.Z);
        this.Z.setContentDescription(on6.M0(2131743409, null));
        this.Z.setOnClickListener(new aw9(this, (byte) 3));
        this.Y.addView(this.Z, zdf.r(41, 41, 16));
        ImageView imageView6 = new ImageView(context);
        this.a0 = imageView6;
        imageView6.setImageResource(2131231590);
        this.a0.setScaleType(scaleType);
        m7c.R(this.a0, j6c.c0(getThemedColor(i3), 1, -1), null, m7c.M(i3), getResourceProvider());
        m7c.s(this.a0, i4, getResourceProvider(), mode);
        nkf.a(this.a0);
        this.a0.setContentDescription(on6.M0(2131745948, null));
        this.a0.setOnClickListener(new aw9(this, (byte) 4));
        this.Y.addView(this.a0, zdf.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.c0 = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.c0.setClipToPadding(false);
        this.S.addView(this.c0, zdf.e(-1, 160, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.d0 = frameLayout3;
        frameLayout3.setClipChildren(false);
        this.d0.setClipToPadding(false);
        this.c0.addView(this.d0, zdf.e(-1, 160, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e0 = linearLayout2;
        linearLayout2.setClipToPadding(false);
        this.e0.setClipChildren(false);
        this.e0.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        this.d0.addView(this.e0, zdf.e(-1, 60, 87));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.b0 = frameLayout4;
        this.d0.addView(frameLayout4, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        ImageView imageView7 = new ImageView(context);
        this.g0 = imageView7;
        imageView7.setImageDrawable(new sc(context));
        this.g0.setScaleType(scaleType);
        m7c.s(this.g0, i4, getResourceProvider(), mode);
        this.g0.setBackground(new sw9(j6c.W(getThemedColor(i2), j6c.s(getThemedColor(i2), getThemedColor(i3)), cm.M(22.0f), cm.M(22.0f))));
        this.e0.addView(this.g0, zdf.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        nkf.a(this.g0);
        this.g0.setContentDescription(on6.M0(2131755003, null));
        this.g0.setOnClickListener(new aw9(this, (byte) 5));
        FrameLayout frameLayout5 = new FrameLayout(context);
        frameLayout5.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        FrameLayout frameLayout6 = new FrameLayout(context);
        frameLayout6.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(i2))));
        frameLayout5.addView(frameLayout6, zdf.e(-2, 44, 81));
        jg4 jg4Var = new jg4(context, (byte) 1);
        this.h0 = jg4Var;
        jg4Var.setClipToOutline(true);
        this.h0.setOutlineProvider(new tj((byte) 11));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.i0 = linearLayout3;
        linearLayout3.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        this.i0.setOrientation(0);
        this.h0.addView(this.i0);
        frameLayout6.addView(this.h0, zdf.c(-1.0f, -1));
        r12 r12Var = new r12(context, 24);
        this.f0 = r12Var;
        r12Var.setPadding(cm.M(7.0f), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
        m7c.s(this.f0, i4, getResourceProvider(), mode);
        m7c.R(this.f0, j6c.W(getThemedColor(i2), getThemedColor(i3), cm.M(20.0f), cm.M(20.0f)), m7c.M(i2), m7c.M(i3), getResourceProvider());
        this.f0.j(p12.e, false);
        this.i0.addView(this.f0, zdf.r(38, 38, 16));
        nkf.a(this.f0);
        this.f0.setContentDescription(on6.M0(2131754880, null));
        this.f0.setOnClickListener(new aw9(this, (byte) 6));
        g0(2131231604, 1, false).setOnClickListener(new g59(this, context, (byte) 8));
        g0(2131231576, 2, true).setOnClickListener(new aw9(this, (byte) 7));
        g0(2131231593, 4, true).setOnClickListener(new aw9(this, (byte) 8));
        g0(2131231578, 7, true).setOnClickListener(new aw9(this, (byte) 9));
        ImageView imageView8 = new ImageView(context);
        this.k0 = imageView8;
        imageView8.setImageResource(2131232519);
        this.k0.setScaleType(scaleType);
        m7c.s(this.k0, i4, getResourceProvider(), mode);
        m7c.R(this.k0, j6c.W(getThemedColor(i2), getThemedColor(i3), cm.M(20.0f), cm.M(20.0f)), m7c.M(i2), m7c.M(i3), getResourceProvider());
        this.i0.addView(this.k0, zdf.t(38, 38, 16, 2, 0, 0, 0));
        nkf.a(this.k0);
        this.k0.setContentDescription(on6.M0(2131754917, null));
        this.k0.setOnClickListener(new aw9(this, (byte) 11));
        this.e0.addView(frameLayout5, zdf.l(1.0f, 0, 44));
        y6c y6cVar = new y6c((byte) 13, context, this);
        this.l0 = y6cVar;
        y6cVar.setOrientation(0);
        this.l0.setClipToPadding(false);
        this.l0.setClipChildren(false);
        this.l0.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        this.c0.addView(this.l0, zdf.e(-2, 60, 81));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.z0 = frameLayout7;
        frameLayout7.setClipChildren(false);
        this.z0.setClipToPadding(false);
        this.z0.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        this.c0.addView(this.z0, zdf.e(80, 60, 81));
        ?? imageView9 = new ImageView(context);
        this.A0 = imageView9;
        imageView9.f(2131624058, cm.M(16.0f), cm.M(16.0f), null);
        bi9 animatedDrawable = this.A0.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        this.A0.setScaleType(scaleType);
        m7c.s(this.A0, i4, getResourceProvider(), mode);
        this.A0.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(i2))));
        this.z0.addView(this.A0, zdf.e(-1, -1, 119));
        FrameLayout frameLayout8 = new FrameLayout(context);
        frameLayout8.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(frameLayout8, zdf.c(44.0f, -2));
        ow9 ow9Var = new ow9(this, context);
        this.n0 = ow9Var;
        ow9Var.setHorizontalScrollBarEnabled(false);
        this.n0.setClipToOutline(true);
        this.n0.setOutlineProvider(new tj((byte) 12));
        frameLayout8.addView(this.n0, zdf.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.m0 = linearLayout4;
        linearLayout4.setOrientation(0);
        this.m0.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        this.n0.addView(this.m0, new FrameLayout.LayoutParams(-2, -1));
        h0(context, 2131231207, 1, false);
        h0(context, 2131231209, 2, false);
        h0(context, 2131231215, 16, false);
        h0(context, 2131231214, 8, false);
        h0(context, 2131231213, 256, false);
        h0(context, 2131231560, 4, false);
        h0(context, 2131231210, 65536, true);
        h0(context, 2131231591, 16384, true);
        h0(context, 2131231592, 32768, true);
        pw9 pw9Var = new pw9(2131231589, getResourceProvider(), context);
        this.y0 = pw9Var;
        pw9Var.setContentDescription(on6.M0(2131746046, null));
        this.y0.setOnClickListener(new aw9(this, (byte) 12));
        LinearLayout linearLayout5 = this.m0;
        linearLayout5.addView(this.y0, zdf.t(38, 38, 16, linearLayout5.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        pw9 pw9Var2 = new pw9(2131231557, getResourceProvider(), context);
        this.v0 = pw9Var2;
        pw9Var2.setContentDescription(on6.M0(2131745614, null));
        this.v0.setOnClickListener(new aw9(this, (byte) 13));
        LinearLayout linearLayout6 = this.m0;
        linearLayout6.addView(this.v0, zdf.t(38, 38, 16, linearLayout6.getChildCount() > 0 ? 2 : 0, 0, 0, 0));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.r0 = linearLayout7;
        linearLayout7.setOrientation(0);
        this.r0.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        this.r0.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.r0, zdf.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        pw9 pw9Var3 = new pw9(2131231757, getResourceProvider(), context);
        this.u0 = pw9Var3;
        pw9Var3.setContentDescription(on6.M0(2131751703, null));
        this.u0.setOnClickListener(new aw9(this, (byte) 14));
        this.r0.addView(this.u0, zdf.r(38, 38, 16));
        pw9 pw9Var4 = new pw9(2131232091, getResourceProvider(), context);
        this.w0 = pw9Var4;
        pw9Var4.setContentDescription(on6.M0(2131754857, null));
        this.w0.setOnClickListener(new aw9(this, (byte) 15));
        this.r0.addView(this.w0, zdf.r(38, 38, 16));
        LinearLayout linearLayout8 = new LinearLayout(context);
        this.s0 = linearLayout8;
        linearLayout8.setOrientation(0);
        this.s0.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        this.s0.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.s0, zdf.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        pw9 pw9Var5 = new pw9(2131231578, getResourceProvider(), context);
        this.x0 = pw9Var5;
        pw9Var5.d();
        arrayList.add(this.x0);
        this.x0.setContentDescription(on6.M0(2131754859, null));
        this.x0.setOnClickListener(new aw9(this, (byte) 16));
        this.s0.addView(this.x0, zdf.r(38, 38, 16));
        LinearLayout linearLayout9 = new LinearLayout(context);
        this.q0 = linearLayout9;
        linearLayout9.setOrientation(0);
        this.q0.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        this.q0.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(i2))));
        this.l0.addView(this.q0, 0, zdf.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        pw9 pw9Var6 = new pw9(0, getResourceProvider(), context);
        this.t0 = pw9Var6;
        pw9Var6.setImageDrawable(new sc(context));
        this.t0.setContentDescription(on6.M0(2131755003, null));
        this.t0.setOnClickListener(new aw9(this, (byte) 0));
        this.q0.addView(this.t0, zdf.r(38, 38, 16));
        ln3 ln3Var = new ln3(this, context, this.r != null ? 2131231510 : p0() ? 2131231520 : 2131232724, getResourceProvider());
        this.C0 = ln3Var;
        ln3Var.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(j6c.Je))));
        nkf.a(this.C0);
        this.e0.addView(this.C0, zdf.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        this.C0.setContentDescription(on6.M0(2131745238, null));
        this.C0.setOnClickListener(new aw9(this, (byte) 1));
        this.C0.setOnLongClickListener(new au(this, (byte) 14));
        ln3 ln3Var2 = this.C0;
        if (ln3Var2 != null) {
            ln3Var2.setLocked(q0());
        }
        this.S.setPadding(0, cm.m, 0, 0);
        l0();
        K0(0, false);
        M0();
        this.S.getViewTreeObserver().addOnGlobalFocusChangeListener(new na2(this, (byte) 2));
        N0();
        if (this.e) {
            this.T.F2();
            this.e = false;
        }
        nw9 nw9Var = this.S;
        this.fragmentView = nw9Var;
        return nw9Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.k5) {
            ln3 ln3Var = this.C0;
            if (ln3Var != null) {
                ln3Var.setLocked(q0());
            }
            N0();
        }
    }

    public final pw9 g0(int i, int i2, boolean z) {
        int i3;
        pw9 pw9Var = new pw9(i, getResourceProvider(), this.i0.getContext());
        if (z) {
            pw9Var.d();
            this.R.add(pw9Var);
        }
        pw9Var.setTag(Integer.valueOf(i2));
        pw9Var.setContentDescription(k0(i2));
        this.j0.add(pw9Var);
        LinearLayout linearLayout = this.i0;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(pw9Var, zdf.t(38, 38, 16, i3, 0, 0, 0));
        return pw9Var;
    }

    public final void h0(Context context, int i, int i2, boolean z) {
        int i3;
        pw9 pw9Var = new pw9(i, getResourceProvider(), context);
        if (z) {
            pw9Var.d();
            this.R.add(pw9Var);
        }
        pw9Var.setTag(Integer.valueOf(i2));
        pw9Var.setContentDescription(m0(i2));
        pw9Var.setOnClickListener(new v0(this, i2, (byte) 24));
        this.p0.add(pw9Var);
        LinearLayout linearLayout = this.m0;
        if (linearLayout.getChildCount() > 0) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        linearLayout.addView(pw9Var, zdf.t(38, 38, 16, i3, 0, 0, 0));
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        return false;
    }

    public final void i0(boolean z) {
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
        ofFloat.addUpdateListener(new dw9(this, (byte) 1));
        this.T0.setInterpolator(i83.h);
        this.T0.setDuration(250L);
        this.T0.start();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ky9 ky9Var = this.T;
        if (ky9Var != null && ky9Var.z3.w()) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void j0() {
        FrameLayout.LayoutParams layoutParams;
        int max;
        i84 i84Var = this.E0;
        if (i84Var != null && (layoutParams = (FrameLayout.LayoutParams) i84Var.getLayoutParams()) != null) {
            int n0 = n0();
            nw9 nw9Var = this.S;
            if (nw9Var == null) {
                max = n0();
            } else {
                max = Math.max(n0(), ((nw9Var.getMeasuredHeight() - this.S.getPaddingTop()) - cm.M(240.0f)) - this.X0);
            }
            int round = Math.round(((max - n0) * this.U0) + n0);
            if (layoutParams.height != round) {
                layoutParams.height = round;
                this.E0.setLayoutParams(layoutParams);
            }
        }
    }

    public final void l0() {
        FrameLayout.LayoutParams layoutParams;
        i84 i84Var = this.E0;
        if (i84Var != null && (layoutParams = (FrameLayout.LayoutParams) i84Var.getLayoutParams()) != null) {
            int i = layoutParams.bottomMargin;
            int i2 = this.X0;
            if (i != i2) {
                layoutParams.bottomMargin = i2;
                this.E0.setLayoutParams(layoutParams);
            }
        }
        j0();
        int max = Math.max(Math.max(this.H0, this.X0), this.Y0);
        this.T.setPadding(0, cm.M(60.0f), 0, cm.M(110.0f) + max);
        ky9 ky9Var = this.T;
        int i3 = this.X0;
        int i4 = this.Y0;
        int i5 = this.H0;
        ky9Var.a4 = i3;
        ky9Var.b4 = i4;
        ky9Var.c4 = i5;
        int i6 = -max;
        this.c0.setTranslationY(i6);
        this.V.setTranslationY(i6 + this.X0);
    }

    public final int n0() {
        int i;
        Point point = cm.q;
        if (point.x > point.y) {
            i = this.J0;
        } else {
            i = this.I0;
        }
        if (i <= 0) {
            return cm.M(200.0f);
        }
        return i;
    }

    public final void o0(boolean z) {
        if (this.G0) {
            this.G0 = false;
            i84 i84Var = this.E0;
            if (i84Var != null) {
                i84Var.r(false);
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
        i84 i84Var2 = this.E0;
        if (i84Var2 != null) {
            i84Var2.setTranslationY(0.0f);
            this.E0.setVisibility(8);
        }
        if (this.F0 || this.H0 != 0) {
            this.F0 = false;
            this.H0 = 0;
            l0();
        }
        r12 r12Var = this.f0;
        if (r12Var != null) {
            r12Var.j(p12.e, z);
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 21) {
                if (intent != null && intent.getData() != null) {
                    ky9 ky9Var = this.T;
                    Uri data = intent.getData();
                    if (data == null) {
                        ky9Var.getClass();
                        return;
                    } else if (ky9Var.getContext() != null) {
                        Utilities.e.b(new of9(ky9Var, data, (byte) 27));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            } else if (i == 1 || i == 14) {
                if (intent != null && intent.getData() != null) {
                    this.T.g2(intent.getData());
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
                i84 i84Var = this.E0;
                if (i84Var != null) {
                    i84Var.r(false);
                    this.E0.y();
                }
                i0(false);
                return false;
            }
        } else if (this.F0) {
            o0(true);
            return false;
        } else if (!this.T.I2()) {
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
        if (!cm.R1() && this.s != null && this.w != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            dd2 dd2Var = this.s;
            this.y = dd2Var.r;
            dd2Var.e = false;
            dd2Var.invalidate();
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
            ofFloat.addUpdateListener(new dw9(this, (byte) 0));
            ofFloat.addListener(new sf8(this, runnable, (byte) 11));
            FrameLayout frameLayout = this.W;
            if (!z) {
                Property property = View.ALPHA;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(frameLayout, property, 0.0f);
                FrameLayout frameLayout2 = this.W;
                Property property2 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(frameLayout2, property2, -cm.M(16.0f)), ObjectAnimator.ofFloat(this.d0, property, 0.0f), ObjectAnimator.ofFloat(this.d0, property2, cm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.U, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.V, property, 1.0f, 0.0f));
            } else {
                Property property3 = View.ALPHA;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(frameLayout, property3, 0.0f, 1.0f);
                FrameLayout frameLayout3 = this.W;
                Property property4 = View.TRANSLATION_Y;
                animatorSet.playTogether(ofFloat, ofFloat3, ObjectAnimator.ofFloat(frameLayout3, property4, -cm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.d0, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.d0, property4, cm.M(16.0f), 0.0f), ObjectAnimator.ofFloat(this.T, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.U, property3, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.V, property3, 0.0f, 1.0f));
            }
            animatorSet.setDuration(420L);
            animatorSet.setInterpolator(i83.h);
            this.S.post(new bu(animatorSet, (byte) 1));
            return animatorSet;
        }
        return super.onCustomTransitionAnimation(z, runnable);
    }

    @Override
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.k5);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        fw9 fw9Var;
        v18.f(this.currentAccount).n(this, v18.k5);
        if (!this.Z0) {
            A0();
            this.Z0 = true;
        }
        gw9 gw9Var = this.R0;
        if (gw9Var != null) {
            this.R0 = null;
            cm.f3(gw9Var);
        }
        ui7 ui7Var = this.S0;
        if (ui7Var != null) {
            ui7Var.g();
            this.S0 = null;
        }
        ky9 ky9Var = this.T;
        if (ky9Var != null) {
            ky9Var.J2();
        }
        igc igcVar = this.D0;
        if (igcVar != null) {
            igcVar.a();
        }
        super.onFragmentDestroy();
        i84 i84Var = this.E0;
        if (i84Var != null) {
            i84Var.z();
        }
        nw9 nw9Var = this.S;
        if (nw9Var != null && (fw9Var = this.L0) != null) {
            nw9Var.r.remove(fw9Var);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.X0 = i4;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
        layoutParams.height = cm.M(68.0f) + this.X0;
        this.V.setLayoutParams(layoutParams);
        l0();
    }

    @Override
    public final cod onInsetsInternal(View view, cod codVar) {
        boolean z;
        y56 y56Var;
        u16 f = codVar.a.f(3);
        int i = codVar.a.f(8).d;
        this.Y0 = i;
        int i2 = i - f.d;
        boolean z2 = this.K0;
        if (i2 > cm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.K0 = z;
        if (z && i2 > cm.M(50.0f) && !cm.E && !cm.R1()) {
            Point point = cm.q;
            if (point.x > point.y) {
                this.J0 = i2;
                ep7.d1().edit().putInt("kbd_height_land3", this.J0).commit();
            } else {
                this.I0 = i2;
                ep7.d1().edit().putInt("kbd_height", this.I0).commit();
            }
        }
        if (this.K0 && !z2 && this.F0 && !this.G0) {
            o0(false);
        }
        if (!this.K0 && z2 && (y56Var = this.B0) != null) {
            y56Var.v();
            this.B0 = null;
        }
        onInsets(f.a, f.b, f.c, f.d);
        return cod.b;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int i = j6c.X5;
            int themedColor = getThemedColor(i);
            int i2 = j6c.c6;
            int themedColor2 = getThemedColor(i2);
            int i3 = j6c.Je;
            int themedColor3 = getThemedColor(i3);
            if (!this.d1 || themedColor != this.a1 || themedColor2 != this.b1 || themedColor3 != this.c1) {
                this.d1 = true;
                this.a1 = themedColor;
                this.b1 = themedColor2;
                this.c1 = themedColor3;
                View view = this.U;
                if (view != null) {
                    view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{getThemedColor(i), j6c.p1(0.0f, getThemedColor(i))}));
                }
                View view2 = this.V;
                if (view2 != null) {
                    view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, getThemedColor(i)), getThemedColor(i)}));
                }
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.setBackground(new sw9(j6c.W(getThemedColor(i), j6c.s(getThemedColor(i), getThemedColor(i2)), cm.M(22.0f), cm.M(22.0f))));
                }
                LinearLayout linearLayout = this.Y;
                if (linearLayout != null) {
                    linearLayout.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(i))));
                }
                ImageView imageView2 = this.g0;
                if (imageView2 != null) {
                    imageView2.setBackground(new sw9(j6c.W(getThemedColor(i), j6c.s(getThemedColor(i), getThemedColor(i2)), cm.M(22.0f), cm.M(22.0f))));
                }
                ei9 ei9Var = this.A0;
                if (ei9Var != null) {
                    ei9Var.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout2 = this.r0;
                if (linearLayout2 != null) {
                    linearLayout2.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout3 = this.s0;
                if (linearLayout3 != null) {
                    linearLayout3.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(i))));
                }
                LinearLayout linearLayout4 = this.q0;
                if (linearLayout4 != null) {
                    linearLayout4.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(i))));
                }
                ln3 ln3Var = this.C0;
                if (ln3Var != null) {
                    ln3Var.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(i3))));
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        ky9 ky9Var;
        int i;
        ky9 ky9Var2;
        super.onTransitionAnimationStart(z, z2);
        if (z && !z2 && (i = this.c) >= 0 && (ky9Var2 = this.T) != null) {
            int i2 = this.d;
            this.d = -1;
            this.c = -1;
            if (!ky9Var2.b2(i, i2)) {
                ky9Var2.post(new hx9(ky9Var2, i, i2, (byte) 0));
            }
        } else if (z && !z2) {
            if ((this.b != null || this.f != null) && (ky9Var = this.T) != null && !ky9Var.d3()) {
                ky9Var.post(new la2(ky9Var, (byte) 5));
            }
        }
    }

    public final boolean p0() {
        zw1 zw1Var;
        if (this.r == null && (zw1Var = this.N) != null && zw1Var.a8()) {
            return true;
        }
        return false;
    }

    public final boolean q0() {
        if (!ep7.s1(this.currentAccount).E4() && !ztc.h(this.currentAccount).p()) {
            ky9 ky9Var = this.T;
            if (pz9.d(ky9Var.x3, ky9Var.y3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r0(Context context, View view) {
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
        y56 y56Var = this.B0;
        if (y56Var != null) {
            y56Var.v();
            this.B0 = null;
        }
        if (!ep7.s1(this.currentAccount).E4() && !ztc.h(this.currentAccount).p()) {
            z = true;
        } else {
            z = false;
        }
        final mm0 T2 = this.T.T2();
        final y56 L = y56.L(this, view);
        L.h0 = true;
        y56 M = L.M();
        M.b(2131231248, on6.M0(2131753742, null), new aq1(L, (byte) 6), false);
        M.k();
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading1)) {
            z2 = true;
        } else {
            z2 = false;
        }
        M.i(z2, 2131231567, null, on6.M0(2131754015, null), new Runnable(this) {
            public final tw9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                y56 y56Var2 = L;
                mm0 mm0Var = T2;
                tw9 tw9Var = this.b;
                switch (b) {
                    case 0:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading1());
                        y56Var2.v();
                        return;
                    case 1:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading2());
                        y56Var2.v();
                        return;
                    case 2:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading3());
                        y56Var2.v();
                        return;
                    case 3:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading4());
                        y56Var2.v();
                        return;
                    case 4:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading5());
                        y56Var2.v();
                        return;
                    default:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading6());
                        y56Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(cm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, hwa.S0 + 2);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        M.i(z3, 2131231568, null, on6.M0(2131754014, null), new Runnable(this) {
            public final tw9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                y56 y56Var2 = L;
                mm0 mm0Var = T2;
                tw9 tw9Var = this.b;
                switch (b) {
                    case 0:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading1());
                        y56Var2.v();
                        return;
                    case 1:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading2());
                        y56Var2.v();
                        return;
                    case 2:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading3());
                        y56Var2.v();
                        return;
                    case 3:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading4());
                        y56Var2.v();
                        return;
                    case 4:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading5());
                        y56Var2.v();
                        return;
                    default:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading6());
                        y56Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(cm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, hwa.S0 + 1);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading3)) {
            z4 = true;
        } else {
            z4 = false;
        }
        M.i(z4, 2131231569, null, on6.M0(2131754013, null), new Runnable(this) {
            public final tw9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                y56 y56Var2 = L;
                mm0 mm0Var = T2;
                tw9 tw9Var = this.b;
                switch (b) {
                    case 0:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading1());
                        y56Var2.v();
                        return;
                    case 1:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading2());
                        y56Var2.v();
                        return;
                    case 2:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading3());
                        y56Var2.v();
                        return;
                    case 3:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading4());
                        y56Var2.v();
                        return;
                    case 4:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading5());
                        y56Var2.v();
                        return;
                    default:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading6());
                        y56Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(cm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, hwa.S0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading4)) {
            z5 = true;
        } else {
            z5 = false;
        }
        M.i(z5, 2131231570, null, on6.M0(2131754012, null), new Runnable(this) {
            public final tw9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                y56 y56Var2 = L;
                mm0 mm0Var = T2;
                tw9 tw9Var = this.b;
                switch (b) {
                    case 0:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading1());
                        y56Var2.v();
                        return;
                    case 1:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading2());
                        y56Var2.v();
                        return;
                    case 2:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading3());
                        y56Var2.v();
                        return;
                    case 3:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading4());
                        y56Var2.v();
                        return;
                    case 4:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading5());
                        y56Var2.v();
                        return;
                    default:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading6());
                        y56Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(cm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, hwa.S0 - 1);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading5)) {
            z6 = true;
        } else {
            z6 = false;
        }
        M.i(z6, 2131231571, null, on6.M0(2131754011, null), new Runnable(this) {
            public final tw9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                y56 y56Var2 = L;
                mm0 mm0Var = T2;
                tw9 tw9Var = this.b;
                switch (b) {
                    case 0:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading1());
                        y56Var2.v();
                        return;
                    case 1:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading2());
                        y56Var2.v();
                        return;
                    case 2:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading3());
                        y56Var2.v();
                        return;
                    case 3:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading4());
                        y56Var2.v();
                        return;
                    case 4:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading5());
                        y56Var2.v();
                        return;
                    default:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading6());
                        y56Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(cm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, hwa.S0 - 2);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockHeading6)) {
            z7 = true;
        } else {
            z7 = false;
        }
        M.i(z7, 2131231572, null, on6.M0(2131754010, null), new Runnable(this) {
            public final tw9 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r4;
                y56 y56Var2 = L;
                mm0 mm0Var = T2;
                tw9 tw9Var = this.b;
                switch (b) {
                    case 0:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading1());
                        y56Var2.v();
                        return;
                    case 1:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading2());
                        y56Var2.v();
                        return;
                    case 2:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading3());
                        y56Var2.v();
                        return;
                    case 3:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading4());
                        y56Var2.v();
                        return;
                    case 4:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading5());
                        y56Var2.v();
                        return;
                    default:
                        tw9Var.T.f5(mm0Var, new TL_iv.pageBlockHeading6());
                        y56Var2.v();
                        return;
                }
            }
        });
        M.B().a.setTypeface(cm.q1("fonts/mw_bold.ttf"));
        M.B().a.setTextSize(1, hwa.S0 - 3);
        if (T2 != null && ky9.F3(T2.b)) {
            z8 = true;
        } else {
            z8 = false;
        }
        rw9 rw9Var = new rw9(context, 2131231566);
        rw9Var.a(z);
        int i = j6c.A8;
        rw9Var.d = i;
        L.i(z8, 0, rw9Var, on6.M0(2131754016, null), new t20(L, M, (byte) 10));
        L.B().a.setTypeface(cm.o());
        c8 B = L.B();
        float f6 = 9.0f;
        if (on6.a0) {
            f = 18.0f;
        } else {
            f = 9.0f;
        }
        int M2 = cm.M(f);
        if (on6.a0) {
            f2 = 9.0f;
        } else {
            f2 = 18.0f;
        }
        B.setPadding(M2, 0, cm.M(f2), 0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph)) {
            z9 = true;
        } else {
            z9 = false;
        }
        L.i(z9, 2131231605, null, on6.M0(2131753973, null), new zv9(this, T2, (byte) 4));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
            z10 = true;
        } else {
            z10 = false;
        }
        L.i(z10, 2131231589, null, on6.M0(2131753981, null), new zv9(this, T2, (byte) 5));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote)) {
            z11 = true;
        } else {
            z11 = false;
        }
        rw9 rw9Var2 = new rw9(context, 2131231588);
        rw9Var2.a(z);
        rw9Var2.d = i;
        L.i(z11, 0, rw9Var2, on6.M0(2131753982, null), new zv9(this, T2, (byte) 1));
        c8 B2 = L.B();
        if (on6.a0) {
            f3 = 18.0f;
        } else {
            f3 = 9.0f;
        }
        int M3 = cm.M(f3);
        if (on6.a0) {
            f4 = 9.0f;
        } else {
            f4 = 18.0f;
        }
        B2.setPadding(M3, 0, cm.M(f4), 0);
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted)) {
            z12 = true;
        } else {
            z12 = false;
        }
        L.i(z12, 2131231560, null, on6.M0(2131754040, null), new zv9(this, T2, (byte) 2));
        if (T2 != null && (T2.b instanceof TL_iv.pageBlockFooter)) {
            z13 = true;
        } else {
            z13 = false;
        }
        rw9 rw9Var3 = new rw9(context, 2131231563);
        rw9Var3.a(z);
        rw9Var3.d = i;
        L.i(z13, 0, rw9Var3, on6.M0(2131754017, null), new zv9(this, T2, (byte) 3));
        c8 B3 = L.B();
        if (on6.a0) {
            f5 = 18.0f;
        } else {
            f5 = 9.0f;
        }
        int M4 = cm.M(f5);
        if (!on6.a0) {
            f6 = 18.0f;
        }
        B3.setPadding(M4, 0, cm.M(f6), 0);
        L.c0();
        this.B0 = L;
    }

    public final void s0() {
        xx9 xx9Var = this.T.z3;
        if (xx9Var != null && xx9Var.w()) {
            v0();
            return;
        }
        new ru9(this.currentAccount, getResourceProvider(), new hi7(this, (byte) 29), getParentActivity()).show();
    }

    public final void t0(ug7 ug7Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, long j, ug7 ug7Var2, ug7 ug7Var3, ow1 ow1Var, boolean z, int i, int i2, yla ylaVar, long j2) {
        int i3 = this.currentAccount;
        if (ug7Var != null) {
            k5 a = k5.a(i3);
            zw1 zw1Var = this.N;
            iu3 iu3Var = noa.M;
            if (arrayList.isEmpty()) {
                return;
            }
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            int i4 = 0;
            richMessage.rtl = false;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if (pageBlock != null) {
                    richMessage.blocks.add(pageBlock);
                }
            }
            if (richMessage.blocks.isEmpty()) {
                return;
            }
            if (!arrayList2.isEmpty()) {
                richMessage.photos.addAll(arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                richMessage.documents.addAll(arrayList3);
            }
            IdentityHashMap identityHashMap = new IdentityHashMap();
            ArrayList<TL_iv.PageBlock> arrayList5 = richMessage.blocks;
            int size2 = arrayList5.size();
            while (i4 < size2) {
                TL_iv.PageBlock pageBlock2 = arrayList5.get(i4);
                i4++;
                noa.j(pageBlock2, identityHashMap);
            }
            noa.B(a.a).u(ug7Var, richMessage, arrayList4, zw1Var, false);
            return;
        }
        noa.Q(k5.a(i3), arrayList, arrayList2, arrayList3, arrayList4, j, ug7Var2, ug7Var3, ow1Var, z, i, i2, ylaVar, 0L, j2, 0L);
    }

    public final void u0() {
        if (!ztc.h(this.currentAccount).p()) {
            showDialog(new m09((e) this, 43, true));
        }
    }

    public final void v0() {
        by9 j2 = this.T.j2();
        if (j2 != null) {
            TL_iv.RichMessage a = j2.a();
            if (a.blocks.isEmpty()) {
                return;
            }
            a1 a1Var = new a1(getParentActivity(), getResourceProvider());
            a1Var.j1(a);
            a1Var.e2 = new di2(j2, (byte) 20);
            a1Var.show();
        }
    }

    public final boolean w0(View view) {
        int i;
        zw1 zw1Var = this.N;
        if (zw1Var != null && this.r == null && !zw1Var.a8() && this.T.n3() && !this.T.p3()) {
            if (!this.T.P3()) {
                O0();
                return false;
            }
            ArrayList<TL_iv.PageBlock> c3 = this.T.c3();
            if (!c3.isEmpty()) {
                ui7 ui7Var = this.S0;
                if (ui7Var != null) {
                    ui7Var.f(false);
                    this.S0 = null;
                }
                ui7 ui7Var2 = new ui7(getParentActivity(), getResourceProvider());
                this.S0 = ui7Var2;
                ui7Var2.setOnDismissListener(new rp8(this, (byte) 5));
                long a = this.N.a();
                ug7 ug7Var = this.N.I5;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 0;
                tL_message.out = true;
                tL_message.peer_id = ep7.s1(this.currentAccount).y1(a);
                tL_message.from_id = ep7.s1(this.currentAccount).y1(ztc.h(this.currentAccount).e());
                tL_message.flags2 |= 8192;
                TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                tL_message.rich_message = richMessage;
                richMessage.blocks = c3;
                richMessage.photos = this.T.E2();
                tL_message.rich_message.documents = this.T.B2();
                if (ug7Var != null && !ug7Var.p) {
                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                    tL_messageReplyHeader.flags |= 16;
                    tL_messageReplyHeader.reply_to_msg_id = ug7Var.f1();
                    tL_message.reply_to = tL_messageReplyHeader;
                }
                ug7 ug7Var2 = new ug7(this.currentAccount, tL_message, false, false);
                if (ug7Var != null && !ug7Var.p) {
                    ug7Var2.C = ug7Var;
                }
                ug7Var2.B0 = true;
                ug7Var2.X2 = Boolean.TRUE;
                ug7Var2.n0(null);
                ug7Var2.w1 = true;
                this.S0.r(ny6.r(ug7Var2));
                this.C0.setScaleX(1.0f);
                this.C0.setScaleY(1.0f);
                j12 s = this.S0.s(this.C0, true, new aw9(this, (byte) 10));
                if (s != null) {
                    s.setBackground(new sw9(j6c.Y(cm.M(22.0f), getThemedColor(j6c.xi))));
                    ui7 ui7Var3 = this.S0;
                    int M = cm.M(44.0f);
                    ui7Var3.s0 = true;
                    ui7Var3.b0 = M;
                }
                y56 K = y56.K(this, this.C0);
                boolean D = muc.D(this.N.j());
                if (this.N.S4()) {
                    if (D) {
                        i = 2131745112;
                    } else {
                        i = 2131745463;
                    }
                    K.b(2131232091, on6.M0(i, null), new hw9(this, a, (byte) 0), false);
                    if (!D && a > 0) {
                        K.b(2131232278, on6.M0(2131745184, null), new bw9(this, (byte) 5), false);
                    }
                }
                if (!D) {
                    K.b(2131231517, on6.M0(2131745181, null), new bw9(this, (byte) 6), false);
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

    public final void x0(int i, int i2) {
        ky9 ky9Var = this.T;
        ky9Var.o4 = ky9Var.T2();
        d42 d42Var = new d42(getParentActivity(), this, false, false, true, getResourceProvider());
        d42Var.g3 = new kw9(this, d42Var);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
        chatAttachAlertPhotoLayout.setIncludeVideosInGallery(true);
        chatAttachAlertPhotoLayout.getClass();
        ChatAttachAlertPhotoLayout.D0();
        d42Var.X0(1, true);
        d42Var.Z(i);
        d42Var.y4 = new jw9(this, d42Var);
        d42Var.c1 = new jw9(this, d42Var);
        d42Var.b1 = new lw9(this, d42Var);
        d42Var.u0();
        if (i2 != 0) {
            d42Var.I0(i2);
        }
        d42Var.u(true, false);
        d42Var.show();
    }

    public tw9(String str) {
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
        this.Q0 = new bw9(this, (byte) 0);
        this.f = str;
    }

    public tw9(TL_iv.RichMessage richMessage) {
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
        this.Q0 = new bw9(this, (byte) 0);
        this.b = richMessage;
    }
}
