package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public class oya extends FrameLayout {
    public float A0;
    public ValueAnimator B0;
    public final RectF C0;
    public s3b D0;
    public final v86[] E;
    public final int[] E0;
    public final LinearLayout.LayoutParams[] F;
    public final int[] F0;
    public final by4[] G;
    public final int[] G0;
    public final TextPaint H;
    public final lsb I;
    public final st[] J;
    public final st K;
    public final FrameLayout L;
    public final de0 M;
    public final rxa N;
    public boolean O;
    public final TextView P;
    public final ImageView Q;
    public final ImageView R;
    public final ImageView S;
    public boolean T;
    public Boolean U;
    public final View.OnClickListener V;
    public final View.OnClickListener W;
    public final trb a;
    public final View.OnClickListener a0;
    public final FrameLayout b;
    public uxa b0;
    public final hya c;
    public final TL_stars.starGiftAttributeBackdrop[] c0;
    public final de0[] d;
    public ge0 d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public ge0 e0;
    public final LinearLayout[] f;
    public ge0 f0;
    public boolean g0;
    public final FrameLayout.LayoutParams[] h;
    public CharSequence h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public float m0;
    public final lz4 n;
    public float n0;
    public ValueAnimator o0;
    public final lqa p0;
    public final Paint[] q0;
    public final v86[] r;
    public final RadialGradient[] r0;
    public final v86 s;
    public final Matrix[] s0;
    public RadialGradient t0;
    public final Matrix u0;
    public final Paint v0;
    public final TextView w;
    public final TL_stars.starGiftAttributePattern[] w0;
    public int x;
    public final ul[] x0;
    public final FrameLayout y;
    public int y0;
    public float z0;

    public oya(Context context, trb trbVar, Runnable runnable, View.OnClickListener onClickListener, bva bvaVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
        super(context);
        float f;
        float f2;
        int i;
        int i2;
        float f3;
        float f4;
        int i3;
        float f5;
        int i4;
        st[] stVarArr;
        int i5;
        this.d = new de0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new v86[5];
        this.E = new v86[5];
        this.F = new LinearLayout.LayoutParams[5];
        this.G = new by4[5];
        this.b0 = new uxa(0, 0);
        this.c0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.p0 = new lqa(this, (byte) 11);
        this.q0 = new Paint[3];
        this.r0 = new RadialGradient[3];
        this.s0 = new Matrix[3];
        this.u0 = new Matrix();
        int i6 = 1;
        this.v0 = new Paint(1);
        int i7 = 2;
        this.w0 = new TL_stars.starGiftAttributePattern[2];
        this.x0 = new ul[2];
        int i8 = 0;
        while (true) {
            Paint[] paintArr = this.q0;
            if (i8 >= paintArr.length) {
                break;
            }
            paintArr[i8] = new Paint(1);
            i8++;
        }
        int i9 = 0;
        while (true) {
            ul[] ulVarArr = this.x0;
            f = 28.0f;
            if (i9 >= ulVarArr.length) {
                break;
            }
            ulVarArr[i9] = new ul(hl.M(28.0f), this);
            i9++;
        }
        this.A0 = 1.0f;
        this.C0 = new RectF();
        this.E0 = new int[12];
        this.F0 = new int[12];
        this.G0 = new int[12];
        this.a = trbVar;
        this.V = onClickListener4;
        this.W = onClickListener5;
        this.a0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i10 = 0;
        while (true) {
            de0[] de0VarArr = this.d;
            float f6 = 0.0f;
            f2 = f;
            if (i10 >= de0VarArr.length) {
                break;
            }
            de0VarArr[i10] = new av4(context, (byte) 1);
            this.d[i10].setLayerNum(6660);
            if (i10 > 0) {
                this.d[i10].getImageReceiver().t1 = (short) 1;
            }
            this.b.addView(this.d[i10], rwe.e(-1, -1, 119));
            de0 de0Var = this.d[i10];
            if (i10 == 0) {
                f6 = 1.0f;
            }
            de0Var.setAlpha(f6);
            i10++;
            f = f2;
        }
        v86 v86Var = new v86(context, null);
        this.s = v86Var;
        v86Var.setTextSize(1, 12.0f);
        v86Var.setGravity(17);
        vsb.X(v86Var, xrb.G6, trbVar);
        vsb.G(v86Var, xrb.Xc, trbVar);
        v86Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new kya(this, (byte) 0));
        c3f.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setLinkTextColor(-1);
        textView.setPadding(hl.M(7.0f), 0, hl.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(hl.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        c3f.a(textView2);
        lsb lsbVar = new lsb((byte) 18, context, this);
        this.I = lsbVar;
        lsbVar.setOrientation(0);
        this.J = new st[3];
        int i11 = 0;
        while (true) {
            st[] stVarArr2 = this.J;
            if (i11 >= stVarArr2.length) {
                break;
            }
            stVarArr2[i11] = new st(context);
            if (i11 != 0) {
                if (i11 != i6) {
                    if (i11 != i7) {
                        i4 = i6;
                    } else {
                        i4 = i6;
                        this.J[i11].e(2131231174, xd6.M0(2131750391, null), false);
                        this.J[i11].setOnClickListener(onClickListener4);
                    }
                } else {
                    i4 = i6;
                    this.J[i11].e(2131231108, xd6.M0(2131750378, null), false);
                    this.J[i11].setOnClickListener(onClickListener3);
                }
            } else {
                i4 = i6;
                this.J[i11].e(2131231125, xd6.M0(2131750386, null), false);
                this.J[i11].setOnClickListener(onClickListener2);
            }
            this.J[i11].setBackground(xrb.Z(0, 285212671, 16, 16));
            c3f.b(this.J[i11], 0.075f, 1.5f);
            lsb lsbVar2 = this.I;
            st stVar = this.J[i11];
            if (i11 != stVarArr.length - 1) {
                i5 = 11;
            } else {
                i5 = 0;
            }
            lsbVar2.addView(stVar, rwe.q(0, 56, 1.0f, 119, 0, 0, i5, 0));
            i11++;
            i6 = i4;
            i7 = 2;
        }
        st stVar2 = new st(context);
        this.K = stVar2;
        stVar2.e(2131231098, xd6.M0(2131742751, null), false);
        stVar2.setBackground(xrb.Z(0, 285212671, 16, 16));
        c3f.b(stVar2, 0.075f, 1.5f);
        stVar2.setVisibility(8);
        this.I.addView(stVar2, i6, rwe.q(0, 56, 1.0f, 119, 0, 0, 11, 0));
        this.y = new FrameLayout(context);
        int i12 = 0;
        while (true) {
            LinearLayout[] linearLayoutArr = this.f;
            if (i12 >= linearLayoutArr.length) {
                break;
            }
            linearLayoutArr[i12] = new LinearLayout(context);
            this.f[i12].setOrientation(1);
            if (i12 == 2) {
                FrameLayout frameLayout = new FrameLayout(context);
                this.L = frameLayout;
                this.f[i12].addView(frameLayout, rwe.r(-1, 144, 119));
                de0 de0Var2 = new de0(context);
                this.M = de0Var2;
                de0Var2.setRoundRadius(hl.M(41.0f));
                frameLayout.addView(de0Var2, rwe.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i12] = new v86(context, null);
                this.r[i12].setTextColor(-1);
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(hl.o());
                this.r[i12].setSingleLine();
                v86 v86Var2 = this.r[i12];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                v86Var2.setEllipsize(truncateAt);
                this.r[i12].setGravity(17);
                frameLayout.addView(this.r[i12], rwe.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.E[i12] = new v86(context, null);
                this.E[i12].setTextColor(xrb.v0(xrb.j5, trbVar));
                this.E[i12].setTextSize(1, 14.0f);
                vsb.G(this.E[i12], xrb.Xc, trbVar);
                this.E[i12].setLineSpacing(hl.M(2.0f), 1.0f);
                this.E[i12].setDisablePaddingsOffsetY(true);
                this.E[i12].setSingleLine();
                this.E[i12].setGravity(17);
                this.E[i12].setEllipsize(truncateAt);
                frameLayout.addView(this.E[i12], rwe.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i12 == 4) {
                rxa rxaVar = new rxa(context, trbVar);
                this.N = rxaVar;
                this.f[i12].addView(rxaVar, rwe.o(-1, -2));
                View view = this.f[i12];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = rwe.d(-1, -2.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i12] = d;
                addView(view, d);
                i12++;
            } else {
                this.r[i12] = new v86(context, null);
                v86[] v86VarArr = this.r;
                if (i12 == 3) {
                    v86VarArr[i12].setTextColor(-1);
                } else {
                    v86VarArr[i12].setTextColor(xrb.v0(xrb.j5, trbVar));
                }
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(hl.o());
                this.r[i12].setGravity(17);
                LinearLayout linearLayout = this.f[i12];
                v86 v86Var3 = this.r[i12];
                if (i12 == 3) {
                    i = 10;
                } else {
                    i = 0;
                }
                linearLayout.addView(v86Var3, rwe.t(-1, -2, 17, 24, i, 24, 0));
                if (i12 == 0) {
                    this.f[i12].addView(this.s, rwe.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i12].addView(this.w, rwe.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.E[i12] = new v86(context, null);
                    v86[] v86VarArr2 = this.E;
                    if (i12 == 3) {
                        v86VarArr2[i12].setTextColor(xrb.p1(0.75f, -1));
                    } else {
                        v86VarArr2[i12].setTextColor(xrb.v0(xrb.j5, trbVar));
                    }
                    this.E[i12].setTextSize(1, 14.0f);
                    this.E[i12].setGravity(17);
                    vsb.G(this.E[i12], xrb.Xc, trbVar);
                    this.E[i12].setLineSpacing(hl.M(2.0f), 1.0f);
                    this.E[i12].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.E[i12], rwe.e(-2, -2, 17));
                    this.y.addView(this.P, rwe.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout2 = this.f[i12];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
                    if (i12 == 3) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    LinearLayout.LayoutParams t = rwe.t(-1, -2, 17, 24, 0, 24, i3);
                    layoutParamsArr2[i12] = t;
                    linearLayout2.addView(frameLayout2, t);
                } else {
                    this.E[i12] = new v86(context, null);
                    v86[] v86VarArr3 = this.E;
                    if (i12 == 3) {
                        v86VarArr3[i12].setTextColor(xrb.p1(0.75f, -1));
                    } else {
                        v86VarArr3[i12].setTextColor(xrb.v0(xrb.j5, trbVar));
                    }
                    this.E[i12].setTextSize(1, 14.0f);
                    this.E[i12].setGravity(17);
                    vsb.G(this.E[i12], xrb.Xc, trbVar);
                    this.E[i12].setLineSpacing(hl.M(2.0f), 1.0f);
                    this.E[i12].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout3 = this.f[i12];
                    v86 v86Var4 = this.E[i12];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.F;
                    if (i12 == 3) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    LinearLayout.LayoutParams t2 = rwe.t(-1, -2, 17, 24, 0, 24, i2);
                    layoutParamsArr3[i12] = t2;
                    linearLayout3.addView(v86Var4, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.F[i12];
                if (i12 == 3) {
                    f4 = 6.0f;
                } else {
                    if (i12 == 1) {
                        f3 = 7.33f;
                    } else if (this.c0[0] == null) {
                        f3 = 9.0f;
                    } else {
                        f3 = 5.66f;
                    }
                    f4 = f3 - 4.0f;
                }
                layoutParams.topMargin = hl.M(f4);
                this.G[i12] = new by4(context);
                this.G[i12].setVisibility(8);
                this.G[i12].setPadding(hl.M(30.0f), hl.M(2.0f), hl.M(30.0f), hl.M(2.0f));
                if (i12 == 0) {
                    this.H = this.G[i12].getTextPaint();
                }
                this.f[i12].addView(this.G[i12], rwe.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i12 == 0) {
                this.f[i12].addView(this.I, rwe.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i12];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            if (i12 == 2) {
                f5 = 32.0f;
            } else {
                f5 = 170.0f;
            }
            ViewGroup.LayoutParams d2 = rwe.d(-1, -2.0f, 119, 16.0f, f5, 16.0f, 0.0f);
            layoutParamsArr4[i12] = d2;
            addView(view2, d2);
            i12++;
        }
        addView(this.b, rwe.d(160, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        hya hyaVar = new hya(context);
        this.c = hyaVar;
        addView(hyaVar, rwe.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setBackground(xrb.K(hl.M(f2), 620756991));
        imageView.setImageResource(2131232104);
        c3f.a(imageView);
        addView(imageView, rwe.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new ql3(runnable, (byte) 7));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.R = imageView2;
        imageView2.setImageResource(2131231116);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(xrb.f0(553648127, 1, -1));
        c3f.a(imageView2);
        if (bvaVar != null) {
            addView(imageView2, rwe.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(bvaVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.S = imageView3;
        imageView3.setContentDescription(xd6.M0(2131754874, null));
        imageView3.setImageResource(2131231756);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(xrb.f0(553648127, 1, -1));
        c3f.a(imageView3);
        addView(imageView3, rwe.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        lz4 lz4Var = new lz4(context);
        this.n = lz4Var;
        lz4Var.b(xd6.M0(2131749691, null), true);
        nz4 nz4Var = lz4Var.a;
        if (nz4Var.w == null) {
            s3b s3bVar = new s3b(2, 12);
            nz4Var.w = s3bVar;
            s3bVar.h = 5.0f;
        }
        nz4Var.g();
        lz4Var.setScaleX(1.2f);
        lz4Var.setScaleY(1.2f);
        addView(lz4Var, rwe.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        lz4Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.B0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new lya(this, (byte) 1));
        this.B0.addListener(new mya(this, (byte) 4));
        this.B0.setDuration(320L);
        this.B0.setInterpolator(v43.g);
        this.B0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.y0;
        float f5 = this.z0;
        RadialGradient[] radialGradientArr = this.r0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        Matrix[] matrixArr = this.s0;
        Paint[] paintArr = this.q0;
        int i2 = 0;
        if (i == 0) {
            if (f5 > 0.0f && stargiftattributebackdropArr[2] != null) {
                paintArr[2].setAlpha((int) (this.b0.a(1) * 255.0f));
                matrixArr[2].reset();
                matrixArr[2].postTranslate(f, f2);
                radialGradientArr[2].setLocalMatrix(matrixArr[2]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[2];
                i2 = fn2.k(fn2.o(fn2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
            }
            if (this.z0 < 1.0f && stargiftattributebackdropArr[1] != null) {
                paintArr[1].setAlpha((int) ((1.0f - this.z0) * this.b0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                return fn2.k(fn2.o(fn2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
            }
            return i2;
        }
        if (f5 < 1.0f && stargiftattributebackdropArr[1] != null) {
            paintArr[1].setAlpha((int) (this.b0.a(1) * 255.0f));
            matrixArr[1].reset();
            matrixArr[1].postTranslate(f, f2);
            radialGradientArr[1].setLocalMatrix(matrixArr[1]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[1];
            i2 = fn2.k(fn2.o(fn2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
        }
        if (this.z0 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.b0.a(1) * 255.0f * this.z0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[2];
            return fn2.k(fn2.o(fn2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        return i2;
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        int i;
        canvas.save();
        canvas.translate(f, f2);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
        int i2 = 0;
        if (stargiftattributebackdrop == null) {
            i = 0;
        } else {
            i = stargiftattributebackdrop.pattern_color | (-16777216);
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
        if (stargiftattributebackdrop2 != null) {
            i2 = stargiftattributebackdrop2.pattern_color | (-16777216);
        }
        int f5 = fn2.f(this.z0, i, i2);
        ul[] ulVarArr = this.x0;
        ulVarArr[1].k(Integer.valueOf(f5));
        rua.a(canvas, 0, ulVarArr[1], f3, f4, this.b0.a(1), this.A0);
        canvas.restore();
    }

    public void d(defpackage.uxa r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oya.d(uxa):void");
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        float max;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        float f;
        float f2;
        float f3;
        int[] iArr;
        int[] iArr2;
        oya oyaVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        hya hyaVar;
        float max2;
        st stVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = hl.M(80.0f) + hl.V1(this.b0.a(1), hl.M(8.0f), hl.M(24.0f));
        uxa uxaVar = this.b0;
        if ((uxaVar.b(0) && uxaVar.b(2)) || ((uxaVar.b(2) && uxaVar.b(3)) || (uxaVar.b(3) && uxaVar.b(0)))) {
            max = 1.0f;
        } else {
            max = Math.max(uxaVar.a(0), Math.max(uxaVar.a(2), uxaVar.a(3)));
        }
        int i2 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr2 = this.c0;
        if (i2 > 0 && stargiftattributebackdropArr2[0] != null) {
            if (this.t0 != null && this.b0.a(2) >= 1.0f) {
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
            } else {
                Paint[] paintArr = this.q0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.s0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.r0[0].setLocalMatrix(matrixArr[0]);
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            }
            if (this.t0 != null && this.b0.a(2) > 0.0f) {
                Paint paint = this.v0;
                paint.setAlpha((int) (this.b0.a(2) * 255.0f));
                Matrix matrix = this.u0;
                matrix.reset();
                matrix.postTranslate(getWidth() / 2.0f, 0.4f * realHeight);
                this.t0.setLocalMatrix(matrix);
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paint);
            }
        } else {
            stargiftattributebackdropArr = stargiftattributebackdropArr2;
        }
        if (this.b0.a(1) > 0.0f) {
            f = width;
            f2 = M;
            int b = b(f, f2, getWidth(), realHeight, canvas);
            realHeight = realHeight;
            k(b);
        } else {
            f = width;
            f2 = M;
        }
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
        int[] iArr4 = this.G0;
        int[] iArr5 = this.F0;
        int[] iArr6 = this.E0;
        if (stargiftattributebackdrop != null) {
            int i3 = 0;
            while (i3 < iArr6.length) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                iArr5[i3] = stargiftattributebackdrop2.text_color | (-16777216);
                iArr6[i3] = fn2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i3] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i3++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        hya hyaVar2 = this.c;
        if (hyaVar2.s == null && hyaVar2.w == null && hyaVar2.x == null) {
            oyaVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            hyaVar = hyaVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            bya byaVar = hyaVar2.s;
            float f10 = hyaVar2.y;
            int[] iArr7 = this.F0;
            int[] iArr8 = this.E0;
            int[] iArr9 = this.G0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            oyaVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            hyaVar2.a(canvas2, byaVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            hyaVar2.a(canvas2, hyaVar2.w, hyaVar2.E, width2, realHeight, iArr7, iArr8, iArr9);
            hyaVar2.a(canvas2, hyaVar2.x, hyaVar2.F, width2, realHeight, iArr7, iArr8, iArr9);
            hyaVar = hyaVar2;
            oyaVar.invalidate();
        }
        if (i2 > 0 && stargiftattributebackdropArr[0] != null) {
            int i4 = iArr3[iArr3.length / 2];
            uxa uxaVar2 = oyaVar.b0;
            if (uxaVar2.b(0) && uxaVar2.b(3)) {
                max2 = 1.0f;
            } else {
                max2 = Math.max(uxaVar2.a(0), uxaVar2.a(3));
            }
            int i5 = (max2 > f7 ? 1 : (max2 == f7 ? 0 : -1));
            ul[] ulVarArr = oyaVar.x0;
            if (i5 > 0) {
                canvas2.save();
                canvas2.translate(f4, f3);
                ulVarArr[0].k(Integer.valueOf(i4));
                float f11 = realHeight;
                rua.a(canvas, 0, ulVarArr[0], oyaVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (oyaVar.b0.a(2) > f7) {
                canvas.save();
                ulVarArr[0].k(Integer.valueOf(i4));
                float f12 = realHeight;
                RectF rectF = hl.P;
                LinearLayout[] linearLayoutArr = oyaVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = oyaVar.L;
                float x2 = frameLayout.getX() + x;
                de0 de0Var = oyaVar.M;
                rectF.set(de0Var.getX() + x2, de0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), de0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + de0Var.getWidth(), de0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + de0Var.getHeight());
                rua.c(canvas, ulVarArr[0], oyaVar.getWidth(), f12 * 0.7f, 1.0f, rectF, oyaVar.b0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i6 = 0;
            while (true) {
                st[] stVarArr = oyaVar.J;
                if (i6 > stVarArr.length) {
                    break;
                }
                if (i6 < stVarArr.length) {
                    stVar = stVarArr[i6];
                } else {
                    stVar = oyaVar.K;
                }
                int[] iArr10 = iArr2;
                if (xrb.F1(stVar.getBackground(), iArr10[Utilities.j(Math.round((((stVar.getWidth() / f8) + stVar.getX()) / oyaVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    stVar.invalidate();
                }
                i6++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i7 = iArr11[iArr11.length / 2];
            int i8 = iArr12[iArr12.length / 2];
            TextView textView = oyaVar.w;
            if (textView != null && oyaVar.x != i7) {
                oyaVar.x = i7;
                textView.setTextColor(i7);
                xrb.F1(textView.getBackground(), i8, false);
            }
            if (hyaVar.s != null || hyaVar.w != null || hyaVar.x != null) {
                oyaVar.E[0].setTextColor(i7);
            }
            if (oyaVar.b0.a(2) > f7) {
                if (oyaVar.D0 == null) {
                    oyaVar.D0 = new s3b(i, 12);
                }
                FrameLayout frameLayout2 = oyaVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = oyaVar.C0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                oyaVar.D0.g(rectF2);
                oyaVar.D0.d();
                oyaVar.D0.a(canvas2, xrb.p1(oyaVar.b0.a(2), -1));
                oyaVar.invalidate();
            }
        }
        if (oyaVar.b0.a(1) > f7) {
            oyaVar.c(f4, f3, oyaVar.getWidth(), oyaVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, hl.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.r0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, hl.M(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
            this.t0 = radialGradient2;
            this.v0.setShader(radialGradient2);
        }
        Matrix[] matrixArr = this.s0;
        if (matrixArr[i] == null) {
            matrixArr[i] = new Matrix();
        }
        this.q0[i].setShader(radialGradientArr[i]);
    }

    public final void f(org.telegram.tgnet.tl.TL_stars.StarGift r20, boolean r21, boolean r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oya.f(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean):void");
    }

    public final void g(int i, TL_stars.starGiftAttributePattern stargiftattributepattern, boolean z) {
        if (stargiftattributepattern != null) {
            TL_stars.starGiftAttributePattern[] stargiftattributepatternArr = this.w0;
            if (stargiftattributepatternArr[i] != stargiftattributepattern) {
                stargiftattributepatternArr[i] = stargiftattributepattern;
                this.x0[i].i(stargiftattributepattern.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.b0.d(0);
        float f = 10.0f;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            if (stargiftattributebackdropArr[0] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[0].getMeasuredHeight() + hl.M(160.0f) + hl.M(f);
        } else if (this.b0.d(1)) {
            if (stargiftattributebackdropArr[1] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[1].getMeasuredHeight() + hl.M(160.0f) + hl.M(f);
        } else {
            if (this.b0.d(2)) {
                M = hl.M(64.0f);
                measuredHeight = linearLayoutArr[2].getMeasuredHeight();
            } else if (this.b0.d(3)) {
                M = hl.M(160.0f);
                measuredHeight = linearLayoutArr[3].getMeasuredHeight();
            } else if (!this.b0.d(4)) {
                return 0;
            } else {
                rxa rxaVar = this.N;
                if (rxaVar.getMeasuredHeight() > 0) {
                    return rxaVar.getMeasuredHeight();
                }
                return hl.M(550.0f);
            }
            return measuredHeight + M;
        }
    }

    public float getRealHeight() {
        float f;
        float f2;
        int M;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        float f3 = 10.0f;
        if (stargiftattributebackdropArr[0] != null) {
            f = 24.0f;
        } else {
            f = 10.0f;
        }
        int M2 = hl.M(160.0f) + hl.M(f);
        LinearLayout[] linearLayoutArr = this.f;
        float a = (this.b0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M2)) + 0.0f;
        if (stargiftattributebackdropArr[1] != null) {
            f2 = 24.0f;
        } else {
            f2 = 10.0f;
        }
        int M3 = hl.M(160.0f) + hl.M(f2);
        float a2 = (this.b0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + hl.M(64.0f))) + (this.b0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + M3)) + a;
        if (stargiftattributebackdropArr[0] != null) {
            f3 = 24.0f;
        }
        int M4 = hl.M(f3);
        float a3 = (this.b0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + hl.M(160.0f) + M4)) + a2;
        rxa rxaVar = this.N;
        if (rxaVar.getMeasuredHeight() > 0) {
            M = rxaVar.getMeasuredHeight();
        } else {
            M = hl.M(550.0f);
        }
        return (this.b0.a(4) * M) + a3;
    }

    public TL_stars.starGiftAttributeBackdrop getUpgradeBackdropAttribute() {
        int i = (this.z0 > 0.5f ? 1 : (this.z0 == 0.5f ? 0 : -1));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        if (i > 0) {
            return stargiftattributebackdropArr[2];
        }
        return stargiftattributebackdropArr[1];
    }

    public de0 getUpgradeImageView() {
        int i = (this.z0 > 0.5f ? 1 : (this.z0 == 0.5f ? 0 : -1));
        de0[] de0VarArr = this.d;
        if (i > 0) {
            return de0VarArr[2];
        }
        return de0VarArr[1];
    }

    public TL_stars.starGiftAttributeModel getUpgradeImageViewAttribute() {
        int i = (this.z0 > 0.5f ? 1 : (this.z0 == 0.5f ? 0 : -1));
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        if (i > 0) {
            return stargiftattributemodelArr[2];
        }
        return stargiftattributemodelArr[1];
    }

    public TL_stars.starGiftAttributePattern getUpgradePatternAttribute() {
        return this.w0[1];
    }

    public final void h(int r7, java.lang.CharSequence r8, java.lang.CharSequence r9, android.text.SpannableStringBuilder r10, android.text.SpannableStringBuilder r11, org.telegram.tgnet.TLObject r12, android.text.Spannable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oya.h(int, java.lang.CharSequence, java.lang.CharSequence, android.text.SpannableStringBuilder, android.text.SpannableStringBuilder, org.telegram.tgnet.TLObject, android.text.Spannable):void");
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        int i;
        lsb lsbVar = this.I;
        lsbVar.setVisibility(0);
        st[] stVarArr = this.J;
        stVarArr[0].setAlpha(1.0f);
        stVarArr[0].e(2131231125, xd6.M0(2131750386, null), false);
        stVarArr[0].setOnClickListener(onClickListener);
        if (onClickListener2 != null) {
            i = 0;
        } else {
            i = 8;
        }
        st stVar = this.K;
        stVar.setVisibility(i);
        stVar.setOnClickListener(onClickListener2);
        stVarArr[1].e(2131231108, xd6.M0(2131750378, null), false);
        stVarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) stVarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        stVarArr[2].setVisibility(8);
        lsbVar.requestLayout();
    }

    public final void l() {
        v86[] v86VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        v86 v86Var;
        int i;
        int i2;
        int i3;
        int i4;
        v86[] v86VarArr2 = this.r;
        if (v86VarArr2 != null && (v86VarArr = this.E) != null && (stargiftattributebackdropArr = this.c0) != null) {
            int v0 = xrb.v0(xrb.j5, this.a);
            for (int i5 = 0; i5 < 2; i5++) {
                v86 v86Var2 = v86VarArr2[i5];
                if (v86Var2 != null && v86VarArr[i5] != null) {
                    if (stargiftattributebackdropArr[Math.min(1, i5)] == null) {
                        i = v0;
                    } else {
                        i = -1;
                    }
                    v86Var2.setTextColor(i);
                    v86 v86Var3 = v86VarArr[i5];
                    if (i5 != 0 && i5 != 2) {
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
                        if (stargiftattributebackdrop == null) {
                            i3 = v0;
                        } else {
                            i3 = stargiftattributebackdrop.text_color | (-16777216);
                        }
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
                        if (stargiftattributebackdrop2 == null) {
                            i4 = v0;
                        } else {
                            i4 = stargiftattributebackdrop2.text_color | (-16777216);
                        }
                        i2 = fn2.f(this.z0, i3, i4);
                    } else {
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[i5];
                        if (stargiftattributebackdrop3 == null) {
                            i2 = v0;
                        } else {
                            i2 = (-16777216) | stargiftattributebackdrop3.text_color;
                        }
                    }
                    v86Var3.setTextColor(i2);
                }
            }
            if (v86VarArr.length > 2 && (v86Var = v86VarArr[2]) != null) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
                if (stargiftattributebackdrop4 != null) {
                    v0 = stargiftattributebackdrop4.text_color | (-16777216);
                }
                v86Var.setTextColor(v0);
            }
        }
    }

    public final void m() {
        boolean z = this.j0;
        st[] stVarArr = this.J;
        if (!z && !this.i0) {
            stVarArr[0].setAlpha(0.5f);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
            spannableStringBuilder.setSpan(new gn2(2131232250, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) xd6.M0(2131750386, null));
            stVarArr[0].e(2131231125, spannableStringBuilder, false);
            return;
        }
        stVarArr[0].setAlpha(1.0f);
        stVarArr[0].e(2131231125, xd6.M0(2131750386, null), false);
    }

    public final void n() {
        this.n0 = hl.O(33.33f) / hl.O(160.0f);
        FrameLayout frameLayout = this.b;
        v86[] v86VarArr = this.r;
        this.l0 = ((((Math.min(v86VarArr[2].getPaint().measureText(v86VarArr[2].getText().toString()), v86VarArr[2].getWidth()) + v86VarArr[2].getWidth()) / 2.0f) + (v86VarArr[2].getX() + (-frameLayout.getLeft()))) + hl.M(24.0f)) - (hl.M(126.67f) / 2.0f);
        this.m0 = (hl.M(124.0f) + (-frameLayout.getTop())) - (hl.M(126.67f) / 2.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ul[] ulVarArr = this.x0;
        ulVarArr[0].a();
        ulVarArr[1].a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ul[] ulVarArr = this.x0;
        ulVarArr[0].b();
        ulVarArr[1].b();
        hl.r(this.p0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.b0.b(2)) {
            n();
            d(this.b0);
        }
    }

    public void setInWallet(boolean z) {
        if (this.i0 == z) {
            return;
        }
        this.i0 = z;
        m();
    }

    public void setPreviewAttributes(wua wuaVar) {
        uxa uxaVar = this.b0;
        if (uxaVar != null && uxaVar.b == 1 && isAttachedToWindow()) {
            hl.r(this.p0);
            ValueAnimator valueAnimator = this.o0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o0 = null;
            }
            int i = 1 - this.y0;
            this.y0 = i;
            de0[] de0VarArr = this.d;
            p59 y = de0VarArr[2 - i].getImageReceiver().y();
            p59 y2 = de0VarArr[this.y0 + 1].getImageReceiver().y();
            if (y2 != null && y != null) {
                y2.O(false, y.o());
            }
            int i2 = this.y0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = wuaVar.a;
            this.c0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, wuaVar.b, true);
            int i3 = this.y0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = wuaVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            h3b.d1(de0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.y0 + 1].document, 160);
            a();
            float f = this.y0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.o0 = ofFloat;
            ofFloat.addUpdateListener(new lya(this, (byte) 0));
            this.o0.addListener(new mya(this, (byte) 3));
            this.o0.setDuration(320L);
            this.o0.setInterpolator(v43.h);
            this.o0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.d0 = new ge0(e1b.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.e0 = new ge0(e1b.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.f0 = new ge0(e1b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.E[1].setTextSize(1, 14.0f);
        this.I.setVisibility(8);
        this.z0 = 0.0f;
        this.y0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.e0.b(), true);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = (TL_stars.starGiftAttributeModel) this.d0.b();
        de0[] de0VarArr = this.d;
        h3b.d1(de0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, 160);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.f0.b();
        this.c0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.d0.f;
        h3b.d1(de0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, 160);
        lqa lqaVar = this.p0;
        hl.r(lqaVar);
        hl.e3(lqaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(oj ojVar) {
        boolean z;
        boolean z2;
        float f;
        boolean l = ojVar.l();
        pj pjVar = ojVar.a;
        this.O = !l;
        v86[] v86VarArr = this.E;
        TextView textView = this.P;
        if (!l) {
            pj pjVar2 = pj.b;
            if (pjVar == pjVar2) {
                z = true;
            } else {
                z = false;
            }
            if (pjVar == pjVar2) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str = "⭐️ " + ((Object) h3b.G0(ojVar.q(), 1.0f, ','));
            if (pjVar == pjVar2) {
                f = 1.3f;
            } else {
                f = 0.9f;
            }
            textView.setText(h3b.s1(xd6.V(null, null, 2131749618, h3b.W0(z2, str, f, null)), z));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.c0[0];
            textView.setBackground(xrb.b0(hl.M(12.0f), fn2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.k0 = true;
            ViewPropertyAnimator duration = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).setListener(new mya(this, (byte) 0)).start();
            v86VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(v43Var).start();
        } else {
            ViewPropertyAnimator duration2 = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            v43 v43Var2 = v43.h;
            duration2.setInterpolator(v43Var2).setListener(new mya(this, (byte) 2)).setListener(new mya(this, (byte) 1)).start();
            v86VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(v43Var2).start();
        }
        boolean z3 = this.O;
        st[] stVarArr = this.J;
        if (z3) {
            stVarArr[2].e(2131231123, xd6.M0(2131750385, null), true);
        } else {
            stVarArr[2].e(2131231124, xd6.M0(2131750399, null), true);
        }
        stVarArr[2].setOnClickListener(this.W);
    }

    public void setShowOptions(boolean z) {
        this.T = z;
        d(this.b0);
    }

    public void setStatusPill(CharSequence charSequence) {
        this.h0 = charSequence;
    }

    public void setWalletCard(boolean z) {
        int i;
        int i2;
        st stVar = this.J[1];
        if (z) {
            i = 2131231100;
            i2 = 2131742744;
        } else {
            i = 2131231097;
            i2 = 2131742752;
        }
        stVar.e(i, xd6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        float f;
        st stVar = this.J[1];
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        stVar.setAlpha(f);
    }

    public void setWearPreview(TLObject tLObject) {
        String lowerCase;
        String str;
        String str2;
        if (tLObject instanceof TLRPC.User) {
            str2 = jfc.r((TLRPC.User) tLObject);
            str = xd6.M0(2131747545, null);
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str3 = chat.title;
            boolean V = gd2.V(chat);
            int i = chat.participants_count;
            if (V) {
                if (i > 1) {
                    lowerCase = xd6.H(',', "Subscribers", i);
                } else {
                    lowerCase = xd6.M0(2131751347, null);
                }
            } else if (i > 1) {
                lowerCase = xd6.H(',', "Members", i);
            } else {
                lowerCase = xd6.M0(2131754872, null).toLowerCase();
            }
            str = lowerCase;
            str2 = str3;
        } else {
            return;
        }
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.k(tLObject);
        this.M.g(tLObject, rb0Var);
        this.r[2].setText(str2);
        this.E[2].setText(str);
        n();
        d(this.b0);
    }

    public void k(int i) {
    }
}
