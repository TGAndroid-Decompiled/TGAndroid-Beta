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
public class r4b extends FrameLayout {
    public float A0;
    public float B0;
    public ValueAnimator C0;
    public final RectF D0;
    public final id6[] E;
    public x9b E0;
    public final LinearLayout.LayoutParams[] F;
    public final int[] F0;
    public final f25[] G;
    public final int[] G0;
    public final TextPaint H;
    public final int[] H0;
    public final uyb I;
    public final q4b[] J;
    public final q4b K;
    public final FrameLayout L;
    public final mf0 M;
    public final t3b N;
    public boolean O;
    public boolean P;
    public final TextView Q;
    public final ImageView R;
    public final ImageView S;
    public final ImageView T;
    public boolean U;
    public Boolean V;
    public final View.OnClickListener W;
    public final cyb a;
    public final View.OnClickListener a0;
    public final FrameLayout b;
    public final View.OnClickListener b0;
    public final j4b c;
    public w3b c0;
    public final mf0[] d;
    public final TL_stars.starGiftAttributeBackdrop[] d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public pf0 e0;
    public final LinearLayout[] f;
    public pf0 f0;
    public pf0 g0;
    public final FrameLayout.LayoutParams[] h;
    public boolean h0;
    public CharSequence i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public float m0;
    public final n35 n;
    public float n0;
    public float o0;
    public ValueAnimator p0;
    public final bfa q0;
    public final id6[] r;
    public final Paint[] r0;
    public final id6 s;
    public final RadialGradient[] s0;
    public final Matrix[] t0;
    public RadialGradient u0;
    public final Matrix v0;
    public final TextView w;
    public final Paint w0;
    public int x;
    public final TL_stars.starGiftAttributePattern[] x0;
    public final FrameLayout y;
    public final om[] y0;
    public int z0;

    public r4b(Context context, cyb cybVar, Runnable runnable, View.OnClickListener onClickListener, b1b b1bVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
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
        q4b[] q4bVarArr;
        int i5;
        this.d = new mf0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new id6[5];
        this.E = new id6[5];
        this.F = new LinearLayout.LayoutParams[5];
        this.G = new f25[5];
        this.c0 = new w3b(0, 0);
        this.d0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.q0 = new bfa(this, (byte) 27);
        this.r0 = new Paint[3];
        this.s0 = new RadialGradient[3];
        this.t0 = new Matrix[3];
        this.v0 = new Matrix();
        int i6 = 1;
        this.w0 = new Paint(1);
        int i7 = 2;
        this.x0 = new TL_stars.starGiftAttributePattern[2];
        this.y0 = new om[2];
        int i8 = 0;
        while (true) {
            Paint[] paintArr = this.r0;
            if (i8 >= paintArr.length) {
                break;
            }
            paintArr[i8] = new Paint(1);
            i8++;
        }
        int i9 = 0;
        while (true) {
            om[] omVarArr = this.y0;
            f = 28.0f;
            if (i9 >= omVarArr.length) {
                break;
            }
            omVarArr[i9] = new om(bm.M(28.0f), this);
            i9++;
        }
        this.B0 = 1.0f;
        this.D0 = new RectF();
        this.F0 = new int[12];
        this.G0 = new int[12];
        this.H0 = new int[12];
        this.a = cybVar;
        this.W = onClickListener4;
        this.a0 = onClickListener5;
        this.b0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i10 = 0;
        while (true) {
            mf0[] mf0VarArr = this.d;
            float f6 = 0.0f;
            f2 = f;
            if (i10 >= mf0VarArr.length) {
                break;
            }
            mf0VarArr[i10] = new by4(context, (byte) 1);
            this.d[i10].setLayerNum(6660);
            if (i10 > 0) {
                this.d[i10].getImageReceiver().t1 = (short) 1;
            }
            this.b.addView(this.d[i10], l3f.e(-1, -1, 119));
            mf0 mf0Var = this.d[i10];
            if (i10 == 0) {
                f6 = 1.0f;
            }
            mf0Var.setAlpha(f6);
            i10++;
            f = f2;
        }
        id6 id6Var = new id6(context, null);
        this.s = id6Var;
        id6Var.setTextSize(1, 12.0f);
        id6Var.setGravity(17);
        izb.X(id6Var, gyb.A6, cybVar);
        izb.G(id6Var, gyb.Rc, cybVar);
        id6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new m4b(this, (byte) 0));
        v9f.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setLinkTextColor(-1);
        textView.setPadding(bm.M(7.0f), 0, bm.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.Q = textView2;
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(bm.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        v9f.a(textView2);
        uyb uybVar = new uyb((byte) 17, context, this);
        this.I = uybVar;
        uybVar.setOrientation(0);
        this.J = new q4b[3];
        int i11 = 0;
        while (true) {
            q4b[] q4bVarArr2 = this.J;
            if (i11 >= q4bVarArr2.length) {
                break;
            }
            q4bVarArr2[i11] = new q4b(context);
            if (i11 != 0) {
                if (i11 != i6) {
                    if (i11 != i7) {
                        i4 = i6;
                    } else {
                        i4 = i6;
                        this.J[i11].a(2131231174, ki6.M0(2131750389, null), false);
                        this.J[i11].setOnClickListener(onClickListener4);
                    }
                } else {
                    i4 = i6;
                    this.J[i11].a(2131231108, ki6.M0(2131750376, null), false);
                    this.J[i11].setOnClickListener(onClickListener3);
                }
            } else {
                i4 = i6;
                this.J[i11].a(2131231125, ki6.M0(2131750384, null), false);
                this.J[i11].setOnClickListener(onClickListener2);
            }
            this.J[i11].setBackground(gyb.W(0, 285212671, 16, 16));
            v9f.b(this.J[i11], 0.075f, 1.5f);
            uyb uybVar2 = this.I;
            q4b q4bVar = this.J[i11];
            if (i11 != q4bVarArr.length - 1) {
                i5 = 11;
            } else {
                i5 = 0;
            }
            uybVar2.addView(q4bVar, l3f.q(0, 56, 1.0f, 119, 0, 0, i5, 0));
            i11++;
            i6 = i4;
            i7 = 2;
        }
        q4b q4bVar2 = new q4b(context);
        this.K = q4bVar2;
        q4bVar2.a(2131231098, ki6.M0(2131742661, null), false);
        q4bVar2.setBackground(gyb.W(0, 285212671, 16, 16));
        v9f.b(q4bVar2, 0.075f, 1.5f);
        q4bVar2.setVisibility(8);
        this.I.addView(q4bVar2, i6, l3f.q(0, 56, 1.0f, 119, 0, 0, 11, 0));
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
                this.f[i12].addView(frameLayout, l3f.r(-1, 144, 119));
                mf0 mf0Var2 = new mf0(context);
                this.M = mf0Var2;
                mf0Var2.setRoundRadius(bm.M(41.0f));
                frameLayout.addView(mf0Var2, l3f.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i12] = new id6(context, null);
                this.r[i12].setTextColor(-1);
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(bm.o());
                this.r[i12].setSingleLine();
                id6 id6Var2 = this.r[i12];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                id6Var2.setEllipsize(truncateAt);
                this.r[i12].setGravity(17);
                frameLayout.addView(this.r[i12], l3f.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.E[i12] = new id6(context, null);
                this.E[i12].setTextColor(gyb.u0(gyb.d5, cybVar));
                this.E[i12].setTextSize(1, 14.0f);
                izb.G(this.E[i12], gyb.Rc, cybVar);
                this.E[i12].setLineSpacing(bm.M(2.0f), 1.0f);
                this.E[i12].setDisablePaddingsOffsetY(true);
                this.E[i12].setSingleLine();
                this.E[i12].setGravity(17);
                this.E[i12].setEllipsize(truncateAt);
                frameLayout.addView(this.E[i12], l3f.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i12 == 4) {
                t3b t3bVar = new t3b(context, cybVar);
                this.N = t3bVar;
                this.f[i12].addView(t3bVar, l3f.o(-1, -2));
                View view = this.f[i12];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = l3f.d(-1, -2.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i12] = d;
                addView(view, d);
                i12++;
            } else {
                this.r[i12] = new id6(context, null);
                id6[] id6VarArr = this.r;
                if (i12 == 3) {
                    id6VarArr[i12].setTextColor(-1);
                } else {
                    id6VarArr[i12].setTextColor(gyb.u0(gyb.d5, cybVar));
                }
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(bm.o());
                this.r[i12].setGravity(17);
                LinearLayout linearLayout = this.f[i12];
                id6 id6Var3 = this.r[i12];
                if (i12 == 3) {
                    i = 10;
                } else {
                    i = 0;
                }
                linearLayout.addView(id6Var3, l3f.t(-1, -2, 17, 24, i, 24, 0));
                if (i12 == 0) {
                    this.f[i12].addView(this.s, l3f.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i12].addView(this.w, l3f.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.E[i12] = new id6(context, null);
                    id6[] id6VarArr2 = this.E;
                    if (i12 == 3) {
                        id6VarArr2[i12].setTextColor(gyb.p1(0.75f, -1));
                    } else {
                        id6VarArr2[i12].setTextColor(gyb.u0(gyb.d5, cybVar));
                    }
                    this.E[i12].setTextSize(1, 14.0f);
                    this.E[i12].setGravity(17);
                    izb.G(this.E[i12], gyb.Rc, cybVar);
                    this.E[i12].setLineSpacing(bm.M(2.0f), 1.0f);
                    this.E[i12].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.E[i12], l3f.e(-2, -2, 17));
                    this.y.addView(this.Q, l3f.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout2 = this.f[i12];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
                    if (i12 == 3) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    LinearLayout.LayoutParams t = l3f.t(-1, -2, 17, 24, 0, 24, i3);
                    layoutParamsArr2[i12] = t;
                    linearLayout2.addView(frameLayout2, t);
                } else {
                    this.E[i12] = new id6(context, null);
                    id6[] id6VarArr3 = this.E;
                    if (i12 == 3) {
                        id6VarArr3[i12].setTextColor(gyb.p1(0.75f, -1));
                    } else {
                        id6VarArr3[i12].setTextColor(gyb.u0(gyb.d5, cybVar));
                    }
                    this.E[i12].setTextSize(1, 14.0f);
                    this.E[i12].setGravity(17);
                    izb.G(this.E[i12], gyb.Rc, cybVar);
                    this.E[i12].setLineSpacing(bm.M(2.0f), 1.0f);
                    this.E[i12].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout3 = this.f[i12];
                    id6 id6Var4 = this.E[i12];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.F;
                    if (i12 == 3) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    LinearLayout.LayoutParams t2 = l3f.t(-1, -2, 17, 24, 0, 24, i2);
                    layoutParamsArr3[i12] = t2;
                    linearLayout3.addView(id6Var4, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.F[i12];
                if (i12 == 3) {
                    f4 = 6.0f;
                } else {
                    if (i12 == 1) {
                        f3 = 7.33f;
                    } else if (this.d0[0] == null) {
                        f3 = 9.0f;
                    } else {
                        f3 = 5.66f;
                    }
                    f4 = f3 - 4.0f;
                }
                layoutParams.topMargin = bm.M(f4);
                this.G[i12] = new f25(context);
                this.G[i12].setVisibility(8);
                this.G[i12].setPadding(bm.M(30.0f), bm.M(2.0f), bm.M(30.0f), bm.M(2.0f));
                if (i12 == 0) {
                    this.H = this.G[i12].getTextPaint();
                }
                this.f[i12].addView(this.G[i12], l3f.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i12 == 0) {
                this.f[i12].addView(this.I, l3f.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i12];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            if (i12 == 2) {
                f5 = 32.0f;
            } else {
                f5 = 170.0f;
            }
            ViewGroup.LayoutParams d2 = l3f.d(-1, -2.0f, 119, 16.0f, f5, 16.0f, 0.0f);
            layoutParamsArr4[i12] = d2;
            addView(view2, d2);
            i12++;
        }
        addView(this.b, l3f.d(160, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        j4b j4bVar = new j4b(context);
        this.c = j4bVar;
        addView(j4bVar, l3f.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.R = imageView;
        imageView.setBackground(gyb.H(bm.M(f2), 620756991));
        imageView.setImageResource(2131232106);
        v9f.a(imageView);
        addView(imageView, l3f.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new xn3(runnable, (byte) 9));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.S = imageView2;
        imageView2.setImageResource(2131231116);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(gyb.c0(553648127, 1, -1));
        v9f.a(imageView2);
        if (b1bVar != null) {
            addView(imageView2, l3f.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(b1bVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.T = imageView3;
        imageView3.setContentDescription(ki6.M0(2131754874, null));
        imageView3.setImageResource(2131231757);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(gyb.c0(553648127, 1, -1));
        v9f.a(imageView3);
        addView(imageView3, l3f.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        n35 n35Var = new n35(context);
        this.n = n35Var;
        n35Var.b(ki6.M0(2131749687, null), true);
        p35 p35Var = n35Var.a;
        if (p35Var.w == null) {
            x9b x9bVar = new x9b(2, 12);
            p35Var.w = x9bVar;
            x9bVar.h = 5.0f;
        }
        p35Var.g();
        n35Var.setScaleX(1.2f);
        n35Var.setScaleY(1.2f);
        addView(n35Var, l3f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        n35Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.C0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.C0 = ofFloat;
        ofFloat.addUpdateListener(new n4b(this, (byte) 1));
        this.C0.addListener(new o4b(this, (byte) 4));
        this.C0.setDuration(320L);
        this.C0.setInterpolator(f73.g);
        this.C0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.z0;
        float f5 = this.A0;
        RadialGradient[] radialGradientArr = this.s0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        Matrix[] matrixArr = this.t0;
        Paint[] paintArr = this.r0;
        int i2 = 0;
        if (i == 0) {
            if (f5 > 0.0f && stargiftattributebackdropArr[2] != null) {
                paintArr[2].setAlpha((int) (this.c0.a(1) * 255.0f));
                matrixArr[2].reset();
                matrixArr[2].postTranslate(f, f2);
                radialGradientArr[2].setLocalMatrix(matrixArr[2]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[2];
                i2 = hp2.k(hp2.o(hp2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
            }
            if (this.A0 < 1.0f && stargiftattributebackdropArr[1] != null) {
                paintArr[1].setAlpha((int) ((1.0f - this.A0) * this.c0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                return hp2.k(hp2.o(hp2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
            }
            return i2;
        }
        if (f5 < 1.0f && stargiftattributebackdropArr[1] != null) {
            paintArr[1].setAlpha((int) (this.c0.a(1) * 255.0f));
            matrixArr[1].reset();
            matrixArr[1].postTranslate(f, f2);
            radialGradientArr[1].setLocalMatrix(matrixArr[1]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[1];
            i2 = hp2.k(hp2.o(hp2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
        }
        if (this.A0 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.c0.a(1) * 255.0f * this.A0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[2];
            return hp2.k(hp2.o(hp2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        return i2;
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        int i;
        canvas.save();
        canvas.translate(f, f2);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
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
        int f5 = hp2.f(this.A0, i, i2);
        om[] omVarArr = this.y0;
        omVarArr[1].k(Integer.valueOf(f5));
        r0b.a(canvas, 0, omVarArr[1], f3, f4, this.c0.a(1), this.B0);
        canvas.restore();
    }

    public void d(defpackage.w3b r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r4b.d(w3b):void");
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
        r4b r4bVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        j4b j4bVar;
        float max2;
        q4b q4bVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = bm.M(80.0f) + bm.X1(this.c0.a(1), bm.M(8.0f), bm.M(24.0f));
        w3b w3bVar = this.c0;
        if ((w3bVar.b(0) && w3bVar.b(2)) || ((w3bVar.b(2) && w3bVar.b(3)) || (w3bVar.b(3) && w3bVar.b(0)))) {
            max = 1.0f;
        } else {
            max = Math.max(w3bVar.a(0), Math.max(w3bVar.a(2), w3bVar.a(3)));
        }
        int i2 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr2 = this.d0;
        if (i2 > 0 && stargiftattributebackdropArr2[0] != null) {
            if (this.u0 != null && this.c0.a(2) >= 1.0f) {
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
            } else {
                Paint[] paintArr = this.r0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.t0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.s0[0].setLocalMatrix(matrixArr[0]);
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            }
            if (this.u0 != null && this.c0.a(2) > 0.0f) {
                Paint paint = this.w0;
                paint.setAlpha((int) (this.c0.a(2) * 255.0f));
                Matrix matrix = this.v0;
                matrix.reset();
                matrix.postTranslate(getWidth() / 2.0f, 0.4f * realHeight);
                this.u0.setLocalMatrix(matrix);
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paint);
            }
        } else {
            stargiftattributebackdropArr = stargiftattributebackdropArr2;
        }
        if (this.c0.a(1) > 0.0f) {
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
        int[] iArr4 = this.H0;
        int[] iArr5 = this.G0;
        int[] iArr6 = this.F0;
        if (stargiftattributebackdrop != null) {
            int i3 = 0;
            while (i3 < iArr6.length) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                iArr5[i3] = stargiftattributebackdrop2.text_color | (-16777216);
                iArr6[i3] = hp2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i3] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i3++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        j4b j4bVar2 = this.c;
        if (j4bVar2.s == null && j4bVar2.w == null && j4bVar2.x == null) {
            r4bVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            j4bVar = j4bVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            d4b d4bVar = j4bVar2.s;
            float f10 = j4bVar2.y;
            int[] iArr7 = this.G0;
            int[] iArr8 = this.F0;
            int[] iArr9 = this.H0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            r4bVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            j4bVar2.a(canvas2, d4bVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            j4bVar2.a(canvas2, j4bVar2.w, j4bVar2.E, width2, realHeight, iArr7, iArr8, iArr9);
            j4bVar2.a(canvas2, j4bVar2.x, j4bVar2.F, width2, realHeight, iArr7, iArr8, iArr9);
            j4bVar = j4bVar2;
            r4bVar.invalidate();
        }
        if (i2 > 0 && stargiftattributebackdropArr[0] != null) {
            int i4 = iArr3[iArr3.length / 2];
            w3b w3bVar2 = r4bVar.c0;
            if (w3bVar2.b(0) && w3bVar2.b(3)) {
                max2 = 1.0f;
            } else {
                max2 = Math.max(w3bVar2.a(0), w3bVar2.a(3));
            }
            int i5 = (max2 > f7 ? 1 : (max2 == f7 ? 0 : -1));
            om[] omVarArr = r4bVar.y0;
            if (i5 > 0) {
                canvas2.save();
                canvas2.translate(f4, f3);
                omVarArr[0].k(Integer.valueOf(i4));
                float f11 = realHeight;
                r0b.a(canvas, 0, omVarArr[0], r4bVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (r4bVar.c0.a(2) > f7) {
                canvas.save();
                omVarArr[0].k(Integer.valueOf(i4));
                float f12 = realHeight;
                RectF rectF = bm.P;
                LinearLayout[] linearLayoutArr = r4bVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = r4bVar.L;
                float x2 = frameLayout.getX() + x;
                mf0 mf0Var = r4bVar.M;
                rectF.set(mf0Var.getX() + x2, mf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), mf0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + mf0Var.getWidth(), mf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + mf0Var.getHeight());
                r0b.c(canvas, omVarArr[0], r4bVar.getWidth(), f12 * 0.7f, 1.0f, rectF, r4bVar.c0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i6 = 0;
            while (true) {
                q4b[] q4bVarArr = r4bVar.J;
                if (i6 > q4bVarArr.length) {
                    break;
                }
                if (i6 < q4bVarArr.length) {
                    q4bVar = q4bVarArr[i6];
                } else {
                    q4bVar = r4bVar.K;
                }
                int[] iArr10 = iArr2;
                if (gyb.F1(q4bVar.getBackground(), iArr10[Utilities.j(Math.round((((q4bVar.getWidth() / f8) + q4bVar.getX()) / r4bVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    q4bVar.invalidate();
                }
                i6++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i7 = iArr11[iArr11.length / 2];
            int i8 = iArr12[iArr12.length / 2];
            TextView textView = r4bVar.w;
            if (textView != null && r4bVar.x != i7) {
                r4bVar.x = i7;
                textView.setTextColor(i7);
                gyb.F1(textView.getBackground(), i8, false);
            }
            if (j4bVar.s != null || j4bVar.w != null || j4bVar.x != null) {
                r4bVar.E[0].setTextColor(i7);
            }
            if (r4bVar.c0.a(2) > f7) {
                if (r4bVar.E0 == null) {
                    r4bVar.E0 = new x9b(i, 12);
                }
                FrameLayout frameLayout2 = r4bVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = r4bVar.D0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                r4bVar.E0.g(rectF2);
                r4bVar.E0.d();
                r4bVar.E0.a(canvas2, gyb.p1(r4bVar.c0.a(2), -1));
                r4bVar.invalidate();
            }
        }
        if (r4bVar.c0.a(1) > f7) {
            r4bVar.c(f4, f3, r4bVar.getWidth(), r4bVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.s0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, bm.M(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
            this.u0 = radialGradient2;
            this.w0.setShader(radialGradient2);
        }
        Matrix[] matrixArr = this.t0;
        if (matrixArr[i] == null) {
            matrixArr[i] = new Matrix();
        }
        this.r0[i].setShader(radialGradientArr[i]);
    }

    public final void f(org.telegram.tgnet.tl.TL_stars.StarGift r20, boolean r21, boolean r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r4b.f(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean):void");
    }

    public final void g(int i, TL_stars.starGiftAttributePattern stargiftattributepattern, boolean z) {
        if (stargiftattributepattern != null) {
            TL_stars.starGiftAttributePattern[] stargiftattributepatternArr = this.x0;
            if (stargiftattributepatternArr[i] != stargiftattributepattern) {
                stargiftattributepatternArr[i] = stargiftattributepattern;
                this.y0[i].i(stargiftattributepattern.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.c0.d(0);
        float f = 10.0f;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            if (stargiftattributebackdropArr[0] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[0].getMeasuredHeight() + bm.M(160.0f) + bm.M(f);
        } else if (this.c0.d(1)) {
            if (stargiftattributebackdropArr[1] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[1].getMeasuredHeight() + bm.M(160.0f) + bm.M(f);
        } else {
            if (this.c0.d(2)) {
                M = bm.M(64.0f);
                measuredHeight = linearLayoutArr[2].getMeasuredHeight();
            } else if (this.c0.d(3)) {
                M = bm.M(160.0f);
                measuredHeight = linearLayoutArr[3].getMeasuredHeight();
            } else if (!this.c0.d(4)) {
                return 0;
            } else {
                t3b t3bVar = this.N;
                if (t3bVar.getMeasuredHeight() > 0) {
                    return t3bVar.getMeasuredHeight();
                }
                return bm.M(550.0f);
            }
            return measuredHeight + M;
        }
    }

    public float getRealHeight() {
        float f;
        float f2;
        int M;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        float f3 = 10.0f;
        if (stargiftattributebackdropArr[0] != null) {
            f = 24.0f;
        } else {
            f = 10.0f;
        }
        int M2 = bm.M(160.0f) + bm.M(f);
        LinearLayout[] linearLayoutArr = this.f;
        float a = (this.c0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M2)) + 0.0f;
        if (stargiftattributebackdropArr[1] != null) {
            f2 = 24.0f;
        } else {
            f2 = 10.0f;
        }
        int M3 = bm.M(160.0f) + bm.M(f2);
        float a2 = (this.c0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + bm.M(64.0f))) + (this.c0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + M3)) + a;
        if (stargiftattributebackdropArr[0] != null) {
            f3 = 24.0f;
        }
        int M4 = bm.M(f3);
        float a3 = (this.c0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + bm.M(160.0f) + M4)) + a2;
        t3b t3bVar = this.N;
        if (t3bVar.getMeasuredHeight() > 0) {
            M = t3bVar.getMeasuredHeight();
        } else {
            M = bm.M(550.0f);
        }
        return (this.c0.a(4) * M) + a3;
    }

    public TL_stars.starGiftAttributeBackdrop getUpgradeBackdropAttribute() {
        int i = (this.A0 > 0.5f ? 1 : (this.A0 == 0.5f ? 0 : -1));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.d0;
        if (i > 0) {
            return stargiftattributebackdropArr[2];
        }
        return stargiftattributebackdropArr[1];
    }

    public mf0 getUpgradeImageView() {
        int i = (this.A0 > 0.5f ? 1 : (this.A0 == 0.5f ? 0 : -1));
        mf0[] mf0VarArr = this.d;
        if (i > 0) {
            return mf0VarArr[2];
        }
        return mf0VarArr[1];
    }

    public TL_stars.starGiftAttributeModel getUpgradeImageViewAttribute() {
        int i = (this.A0 > 0.5f ? 1 : (this.A0 == 0.5f ? 0 : -1));
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        if (i > 0) {
            return stargiftattributemodelArr[2];
        }
        return stargiftattributemodelArr[1];
    }

    public TL_stars.starGiftAttributePattern getUpgradePatternAttribute() {
        return this.x0[1];
    }

    public final void h(int r7, java.lang.CharSequence r8, java.lang.CharSequence r9, android.text.SpannableStringBuilder r10, android.text.SpannableStringBuilder r11, org.telegram.tgnet.TLObject r12, android.text.Spannable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r4b.h(int, java.lang.CharSequence, java.lang.CharSequence, android.text.SpannableStringBuilder, android.text.SpannableStringBuilder, org.telegram.tgnet.TLObject, android.text.Spannable):void");
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        int i;
        uyb uybVar = this.I;
        uybVar.setVisibility(0);
        q4b[] q4bVarArr = this.J;
        q4bVarArr[0].setAlpha(1.0f);
        q4bVarArr[0].a(2131231125, ki6.M0(2131750384, null), false);
        q4bVarArr[0].setOnClickListener(onClickListener);
        if (onClickListener2 != null) {
            i = 0;
        } else {
            i = 8;
        }
        q4b q4bVar = this.K;
        q4bVar.setVisibility(i);
        q4bVar.setOnClickListener(onClickListener2);
        q4bVarArr[1].a(2131231108, ki6.M0(2131750376, null), false);
        q4bVarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) q4bVarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        q4bVarArr[2].setVisibility(8);
        uybVar.requestLayout();
    }

    public final void l() {
        id6[] id6VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        id6 id6Var;
        int i;
        int i2;
        int i3;
        int i4;
        id6[] id6VarArr2 = this.r;
        if (id6VarArr2 != null && (id6VarArr = this.E) != null && (stargiftattributebackdropArr = this.d0) != null) {
            int u0 = gyb.u0(gyb.d5, this.a);
            for (int i5 = 0; i5 < 2; i5++) {
                id6 id6Var2 = id6VarArr2[i5];
                if (id6Var2 != null && id6VarArr[i5] != null) {
                    if (stargiftattributebackdropArr[Math.min(1, i5)] == null) {
                        i = u0;
                    } else {
                        i = -1;
                    }
                    id6Var2.setTextColor(i);
                    id6 id6Var3 = id6VarArr[i5];
                    if (i5 != 0 && i5 != 2) {
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[1];
                        if (stargiftattributebackdrop == null) {
                            i3 = u0;
                        } else {
                            i3 = stargiftattributebackdrop.text_color | (-16777216);
                        }
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[2];
                        if (stargiftattributebackdrop2 == null) {
                            i4 = u0;
                        } else {
                            i4 = stargiftattributebackdrop2.text_color | (-16777216);
                        }
                        i2 = hp2.f(this.A0, i3, i4);
                    } else {
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[i5];
                        if (stargiftattributebackdrop3 == null) {
                            i2 = u0;
                        } else {
                            i2 = (-16777216) | stargiftattributebackdrop3.text_color;
                        }
                    }
                    id6Var3.setTextColor(i2);
                }
            }
            if (id6VarArr.length > 2 && (id6Var = id6VarArr[2]) != null) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
                if (stargiftattributebackdrop4 != null) {
                    u0 = stargiftattributebackdrop4.text_color | (-16777216);
                }
                id6Var.setTextColor(u0);
            }
        }
    }

    public final void m() {
        boolean z = this.k0;
        q4b[] q4bVarArr = this.J;
        if (!z && !this.j0) {
            q4bVarArr[0].setAlpha(0.5f);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
            spannableStringBuilder.setSpan(new ip2(2131232252, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ki6.M0(2131750384, null));
            q4bVarArr[0].a(2131231125, spannableStringBuilder, false);
            return;
        }
        q4bVarArr[0].setAlpha(1.0f);
        q4bVarArr[0].a(2131231125, ki6.M0(2131750384, null), false);
    }

    public final void n() {
        this.o0 = bm.O(33.33f) / bm.O(160.0f);
        FrameLayout frameLayout = this.b;
        id6[] id6VarArr = this.r;
        this.m0 = ((((Math.min(id6VarArr[2].getPaint().measureText(id6VarArr[2].getText().toString()), id6VarArr[2].getWidth()) + id6VarArr[2].getWidth()) / 2.0f) + (id6VarArr[2].getX() + (-frameLayout.getLeft()))) + bm.M(24.0f)) - (bm.M(126.67f) / 2.0f);
        this.n0 = (bm.M(124.0f) + (-frameLayout.getTop())) - (bm.M(126.67f) / 2.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        om[] omVarArr = this.y0;
        omVarArr[0].a();
        omVarArr[1].a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        om[] omVarArr = this.y0;
        omVarArr[0].b();
        omVarArr[1].b();
        bm.r(this.q0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.c0.b(2)) {
            n();
            d(this.c0);
        }
    }

    public void setInWallet(boolean z) {
        if (this.j0 == z) {
            return;
        }
        this.j0 = z;
        m();
    }

    public void setPreviewAttributes(w0b w0bVar) {
        w3b w3bVar = this.c0;
        if (w3bVar != null && w3bVar.b == 1 && isAttachedToWindow()) {
            bm.r(this.q0);
            ValueAnimator valueAnimator = this.p0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.p0 = null;
            }
            int i = 1 - this.z0;
            this.z0 = i;
            mf0[] mf0VarArr = this.d;
            gb9 y = mf0VarArr[2 - i].getImageReceiver().y();
            gb9 y2 = mf0VarArr[this.z0 + 1].getImageReceiver().y();
            if (y2 != null && y != null) {
                y2.P(false, y.p());
            }
            int i2 = this.z0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = w0bVar.a;
            this.d0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, w0bVar.b, true);
            int i3 = this.z0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = w0bVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            m9b.f1(mf0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.z0 + 1].document, 160);
            a();
            float f = this.z0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.p0 = ofFloat;
            ofFloat.addUpdateListener(new n4b(this, (byte) 0));
            this.p0.addListener(new o4b(this, (byte) 3));
            this.p0.setDuration(320L);
            this.p0.setInterpolator(f73.h);
            this.p0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.e0 = new pf0(g7b.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.f0 = new pf0(g7b.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.g0 = new pf0(g7b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.E[1].setTextSize(1, 14.0f);
        this.I.setVisibility(8);
        this.A0 = 0.0f;
        this.z0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.f0.b(), true);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = (TL_stars.starGiftAttributeModel) this.e0.b();
        mf0[] mf0VarArr = this.d;
        m9b.f1(mf0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, 160);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.g0.b();
        this.d0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.e0.f;
        m9b.f1(mf0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, 160);
        bfa bfaVar = this.q0;
        bm.r(bfaVar);
        bm.g3(bfaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(ik ikVar) {
        boolean z;
        boolean z2;
        float f;
        boolean l = ikVar.l();
        jk jkVar = ikVar.a;
        this.O = !l;
        id6[] id6VarArr = this.E;
        TextView textView = this.Q;
        if (!l) {
            jk jkVar2 = jk.b;
            if (jkVar == jkVar2) {
                z = true;
            } else {
                z = false;
            }
            if (jkVar == jkVar2) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str = "⭐️ " + ((Object) m9b.I0(ikVar.q(), 1.0f, ','));
            if (jkVar == jkVar2) {
                f = 1.3f;
            } else {
                f = 0.9f;
            }
            textView.setText(m9b.u1(ki6.V(null, null, 2131749596, m9b.Y0(z2, str, f, null)), z));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.d0[0];
            textView.setBackground(gyb.Y(bm.M(12.0f), hp2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.l0 = true;
            ViewPropertyAnimator duration = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).setListener(new o4b(this, (byte) 0)).start();
            id6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(f73Var).start();
        } else {
            ViewPropertyAnimator duration2 = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            f73 f73Var2 = f73.h;
            duration2.setInterpolator(f73Var2).setListener(new o4b(this, (byte) 2)).setListener(new o4b(this, (byte) 1)).start();
            id6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(f73Var2).start();
        }
        boolean z3 = this.O;
        q4b[] q4bVarArr = this.J;
        if (z3) {
            q4bVarArr[2].a(2131231123, ki6.M0(2131750383, null), true);
        } else {
            q4bVarArr[2].a(2131231124, ki6.M0(2131750397, null), true);
        }
        q4bVarArr[2].setOnClickListener(this.a0);
    }

    public void setShowOptions(boolean z) {
        this.U = z;
        d(this.c0);
    }

    public void setStatusPill(CharSequence charSequence) {
        this.i0 = charSequence;
    }

    public void setWalletCard(boolean z) {
        int i;
        int i2;
        q4b q4bVar = this.J[1];
        if (z) {
            i = 2131231100;
            i2 = 2131742654;
        } else {
            i = 2131231097;
            i2 = 2131742662;
        }
        q4bVar.a(i, ki6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        float f;
        q4b q4bVar = this.J[1];
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        q4bVar.setAlpha(f);
    }

    public void setWearPreview(TLObject tLObject) {
        String lowerCase;
        String str;
        String str2;
        if (tLObject instanceof TLRPC.User) {
            str2 = wlc.r((TLRPC.User) tLObject);
            str = ki6.M0(2131747468, null);
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str3 = chat.title;
            boolean V = bf2.V(chat);
            int i = chat.participants_count;
            if (V) {
                if (i > 1) {
                    lowerCase = ki6.H(',', "Subscribers", i);
                } else {
                    lowerCase = ki6.M0(2131751349, null);
                }
            } else if (i > 1) {
                lowerCase = ki6.H(',', "Members", i);
            } else {
                lowerCase = ki6.M0(2131754872, null).toLowerCase();
            }
            str = lowerCase;
            str2 = str3;
        } else {
            return;
        }
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.k(tLObject);
        this.M.g(tLObject, ad0Var);
        this.r[2].setText(str2);
        this.E[2].setText(str);
        n();
        d(this.c0);
    }

    public void k(int i) {
    }
}
