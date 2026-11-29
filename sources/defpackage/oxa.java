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
public class oxa extends FrameLayout {
    public float A0;
    public ValueAnimator B0;
    public final RectF C0;
    public s2b D0;
    public final n86[] E;
    public final int[] E0;
    public final LinearLayout.LayoutParams[] F;
    public final int[] F0;
    public final cy4[] G;
    public final int[] G0;
    public final TextPaint H;
    public final qrb I;
    public final su[] J;
    public final su K;
    public final FrameLayout L;
    public final df0 M;
    public final rwa N;
    public boolean O;
    public final TextView P;
    public final ImageView Q;
    public final ImageView R;
    public final ImageView S;
    public boolean T;
    public Boolean U;
    public final View.OnClickListener V;
    public final View.OnClickListener W;
    public final wqb a;
    public final View.OnClickListener a0;
    public final FrameLayout b;
    public uwa b0;
    public final hxa c;
    public final TL_stars.starGiftAttributeBackdrop[] c0;
    public final df0[] d;
    public gf0 d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public gf0 e0;
    public final LinearLayout[] f;
    public gf0 f0;
    public boolean g0;
    public final FrameLayout.LayoutParams[] h;
    public CharSequence h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public float m0;
    public final mz4 n;
    public float n0;
    public ValueAnimator o0;
    public final mma p0;
    public final Paint[] q0;
    public final n86[] r;
    public final RadialGradient[] r0;
    public final n86 s;
    public final Matrix[] s0;
    public RadialGradient t0;
    public final Matrix u0;
    public final Paint v0;
    public final TextView w;
    public final TL_stars.starGiftAttributePattern[] w0;
    public int x;
    public final um[] x0;
    public final FrameLayout y;
    public int y0;
    public float z0;

    public oxa(Context context, wqb wqbVar, Runnable runnable, View.OnClickListener onClickListener, cua cuaVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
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
        su[] suVarArr;
        int i5;
        this.d = new df0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new n86[5];
        this.E = new n86[5];
        this.F = new LinearLayout.LayoutParams[5];
        this.G = new cy4[5];
        this.b0 = new uwa(0, 0);
        this.c0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.p0 = new mma(this, (byte) 12);
        this.q0 = new Paint[3];
        this.r0 = new RadialGradient[3];
        this.s0 = new Matrix[3];
        this.u0 = new Matrix();
        int i6 = 1;
        this.v0 = new Paint(1);
        int i7 = 2;
        this.w0 = new TL_stars.starGiftAttributePattern[2];
        this.x0 = new um[2];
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
            um[] umVarArr = this.x0;
            f = 28.0f;
            if (i9 >= umVarArr.length) {
                break;
            }
            umVarArr[i9] = new um(hm.L(28.0f), this);
            i9++;
        }
        this.A0 = 1.0f;
        this.C0 = new RectF();
        this.E0 = new int[12];
        this.F0 = new int[12];
        this.G0 = new int[12];
        this.a = wqbVar;
        this.V = onClickListener4;
        this.W = onClickListener5;
        this.a0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i10 = 0;
        while (true) {
            df0[] df0VarArr = this.d;
            float f6 = 0.0f;
            f2 = f;
            if (i10 >= df0VarArr.length) {
                break;
            }
            df0VarArr[i10] = new av4(context, (byte) 1);
            this.d[i10].setLayerNum(6660);
            if (i10 > 0) {
                this.d[i10].getImageReceiver().t1 = (short) 1;
            }
            this.b.addView(this.d[i10], dve.e(-1, -1, 119));
            df0 df0Var = this.d[i10];
            if (i10 == 0) {
                f6 = 1.0f;
            }
            df0Var.setAlpha(f6);
            i10++;
            f = f2;
        }
        n86 n86Var = new n86(context, null);
        this.s = n86Var;
        n86Var.setTextSize(1, 12.0f);
        n86Var.setGravity(17);
        asb.X(n86Var, brb.G6, wqbVar);
        asb.G(n86Var, brb.Xc, wqbVar);
        n86Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new kxa(this, (byte) 0));
        s1f.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setLinkTextColor(-1);
        textView.setPadding(hm.L(7.0f), 0, hm.L(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(hm.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        s1f.a(textView2);
        qrb qrbVar = new qrb((byte) 18, context, this);
        this.I = qrbVar;
        qrbVar.setOrientation(0);
        this.J = new su[3];
        int i11 = 0;
        while (true) {
            su[] suVarArr2 = this.J;
            if (i11 >= suVarArr2.length) {
                break;
            }
            suVarArr2[i11] = new su(context);
            if (i11 != 0) {
                if (i11 != i6) {
                    if (i11 != i7) {
                        i4 = i6;
                    } else {
                        i4 = i6;
                        this.J[i11].e(2131231172, nd6.M0(2131750367, null), false);
                        this.J[i11].setOnClickListener(onClickListener4);
                    }
                } else {
                    i4 = i6;
                    this.J[i11].e(2131231106, nd6.M0(2131750354, null), false);
                    this.J[i11].setOnClickListener(onClickListener3);
                }
            } else {
                i4 = i6;
                this.J[i11].e(2131231123, nd6.M0(2131750362, null), false);
                this.J[i11].setOnClickListener(onClickListener2);
            }
            this.J[i11].setBackground(brb.Z(0, 285212671, 16, 16));
            s1f.b(this.J[i11], 0.075f, 1.5f);
            qrb qrbVar2 = this.I;
            su suVar = this.J[i11];
            if (i11 != suVarArr.length - 1) {
                i5 = 11;
            } else {
                i5 = 0;
            }
            qrbVar2.addView(suVar, dve.q(0, 56, 1.0f, 119, 0, 0, i5, 0));
            i11++;
            i6 = i4;
            i7 = 2;
        }
        su suVar2 = new su(context);
        this.K = suVar2;
        suVar2.e(2131231096, nd6.M0(2131742727, null), false);
        suVar2.setBackground(brb.Z(0, 285212671, 16, 16));
        s1f.b(suVar2, 0.075f, 1.5f);
        suVar2.setVisibility(8);
        this.I.addView(suVar2, i6, dve.q(0, 56, 1.0f, 119, 0, 0, 11, 0));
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
                this.f[i12].addView(frameLayout, dve.r(-1, 144, 119));
                df0 df0Var2 = new df0(context);
                this.M = df0Var2;
                df0Var2.setRoundRadius(hm.L(41.0f));
                frameLayout.addView(df0Var2, dve.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i12] = new n86(context, null);
                this.r[i12].setTextColor(-1);
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(hm.o());
                this.r[i12].setSingleLine();
                n86 n86Var2 = this.r[i12];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                n86Var2.setEllipsize(truncateAt);
                this.r[i12].setGravity(17);
                frameLayout.addView(this.r[i12], dve.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.E[i12] = new n86(context, null);
                this.E[i12].setTextColor(brb.v0(brb.j5, wqbVar));
                this.E[i12].setTextSize(1, 14.0f);
                asb.G(this.E[i12], brb.Xc, wqbVar);
                this.E[i12].setLineSpacing(hm.L(2.0f), 1.0f);
                this.E[i12].setDisablePaddingsOffsetY(true);
                this.E[i12].setSingleLine();
                this.E[i12].setGravity(17);
                this.E[i12].setEllipsize(truncateAt);
                frameLayout.addView(this.E[i12], dve.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i12 == 4) {
                rwa rwaVar = new rwa(context, wqbVar);
                this.N = rwaVar;
                this.f[i12].addView(rwaVar, dve.o(-1, -2));
                View view = this.f[i12];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = dve.d(-1, -2.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i12] = d;
                addView(view, d);
                i12++;
            } else {
                this.r[i12] = new n86(context, null);
                n86[] n86VarArr = this.r;
                if (i12 == 3) {
                    n86VarArr[i12].setTextColor(-1);
                } else {
                    n86VarArr[i12].setTextColor(brb.v0(brb.j5, wqbVar));
                }
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(hm.o());
                this.r[i12].setGravity(17);
                LinearLayout linearLayout = this.f[i12];
                n86 n86Var3 = this.r[i12];
                if (i12 == 3) {
                    i = 10;
                } else {
                    i = 0;
                }
                linearLayout.addView(n86Var3, dve.t(-1, -2, 17, 24, i, 24, 0));
                if (i12 == 0) {
                    this.f[i12].addView(this.s, dve.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i12].addView(this.w, dve.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.E[i12] = new n86(context, null);
                    n86[] n86VarArr2 = this.E;
                    if (i12 == 3) {
                        n86VarArr2[i12].setTextColor(brb.p1(0.75f, -1));
                    } else {
                        n86VarArr2[i12].setTextColor(brb.v0(brb.j5, wqbVar));
                    }
                    this.E[i12].setTextSize(1, 14.0f);
                    this.E[i12].setGravity(17);
                    asb.G(this.E[i12], brb.Xc, wqbVar);
                    this.E[i12].setLineSpacing(hm.L(2.0f), 1.0f);
                    this.E[i12].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.E[i12], dve.e(-2, -2, 17));
                    this.y.addView(this.P, dve.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout2 = this.f[i12];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
                    if (i12 == 3) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    LinearLayout.LayoutParams t = dve.t(-1, -2, 17, 24, 0, 24, i3);
                    layoutParamsArr2[i12] = t;
                    linearLayout2.addView(frameLayout2, t);
                } else {
                    this.E[i12] = new n86(context, null);
                    n86[] n86VarArr3 = this.E;
                    if (i12 == 3) {
                        n86VarArr3[i12].setTextColor(brb.p1(0.75f, -1));
                    } else {
                        n86VarArr3[i12].setTextColor(brb.v0(brb.j5, wqbVar));
                    }
                    this.E[i12].setTextSize(1, 14.0f);
                    this.E[i12].setGravity(17);
                    asb.G(this.E[i12], brb.Xc, wqbVar);
                    this.E[i12].setLineSpacing(hm.L(2.0f), 1.0f);
                    this.E[i12].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout3 = this.f[i12];
                    n86 n86Var4 = this.E[i12];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.F;
                    if (i12 == 3) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    LinearLayout.LayoutParams t2 = dve.t(-1, -2, 17, 24, 0, 24, i2);
                    layoutParamsArr3[i12] = t2;
                    linearLayout3.addView(n86Var4, t2);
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
                layoutParams.topMargin = hm.L(f4);
                this.G[i12] = new cy4(context);
                this.G[i12].setVisibility(8);
                this.G[i12].setPadding(hm.L(30.0f), hm.L(2.0f), hm.L(30.0f), hm.L(2.0f));
                if (i12 == 0) {
                    this.H = this.G[i12].getTextPaint();
                }
                this.f[i12].addView(this.G[i12], dve.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i12 == 0) {
                this.f[i12].addView(this.I, dve.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i12];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            if (i12 == 2) {
                f5 = 32.0f;
            } else {
                f5 = 170.0f;
            }
            ViewGroup.LayoutParams d2 = dve.d(-1, -2.0f, 119, 16.0f, f5, 16.0f, 0.0f);
            layoutParamsArr4[i12] = d2;
            addView(view2, d2);
            i12++;
        }
        addView(this.b, dve.d(160, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        hxa hxaVar = new hxa(context);
        this.c = hxaVar;
        addView(hxaVar, dve.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setBackground(brb.K(hm.L(f2), 620756991));
        imageView.setImageResource(2131232102);
        s1f.a(imageView);
        addView(imageView, dve.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new lm3(runnable, (byte) 7));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.R = imageView2;
        imageView2.setImageResource(2131231114);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(brb.f0(553648127, 1, -1));
        s1f.a(imageView2);
        if (cuaVar != null) {
            addView(imageView2, dve.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(cuaVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.S = imageView3;
        imageView3.setContentDescription(nd6.M0(2131754874, null));
        imageView3.setImageResource(2131231754);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(brb.f0(553648127, 1, -1));
        s1f.a(imageView3);
        addView(imageView3, dve.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        mz4 mz4Var = new mz4(context);
        this.n = mz4Var;
        mz4Var.b(nd6.M0(2131749667, null), true);
        oz4 oz4Var = mz4Var.a;
        if (oz4Var.w == null) {
            s2b s2bVar = new s2b(2, 12);
            oz4Var.w = s2bVar;
            s2bVar.h = 5.0f;
        }
        oz4Var.g();
        mz4Var.setScaleX(1.2f);
        mz4Var.setScaleY(1.2f);
        addView(mz4Var, dve.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        mz4Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.B0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new lxa(this, (byte) 1));
        this.B0.addListener(new mxa(this, (byte) 4));
        this.B0.setDuration(320L);
        this.B0.setInterpolator(r53.g);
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
                i2 = co2.l(co2.p(co2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
            }
            if (this.z0 < 1.0f && stargiftattributebackdropArr[1] != null) {
                paintArr[1].setAlpha((int) ((1.0f - this.z0) * this.b0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                return co2.l(co2.p(co2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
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
            i2 = co2.l(co2.p(co2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
        }
        if (this.z0 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.b0.a(1) * 255.0f * this.z0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[2];
            return co2.l(co2.p(co2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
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
        int f5 = co2.f(this.z0, i, i2);
        um[] umVarArr = this.x0;
        umVarArr[1].k(Integer.valueOf(f5));
        sta.a(canvas, 0, umVarArr[1], f3, f4, this.b0.a(1), this.A0);
        canvas.restore();
    }

    public void d(defpackage.uwa r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oxa.d(uwa):void");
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
        oxa oxaVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        hxa hxaVar;
        float max2;
        su suVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float L = hm.L(80.0f) + hm.U1(this.b0.a(1), hm.L(8.0f), hm.L(24.0f));
        uwa uwaVar = this.b0;
        if ((uwaVar.b(0) && uwaVar.b(2)) || ((uwaVar.b(2) && uwaVar.b(3)) || (uwaVar.b(3) && uwaVar.b(0)))) {
            max = 1.0f;
        } else {
            max = Math.max(uwaVar.a(0), Math.max(uwaVar.a(2), uwaVar.a(3)));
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
                matrixArr[0].postTranslate(width, L);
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
            f2 = L;
            int b = b(f, f2, getWidth(), realHeight, canvas);
            realHeight = realHeight;
            k(b);
        } else {
            f = width;
            f2 = L;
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
                iArr6[i3] = co2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i3] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i3++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        hxa hxaVar2 = this.c;
        if (hxaVar2.s == null && hxaVar2.w == null && hxaVar2.x == null) {
            oxaVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            hxaVar = hxaVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            bxa bxaVar = hxaVar2.s;
            float f10 = hxaVar2.y;
            int[] iArr7 = this.F0;
            int[] iArr8 = this.E0;
            int[] iArr9 = this.G0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            oxaVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            hxaVar2.a(canvas2, bxaVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            hxaVar2.a(canvas2, hxaVar2.w, hxaVar2.E, width2, realHeight, iArr7, iArr8, iArr9);
            hxaVar2.a(canvas2, hxaVar2.x, hxaVar2.F, width2, realHeight, iArr7, iArr8, iArr9);
            hxaVar = hxaVar2;
            oxaVar.invalidate();
        }
        if (i2 > 0 && stargiftattributebackdropArr[0] != null) {
            int i4 = iArr3[iArr3.length / 2];
            uwa uwaVar2 = oxaVar.b0;
            if (uwaVar2.b(0) && uwaVar2.b(3)) {
                max2 = 1.0f;
            } else {
                max2 = Math.max(uwaVar2.a(0), uwaVar2.a(3));
            }
            int i5 = (max2 > f7 ? 1 : (max2 == f7 ? 0 : -1));
            um[] umVarArr = oxaVar.x0;
            if (i5 > 0) {
                canvas2.save();
                canvas2.translate(f4, f3);
                umVarArr[0].k(Integer.valueOf(i4));
                float f11 = realHeight;
                sta.a(canvas, 0, umVarArr[0], oxaVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (oxaVar.b0.a(2) > f7) {
                canvas.save();
                umVarArr[0].k(Integer.valueOf(i4));
                float f12 = realHeight;
                RectF rectF = hm.P;
                LinearLayout[] linearLayoutArr = oxaVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = oxaVar.L;
                float x2 = frameLayout.getX() + x;
                df0 df0Var = oxaVar.M;
                rectF.set(df0Var.getX() + x2, df0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), df0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + df0Var.getWidth(), df0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + df0Var.getHeight());
                sta.c(canvas, umVarArr[0], oxaVar.getWidth(), f12 * 0.7f, 1.0f, rectF, oxaVar.b0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i6 = 0;
            while (true) {
                su[] suVarArr = oxaVar.J;
                if (i6 > suVarArr.length) {
                    break;
                }
                if (i6 < suVarArr.length) {
                    suVar = suVarArr[i6];
                } else {
                    suVar = oxaVar.K;
                }
                int[] iArr10 = iArr2;
                if (brb.F1(suVar.getBackground(), iArr10[Utilities.j(Math.round((((suVar.getWidth() / f8) + suVar.getX()) / oxaVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    suVar.invalidate();
                }
                i6++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i7 = iArr11[iArr11.length / 2];
            int i8 = iArr12[iArr12.length / 2];
            TextView textView = oxaVar.w;
            if (textView != null && oxaVar.x != i7) {
                oxaVar.x = i7;
                textView.setTextColor(i7);
                brb.F1(textView.getBackground(), i8, false);
            }
            if (hxaVar.s != null || hxaVar.w != null || hxaVar.x != null) {
                oxaVar.E[0].setTextColor(i7);
            }
            if (oxaVar.b0.a(2) > f7) {
                if (oxaVar.D0 == null) {
                    oxaVar.D0 = new s2b(i, 12);
                }
                FrameLayout frameLayout2 = oxaVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = oxaVar.C0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                oxaVar.D0.g(rectF2);
                oxaVar.D0.d();
                oxaVar.D0.a(canvas2, brb.p1(oxaVar.b0.a(2), -1));
                oxaVar.invalidate();
            }
        }
        if (oxaVar.b0.a(1) > f7) {
            oxaVar.c(f4, f3, oxaVar.getWidth(), oxaVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, hm.L(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.r0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, hm.L(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oxa.f(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean):void");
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
        int L;
        int measuredHeight;
        boolean d = this.b0.d(0);
        float f = 10.0f;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            if (stargiftattributebackdropArr[0] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[0].getMeasuredHeight() + hm.L(160.0f) + hm.L(f);
        } else if (this.b0.d(1)) {
            if (stargiftattributebackdropArr[1] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[1].getMeasuredHeight() + hm.L(160.0f) + hm.L(f);
        } else {
            if (this.b0.d(2)) {
                L = hm.L(64.0f);
                measuredHeight = linearLayoutArr[2].getMeasuredHeight();
            } else if (this.b0.d(3)) {
                L = hm.L(160.0f);
                measuredHeight = linearLayoutArr[3].getMeasuredHeight();
            } else if (!this.b0.d(4)) {
                return 0;
            } else {
                rwa rwaVar = this.N;
                if (rwaVar.getMeasuredHeight() > 0) {
                    return rwaVar.getMeasuredHeight();
                }
                return hm.L(550.0f);
            }
            return measuredHeight + L;
        }
    }

    public float getRealHeight() {
        float f;
        float f2;
        int L;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        float f3 = 10.0f;
        if (stargiftattributebackdropArr[0] != null) {
            f = 24.0f;
        } else {
            f = 10.0f;
        }
        int L2 = hm.L(160.0f) + hm.L(f);
        LinearLayout[] linearLayoutArr = this.f;
        float a = (this.b0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + L2)) + 0.0f;
        if (stargiftattributebackdropArr[1] != null) {
            f2 = 24.0f;
        } else {
            f2 = 10.0f;
        }
        int L3 = hm.L(160.0f) + hm.L(f2);
        float a2 = (this.b0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + hm.L(64.0f))) + (this.b0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + L3)) + a;
        if (stargiftattributebackdropArr[0] != null) {
            f3 = 24.0f;
        }
        int L4 = hm.L(f3);
        float a3 = (this.b0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + hm.L(160.0f) + L4)) + a2;
        rwa rwaVar = this.N;
        if (rwaVar.getMeasuredHeight() > 0) {
            L = rwaVar.getMeasuredHeight();
        } else {
            L = hm.L(550.0f);
        }
        return (this.b0.a(4) * L) + a3;
    }

    public TL_stars.starGiftAttributeBackdrop getUpgradeBackdropAttribute() {
        int i = (this.z0 > 0.5f ? 1 : (this.z0 == 0.5f ? 0 : -1));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.c0;
        if (i > 0) {
            return stargiftattributebackdropArr[2];
        }
        return stargiftattributebackdropArr[1];
    }

    public df0 getUpgradeImageView() {
        int i = (this.z0 > 0.5f ? 1 : (this.z0 == 0.5f ? 0 : -1));
        df0[] df0VarArr = this.d;
        if (i > 0) {
            return df0VarArr[2];
        }
        return df0VarArr[1];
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oxa.h(int, java.lang.CharSequence, java.lang.CharSequence, android.text.SpannableStringBuilder, android.text.SpannableStringBuilder, org.telegram.tgnet.TLObject, android.text.Spannable):void");
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        int i;
        qrb qrbVar = this.I;
        qrbVar.setVisibility(0);
        su[] suVarArr = this.J;
        suVarArr[0].setAlpha(1.0f);
        suVarArr[0].e(2131231123, nd6.M0(2131750362, null), false);
        suVarArr[0].setOnClickListener(onClickListener);
        if (onClickListener2 != null) {
            i = 0;
        } else {
            i = 8;
        }
        su suVar = this.K;
        suVar.setVisibility(i);
        suVar.setOnClickListener(onClickListener2);
        suVarArr[1].e(2131231106, nd6.M0(2131750354, null), false);
        suVarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) suVarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        suVarArr[2].setVisibility(8);
        qrbVar.requestLayout();
    }

    public final void l() {
        n86[] n86VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        n86 n86Var;
        int i;
        int i2;
        int i3;
        int i4;
        n86[] n86VarArr2 = this.r;
        if (n86VarArr2 != null && (n86VarArr = this.E) != null && (stargiftattributebackdropArr = this.c0) != null) {
            int v0 = brb.v0(brb.j5, this.a);
            for (int i5 = 0; i5 < 2; i5++) {
                n86 n86Var2 = n86VarArr2[i5];
                if (n86Var2 != null && n86VarArr[i5] != null) {
                    if (stargiftattributebackdropArr[Math.min(1, i5)] == null) {
                        i = v0;
                    } else {
                        i = -1;
                    }
                    n86Var2.setTextColor(i);
                    n86 n86Var3 = n86VarArr[i5];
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
                        i2 = co2.f(this.z0, i3, i4);
                    } else {
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[i5];
                        if (stargiftattributebackdrop3 == null) {
                            i2 = v0;
                        } else {
                            i2 = (-16777216) | stargiftattributebackdrop3.text_color;
                        }
                    }
                    n86Var3.setTextColor(i2);
                }
            }
            if (n86VarArr.length > 2 && (n86Var = n86VarArr[2]) != null) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
                if (stargiftattributebackdrop4 != null) {
                    v0 = stargiftattributebackdrop4.text_color | (-16777216);
                }
                n86Var.setTextColor(v0);
            }
        }
    }

    public final void m() {
        boolean z = this.j0;
        su[] suVarArr = this.J;
        if (!z && !this.i0) {
            suVarArr[0].setAlpha(0.5f);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
            spannableStringBuilder.setSpan(new do2(2131232248, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) nd6.M0(2131750362, null));
            suVarArr[0].e(2131231123, spannableStringBuilder, false);
            return;
        }
        suVarArr[0].setAlpha(1.0f);
        suVarArr[0].e(2131231123, nd6.M0(2131750362, null), false);
    }

    public final void n() {
        this.n0 = hm.N(33.33f) / hm.N(160.0f);
        FrameLayout frameLayout = this.b;
        n86[] n86VarArr = this.r;
        this.l0 = ((((Math.min(n86VarArr[2].getPaint().measureText(n86VarArr[2].getText().toString()), n86VarArr[2].getWidth()) + n86VarArr[2].getWidth()) / 2.0f) + (n86VarArr[2].getX() + (-frameLayout.getLeft()))) + hm.L(24.0f)) - (hm.L(126.67f) / 2.0f);
        this.m0 = (hm.L(124.0f) + (-frameLayout.getTop())) - (hm.L(126.67f) / 2.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        um[] umVarArr = this.x0;
        umVarArr[0].a();
        umVarArr[1].a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        um[] umVarArr = this.x0;
        umVarArr[0].b();
        umVarArr[1].b();
        hm.r(this.p0);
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

    public void setPreviewAttributes(xta xtaVar) {
        uwa uwaVar = this.b0;
        if (uwaVar != null && uwaVar.b == 1 && isAttachedToWindow()) {
            hm.r(this.p0);
            ValueAnimator valueAnimator = this.o0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o0 = null;
            }
            int i = 1 - this.y0;
            this.y0 = i;
            df0[] df0VarArr = this.d;
            q49 y = df0VarArr[2 - i].getImageReceiver().y();
            q49 y2 = df0VarArr[this.y0 + 1].getImageReceiver().y();
            if (y2 != null && y != null) {
                y2.O(false, y.o());
            }
            int i2 = this.y0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = xtaVar.a;
            this.c0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, xtaVar.b, true);
            int i3 = this.y0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = xtaVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            h2b.e1(df0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.y0 + 1].document, 160);
            a();
            float f = this.y0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.o0 = ofFloat;
            ofFloat.addUpdateListener(new lxa(this, (byte) 0));
            this.o0.addListener(new mxa(this, (byte) 3));
            this.o0.setDuration(320L);
            this.o0.setInterpolator(r53.h);
            this.o0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.d0 = new gf0(e0b.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.e0 = new gf0(e0b.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.f0 = new gf0(e0b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.E[1].setTextSize(1, 14.0f);
        this.I.setVisibility(8);
        this.z0 = 0.0f;
        this.y0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.e0.b(), true);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = (TL_stars.starGiftAttributeModel) this.d0.b();
        df0[] df0VarArr = this.d;
        h2b.e1(df0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, 160);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.f0.b();
        this.c0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.d0.f;
        h2b.e1(df0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, 160);
        mma mmaVar = this.p0;
        hm.r(mmaVar);
        hm.d3(mmaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(ok okVar) {
        boolean z;
        boolean z2;
        float f;
        boolean l = okVar.l();
        pk pkVar = okVar.a;
        this.O = !l;
        n86[] n86VarArr = this.E;
        TextView textView = this.P;
        if (!l) {
            pk pkVar2 = pk.b;
            if (pkVar == pkVar2) {
                z = true;
            } else {
                z = false;
            }
            if (pkVar == pkVar2) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str = "⭐️ " + ((Object) h2b.H0(okVar.q(), 1.0f, ','));
            if (pkVar == pkVar2) {
                f = 1.3f;
            } else {
                f = 0.9f;
            }
            textView.setText(h2b.t1(nd6.V(null, null, 2131749594, h2b.X0(z2, str, f, null)), z));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.c0[0];
            textView.setBackground(brb.b0(hm.L(12.0f), co2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.k0 = true;
            ViewPropertyAnimator duration = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).setListener(new mxa(this, (byte) 0)).start();
            n86VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(r53Var).start();
        } else {
            ViewPropertyAnimator duration2 = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            r53 r53Var2 = r53.h;
            duration2.setInterpolator(r53Var2).setListener(new mxa(this, (byte) 2)).setListener(new mxa(this, (byte) 1)).start();
            n86VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(r53Var2).start();
        }
        boolean z3 = this.O;
        su[] suVarArr = this.J;
        if (z3) {
            suVarArr[2].e(2131231121, nd6.M0(2131750361, null), true);
        } else {
            suVarArr[2].e(2131231122, nd6.M0(2131750375, null), true);
        }
        suVarArr[2].setOnClickListener(this.W);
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
        su suVar = this.J[1];
        if (z) {
            i = 2131231098;
            i2 = 2131742720;
        } else {
            i = 2131231095;
            i2 = 2131742728;
        }
        suVar.e(i, nd6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        float f;
        su suVar = this.J[1];
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        suVar.setAlpha(f);
    }

    public void setWearPreview(TLObject tLObject) {
        String lowerCase;
        String str;
        String str2;
        if (tLObject instanceof TLRPC.User) {
            str2 = nec.r((TLRPC.User) tLObject);
            str = nd6.M0(2131747521, null);
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str3 = chat.title;
            boolean V = de2.V(chat);
            int i = chat.participants_count;
            if (V) {
                if (i > 1) {
                    lowerCase = nd6.H(',', "Subscribers", i);
                } else {
                    lowerCase = nd6.M0(2131751323, null);
                }
            } else if (i > 1) {
                lowerCase = nd6.H(',', "Members", i);
            } else {
                lowerCase = nd6.M0(2131754872, null).toLowerCase();
            }
            str = lowerCase;
            str2 = str3;
        } else {
            return;
        }
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(tLObject);
        this.M.g(tLObject, rc0Var);
        this.r[2].setText(str2);
        this.E[2].setText(str);
        n();
        d(this.b0);
    }

    public void k(int i) {
    }
}
