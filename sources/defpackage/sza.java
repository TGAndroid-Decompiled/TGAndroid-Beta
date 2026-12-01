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
public class sza extends FrameLayout {
    public float A0;
    public ValueAnimator B0;
    public final RectF C0;
    public w4b D0;
    public final t96[] E;
    public final int[] E0;
    public final LinearLayout.LayoutParams[] F;
    public final int[] F0;
    public final yy4[] G;
    public final int[] G0;
    public final TextPaint H;
    public final qtb I;
    public final rt[] J;
    public final rt K;
    public final FrameLayout L;
    public final ne0 M;
    public final vya N;
    public boolean O;
    public final TextView P;
    public final ImageView Q;
    public final ImageView R;
    public final ImageView S;
    public boolean T;
    public Boolean U;
    public final View.OnClickListener V;
    public final View.OnClickListener W;
    public final ysb a;
    public final View.OnClickListener a0;
    public final FrameLayout b;
    public yya b0;
    public final lza c;
    public final TL_stars.starGiftAttributeBackdrop[] c0;
    public final ne0[] d;
    public qe0 d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public qe0 e0;
    public final LinearLayout[] f;
    public qe0 f0;
    public boolean g0;
    public final FrameLayout.LayoutParams[] h;
    public CharSequence h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public float m0;
    public final i05 n;
    public float n0;
    public ValueAnimator o0;
    public final hoa p0;
    public final Paint[] q0;
    public final t96[] r;
    public final RadialGradient[] r0;
    public final t96 s;
    public final Matrix[] s0;
    public RadialGradient t0;
    public final Matrix u0;
    public final Paint v0;
    public final TextView w;
    public final TL_stars.starGiftAttributePattern[] w0;
    public int x;
    public final tl[] x0;
    public final FrameLayout y;
    public int y0;
    public float z0;

    public sza(Context context, ysb ysbVar, Runnable runnable, View.OnClickListener onClickListener, fwa fwaVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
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
        rt[] rtVarArr;
        int i5;
        this.d = new ne0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new t96[5];
        this.E = new t96[5];
        this.F = new LinearLayout.LayoutParams[5];
        this.G = new yy4[5];
        this.b0 = new yya(0, 0);
        this.c0 = new TL_stars.starGiftAttributeBackdrop[3];
        this.p0 = new hoa(this, (byte) 13);
        this.q0 = new Paint[3];
        this.r0 = new RadialGradient[3];
        this.s0 = new Matrix[3];
        this.u0 = new Matrix();
        int i6 = 1;
        this.v0 = new Paint(1);
        int i7 = 2;
        this.w0 = new TL_stars.starGiftAttributePattern[2];
        this.x0 = new tl[2];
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
            tl[] tlVarArr = this.x0;
            f = 28.0f;
            if (i9 >= tlVarArr.length) {
                break;
            }
            tlVarArr[i9] = new tl(gl.M(28.0f), this);
            i9++;
        }
        this.A0 = 1.0f;
        this.C0 = new RectF();
        this.E0 = new int[12];
        this.F0 = new int[12];
        this.G0 = new int[12];
        this.a = ysbVar;
        this.V = onClickListener4;
        this.W = onClickListener5;
        this.a0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i10 = 0;
        while (true) {
            ne0[] ne0VarArr = this.d;
            float f6 = 0.0f;
            f2 = f;
            if (i10 >= ne0VarArr.length) {
                break;
            }
            ne0VarArr[i10] = new xv4(context, (byte) 1);
            this.d[i10].setLayerNum(6660);
            if (i10 > 0) {
                this.d[i10].getImageReceiver().t1 = (short) 1;
            }
            this.b.addView(this.d[i10], uxe.e(-1, -1, 119));
            ne0 ne0Var = this.d[i10];
            if (i10 == 0) {
                f6 = 1.0f;
            }
            ne0Var.setAlpha(f6);
            i10++;
            f = f2;
        }
        t96 t96Var = new t96(context, null);
        this.s = t96Var;
        t96Var.setTextSize(1, 12.0f);
        t96Var.setGravity(17);
        aub.X(t96Var, ctb.G6, ysbVar);
        aub.G(t96Var, ctb.Xc, ysbVar);
        t96Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new oza(this, (byte) 0));
        f4f.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setLinkTextColor(-1);
        textView.setPadding(gl.M(7.0f), 0, gl.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.P = textView2;
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(gl.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        f4f.a(textView2);
        qtb qtbVar = new qtb((byte) 18, context, this);
        this.I = qtbVar;
        qtbVar.setOrientation(0);
        this.J = new rt[3];
        int i11 = 0;
        while (true) {
            rt[] rtVarArr2 = this.J;
            if (i11 >= rtVarArr2.length) {
                break;
            }
            rtVarArr2[i11] = new rt(context);
            if (i11 != 0) {
                if (i11 != i6) {
                    if (i11 != i7) {
                        i4 = i6;
                    } else {
                        i4 = i6;
                        this.J[i11].e(2131231174, ve6.M0(2131750391, null), false);
                        this.J[i11].setOnClickListener(onClickListener4);
                    }
                } else {
                    i4 = i6;
                    this.J[i11].e(2131231108, ve6.M0(2131750378, null), false);
                    this.J[i11].setOnClickListener(onClickListener3);
                }
            } else {
                i4 = i6;
                this.J[i11].e(2131231125, ve6.M0(2131750386, null), false);
                this.J[i11].setOnClickListener(onClickListener2);
            }
            this.J[i11].setBackground(ctb.Z(0, 285212671, 16, 16));
            f4f.b(this.J[i11], 0.075f, 1.5f);
            qtb qtbVar2 = this.I;
            rt rtVar = this.J[i11];
            if (i11 != rtVarArr.length - 1) {
                i5 = 11;
            } else {
                i5 = 0;
            }
            qtbVar2.addView(rtVar, uxe.q(0, 56, 1.0f, 119, 0, 0, i5, 0));
            i11++;
            i6 = i4;
            i7 = 2;
        }
        rt rtVar2 = new rt(context);
        this.K = rtVar2;
        rtVar2.e(2131231098, ve6.M0(2131742751, null), false);
        rtVar2.setBackground(ctb.Z(0, 285212671, 16, 16));
        f4f.b(rtVar2, 0.075f, 1.5f);
        rtVar2.setVisibility(8);
        this.I.addView(rtVar2, i6, uxe.q(0, 56, 1.0f, 119, 0, 0, 11, 0));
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
                this.f[i12].addView(frameLayout, uxe.r(-1, 144, 119));
                ne0 ne0Var2 = new ne0(context);
                this.M = ne0Var2;
                ne0Var2.setRoundRadius(gl.M(41.0f));
                frameLayout.addView(ne0Var2, uxe.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i12] = new t96(context, null);
                this.r[i12].setTextColor(-1);
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(gl.o());
                this.r[i12].setSingleLine();
                t96 t96Var2 = this.r[i12];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                t96Var2.setEllipsize(truncateAt);
                this.r[i12].setGravity(17);
                frameLayout.addView(this.r[i12], uxe.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.E[i12] = new t96(context, null);
                this.E[i12].setTextColor(ctb.v0(ctb.j5, ysbVar));
                this.E[i12].setTextSize(1, 14.0f);
                aub.G(this.E[i12], ctb.Xc, ysbVar);
                this.E[i12].setLineSpacing(gl.M(2.0f), 1.0f);
                this.E[i12].setDisablePaddingsOffsetY(true);
                this.E[i12].setSingleLine();
                this.E[i12].setGravity(17);
                this.E[i12].setEllipsize(truncateAt);
                frameLayout.addView(this.E[i12], uxe.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i12 == 4) {
                vya vyaVar = new vya(context, ysbVar);
                this.N = vyaVar;
                this.f[i12].addView(vyaVar, uxe.o(-1, -2));
                View view = this.f[i12];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = uxe.d(-1, -2.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i12] = d;
                addView(view, d);
                i12++;
            } else {
                this.r[i12] = new t96(context, null);
                t96[] t96VarArr = this.r;
                if (i12 == 3) {
                    t96VarArr[i12].setTextColor(-1);
                } else {
                    t96VarArr[i12].setTextColor(ctb.v0(ctb.j5, ysbVar));
                }
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(gl.o());
                this.r[i12].setGravity(17);
                LinearLayout linearLayout = this.f[i12];
                t96 t96Var3 = this.r[i12];
                if (i12 == 3) {
                    i = 10;
                } else {
                    i = 0;
                }
                linearLayout.addView(t96Var3, uxe.t(-1, -2, 17, 24, i, 24, 0));
                if (i12 == 0) {
                    this.f[i12].addView(this.s, uxe.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i12].addView(this.w, uxe.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.E[i12] = new t96(context, null);
                    t96[] t96VarArr2 = this.E;
                    if (i12 == 3) {
                        t96VarArr2[i12].setTextColor(ctb.p1(0.75f, -1));
                    } else {
                        t96VarArr2[i12].setTextColor(ctb.v0(ctb.j5, ysbVar));
                    }
                    this.E[i12].setTextSize(1, 14.0f);
                    this.E[i12].setGravity(17);
                    aub.G(this.E[i12], ctb.Xc, ysbVar);
                    this.E[i12].setLineSpacing(gl.M(2.0f), 1.0f);
                    this.E[i12].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.E[i12], uxe.e(-2, -2, 17));
                    this.y.addView(this.P, uxe.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout2 = this.f[i12];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.F;
                    if (i12 == 3) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    LinearLayout.LayoutParams t = uxe.t(-1, -2, 17, 24, 0, 24, i3);
                    layoutParamsArr2[i12] = t;
                    linearLayout2.addView(frameLayout2, t);
                } else {
                    this.E[i12] = new t96(context, null);
                    t96[] t96VarArr3 = this.E;
                    if (i12 == 3) {
                        t96VarArr3[i12].setTextColor(ctb.p1(0.75f, -1));
                    } else {
                        t96VarArr3[i12].setTextColor(ctb.v0(ctb.j5, ysbVar));
                    }
                    this.E[i12].setTextSize(1, 14.0f);
                    this.E[i12].setGravity(17);
                    aub.G(this.E[i12], ctb.Xc, ysbVar);
                    this.E[i12].setLineSpacing(gl.M(2.0f), 1.0f);
                    this.E[i12].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout3 = this.f[i12];
                    t96 t96Var4 = this.E[i12];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.F;
                    if (i12 == 3) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    LinearLayout.LayoutParams t2 = uxe.t(-1, -2, 17, 24, 0, 24, i2);
                    layoutParamsArr3[i12] = t2;
                    linearLayout3.addView(t96Var4, t2);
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
                layoutParams.topMargin = gl.M(f4);
                this.G[i12] = new yy4(context);
                this.G[i12].setVisibility(8);
                this.G[i12].setPadding(gl.M(30.0f), gl.M(2.0f), gl.M(30.0f), gl.M(2.0f));
                if (i12 == 0) {
                    this.H = this.G[i12].getTextPaint();
                }
                this.f[i12].addView(this.G[i12], uxe.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i12 == 0) {
                this.f[i12].addView(this.I, uxe.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i12];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            if (i12 == 2) {
                f5 = 32.0f;
            } else {
                f5 = 170.0f;
            }
            ViewGroup.LayoutParams d2 = uxe.d(-1, -2.0f, 119, 16.0f, f5, 16.0f, 0.0f);
            layoutParamsArr4[i12] = d2;
            addView(view2, d2);
            i12++;
        }
        addView(this.b, uxe.d(160, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        lza lzaVar = new lza(context);
        this.c = lzaVar;
        addView(lzaVar, uxe.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setBackground(ctb.K(gl.M(f2), 620756991));
        imageView.setImageResource(2131232104);
        f4f.a(imageView);
        addView(imageView, uxe.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new im3(runnable, (byte) 7));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.R = imageView2;
        imageView2.setImageResource(2131231116);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(ctb.f0(553648127, 1, -1));
        f4f.a(imageView2);
        if (fwaVar != null) {
            addView(imageView2, uxe.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(fwaVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.S = imageView3;
        imageView3.setContentDescription(ve6.M0(2131754874, null));
        imageView3.setImageResource(2131231756);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(ctb.f0(553648127, 1, -1));
        f4f.a(imageView3);
        addView(imageView3, uxe.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        i05 i05Var = new i05(context);
        this.n = i05Var;
        i05Var.b(ve6.M0(2131749691, null), true);
        k05 k05Var = i05Var.a;
        if (k05Var.w == null) {
            w4b w4bVar = new w4b(2, 12);
            k05Var.w = w4bVar;
            w4bVar.h = 5.0f;
        }
        k05Var.g();
        i05Var.setScaleX(1.2f);
        i05Var.setScaleY(1.2f);
        addView(i05Var, uxe.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        i05Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.B0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new pza(this, (byte) 1));
        this.B0.addListener(new qza(this, (byte) 4));
        this.B0.setDuration(320L);
        this.B0.setInterpolator(q53.g);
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
                i2 = yn2.k(yn2.o(yn2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
            }
            if (this.z0 < 1.0f && stargiftattributebackdropArr[1] != null) {
                paintArr[1].setAlpha((int) ((1.0f - this.z0) * this.b0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                return yn2.k(yn2.o(yn2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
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
            i2 = yn2.k(yn2.o(yn2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
        }
        if (this.z0 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.b0.a(1) * 255.0f * this.z0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[2];
            return yn2.k(yn2.o(yn2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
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
        int f5 = yn2.f(this.z0, i, i2);
        tl[] tlVarArr = this.x0;
        tlVarArr[1].k(Integer.valueOf(f5));
        vva.a(canvas, 0, tlVarArr[1], f3, f4, this.b0.a(1), this.A0);
        canvas.restore();
    }

    public void d(defpackage.yya r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sza.d(yya):void");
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
        sza szaVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        lza lzaVar;
        float max2;
        rt rtVar;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = gl.M(80.0f) + gl.V1(this.b0.a(1), gl.M(8.0f), gl.M(24.0f));
        yya yyaVar = this.b0;
        if ((yyaVar.b(0) && yyaVar.b(2)) || ((yyaVar.b(2) && yyaVar.b(3)) || (yyaVar.b(3) && yyaVar.b(0)))) {
            max = 1.0f;
        } else {
            max = Math.max(yyaVar.a(0), Math.max(yyaVar.a(2), yyaVar.a(3)));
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
                iArr6[i3] = yn2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i3] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i3++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        lza lzaVar2 = this.c;
        if (lzaVar2.s == null && lzaVar2.w == null && lzaVar2.x == null) {
            szaVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            lzaVar = lzaVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            fza fzaVar = lzaVar2.s;
            float f10 = lzaVar2.y;
            int[] iArr7 = this.F0;
            int[] iArr8 = this.E0;
            int[] iArr9 = this.G0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            szaVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            lzaVar2.a(canvas2, fzaVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            lzaVar2.a(canvas2, lzaVar2.w, lzaVar2.E, width2, realHeight, iArr7, iArr8, iArr9);
            lzaVar2.a(canvas2, lzaVar2.x, lzaVar2.F, width2, realHeight, iArr7, iArr8, iArr9);
            lzaVar = lzaVar2;
            szaVar.invalidate();
        }
        if (i2 > 0 && stargiftattributebackdropArr[0] != null) {
            int i4 = iArr3[iArr3.length / 2];
            yya yyaVar2 = szaVar.b0;
            if (yyaVar2.b(0) && yyaVar2.b(3)) {
                max2 = 1.0f;
            } else {
                max2 = Math.max(yyaVar2.a(0), yyaVar2.a(3));
            }
            int i5 = (max2 > f7 ? 1 : (max2 == f7 ? 0 : -1));
            tl[] tlVarArr = szaVar.x0;
            if (i5 > 0) {
                canvas2.save();
                canvas2.translate(f4, f3);
                tlVarArr[0].k(Integer.valueOf(i4));
                float f11 = realHeight;
                vva.a(canvas, 0, tlVarArr[0], szaVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (szaVar.b0.a(2) > f7) {
                canvas.save();
                tlVarArr[0].k(Integer.valueOf(i4));
                float f12 = realHeight;
                RectF rectF = gl.P;
                LinearLayout[] linearLayoutArr = szaVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = szaVar.L;
                float x2 = frameLayout.getX() + x;
                ne0 ne0Var = szaVar.M;
                rectF.set(ne0Var.getX() + x2, ne0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), ne0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + ne0Var.getWidth(), ne0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + ne0Var.getHeight());
                vva.c(canvas, tlVarArr[0], szaVar.getWidth(), f12 * 0.7f, 1.0f, rectF, szaVar.b0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i6 = 0;
            while (true) {
                rt[] rtVarArr = szaVar.J;
                if (i6 > rtVarArr.length) {
                    break;
                }
                if (i6 < rtVarArr.length) {
                    rtVar = rtVarArr[i6];
                } else {
                    rtVar = szaVar.K;
                }
                int[] iArr10 = iArr2;
                if (ctb.F1(rtVar.getBackground(), iArr10[Utilities.j(Math.round((((rtVar.getWidth() / f8) + rtVar.getX()) / szaVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    rtVar.invalidate();
                }
                i6++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i7 = iArr11[iArr11.length / 2];
            int i8 = iArr12[iArr12.length / 2];
            TextView textView = szaVar.w;
            if (textView != null && szaVar.x != i7) {
                szaVar.x = i7;
                textView.setTextColor(i7);
                ctb.F1(textView.getBackground(), i8, false);
            }
            if (lzaVar.s != null || lzaVar.w != null || lzaVar.x != null) {
                szaVar.E[0].setTextColor(i7);
            }
            if (szaVar.b0.a(2) > f7) {
                if (szaVar.D0 == null) {
                    szaVar.D0 = new w4b(i, 12);
                }
                FrameLayout frameLayout2 = szaVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = szaVar.C0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                szaVar.D0.g(rectF2);
                szaVar.D0.d();
                szaVar.D0.a(canvas2, ctb.p1(szaVar.b0.a(2), -1));
                szaVar.invalidate();
            }
        }
        if (szaVar.b0.a(1) > f7) {
            szaVar.c(f4, f3, szaVar.getWidth(), szaVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, gl.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.r0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, gl.M(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sza.f(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean):void");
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
            return linearLayoutArr[0].getMeasuredHeight() + gl.M(160.0f) + gl.M(f);
        } else if (this.b0.d(1)) {
            if (stargiftattributebackdropArr[1] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[1].getMeasuredHeight() + gl.M(160.0f) + gl.M(f);
        } else {
            if (this.b0.d(2)) {
                M = gl.M(64.0f);
                measuredHeight = linearLayoutArr[2].getMeasuredHeight();
            } else if (this.b0.d(3)) {
                M = gl.M(160.0f);
                measuredHeight = linearLayoutArr[3].getMeasuredHeight();
            } else if (!this.b0.d(4)) {
                return 0;
            } else {
                vya vyaVar = this.N;
                if (vyaVar.getMeasuredHeight() > 0) {
                    return vyaVar.getMeasuredHeight();
                }
                return gl.M(550.0f);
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
        int M2 = gl.M(160.0f) + gl.M(f);
        LinearLayout[] linearLayoutArr = this.f;
        float a = (this.b0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M2)) + 0.0f;
        if (stargiftattributebackdropArr[1] != null) {
            f2 = 24.0f;
        } else {
            f2 = 10.0f;
        }
        int M3 = gl.M(160.0f) + gl.M(f2);
        float a2 = (this.b0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + gl.M(64.0f))) + (this.b0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + M3)) + a;
        if (stargiftattributebackdropArr[0] != null) {
            f3 = 24.0f;
        }
        int M4 = gl.M(f3);
        float a3 = (this.b0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + gl.M(160.0f) + M4)) + a2;
        vya vyaVar = this.N;
        if (vyaVar.getMeasuredHeight() > 0) {
            M = vyaVar.getMeasuredHeight();
        } else {
            M = gl.M(550.0f);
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

    public ne0 getUpgradeImageView() {
        int i = (this.z0 > 0.5f ? 1 : (this.z0 == 0.5f ? 0 : -1));
        ne0[] ne0VarArr = this.d;
        if (i > 0) {
            return ne0VarArr[2];
        }
        return ne0VarArr[1];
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sza.h(int, java.lang.CharSequence, java.lang.CharSequence, android.text.SpannableStringBuilder, android.text.SpannableStringBuilder, org.telegram.tgnet.TLObject, android.text.Spannable):void");
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        int i;
        qtb qtbVar = this.I;
        qtbVar.setVisibility(0);
        rt[] rtVarArr = this.J;
        rtVarArr[0].setAlpha(1.0f);
        rtVarArr[0].e(2131231125, ve6.M0(2131750386, null), false);
        rtVarArr[0].setOnClickListener(onClickListener);
        if (onClickListener2 != null) {
            i = 0;
        } else {
            i = 8;
        }
        rt rtVar = this.K;
        rtVar.setVisibility(i);
        rtVar.setOnClickListener(onClickListener2);
        rtVarArr[1].e(2131231108, ve6.M0(2131750378, null), false);
        rtVarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) rtVarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        rtVarArr[2].setVisibility(8);
        qtbVar.requestLayout();
    }

    public final void l() {
        t96[] t96VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        t96 t96Var;
        int i;
        int i2;
        int i3;
        int i4;
        t96[] t96VarArr2 = this.r;
        if (t96VarArr2 != null && (t96VarArr = this.E) != null && (stargiftattributebackdropArr = this.c0) != null) {
            int v0 = ctb.v0(ctb.j5, this.a);
            for (int i5 = 0; i5 < 2; i5++) {
                t96 t96Var2 = t96VarArr2[i5];
                if (t96Var2 != null && t96VarArr[i5] != null) {
                    if (stargiftattributebackdropArr[Math.min(1, i5)] == null) {
                        i = v0;
                    } else {
                        i = -1;
                    }
                    t96Var2.setTextColor(i);
                    t96 t96Var3 = t96VarArr[i5];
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
                        i2 = yn2.f(this.z0, i3, i4);
                    } else {
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[i5];
                        if (stargiftattributebackdrop3 == null) {
                            i2 = v0;
                        } else {
                            i2 = (-16777216) | stargiftattributebackdrop3.text_color;
                        }
                    }
                    t96Var3.setTextColor(i2);
                }
            }
            if (t96VarArr.length > 2 && (t96Var = t96VarArr[2]) != null) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
                if (stargiftattributebackdrop4 != null) {
                    v0 = stargiftattributebackdrop4.text_color | (-16777216);
                }
                t96Var.setTextColor(v0);
            }
        }
    }

    public final void m() {
        boolean z = this.j0;
        rt[] rtVarArr = this.J;
        if (!z && !this.i0) {
            rtVarArr[0].setAlpha(0.5f);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
            spannableStringBuilder.setSpan(new zn2(2131232250, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ve6.M0(2131750386, null));
            rtVarArr[0].e(2131231125, spannableStringBuilder, false);
            return;
        }
        rtVarArr[0].setAlpha(1.0f);
        rtVarArr[0].e(2131231125, ve6.M0(2131750386, null), false);
    }

    public final void n() {
        this.n0 = gl.O(33.33f) / gl.O(160.0f);
        FrameLayout frameLayout = this.b;
        t96[] t96VarArr = this.r;
        this.l0 = ((((Math.min(t96VarArr[2].getPaint().measureText(t96VarArr[2].getText().toString()), t96VarArr[2].getWidth()) + t96VarArr[2].getWidth()) / 2.0f) + (t96VarArr[2].getX() + (-frameLayout.getLeft()))) + gl.M(24.0f)) - (gl.M(126.67f) / 2.0f);
        this.m0 = (gl.M(124.0f) + (-frameLayout.getTop())) - (gl.M(126.67f) / 2.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tl[] tlVarArr = this.x0;
        tlVarArr[0].a();
        tlVarArr[1].a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tl[] tlVarArr = this.x0;
        tlVarArr[0].b();
        tlVarArr[1].b();
        gl.r(this.p0);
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

    public void setPreviewAttributes(awa awaVar) {
        yya yyaVar = this.b0;
        if (yyaVar != null && yyaVar.b == 1 && isAttachedToWindow()) {
            gl.r(this.p0);
            ValueAnimator valueAnimator = this.o0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o0 = null;
            }
            int i = 1 - this.y0;
            this.y0 = i;
            ne0[] ne0VarArr = this.d;
            r69 y = ne0VarArr[2 - i].getImageReceiver().y();
            r69 y2 = ne0VarArr[this.y0 + 1].getImageReceiver().y();
            if (y2 != null && y != null) {
                y2.O(false, y.o());
            }
            int i2 = this.y0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = awaVar.a;
            this.c0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, awaVar.b, true);
            int i3 = this.y0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = awaVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            l4b.d1(ne0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.y0 + 1].document, 160);
            a();
            float f = this.y0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.o0 = ofFloat;
            ofFloat.addUpdateListener(new pza(this, (byte) 0));
            this.o0.addListener(new qza(this, (byte) 3));
            this.o0.setDuration(320L);
            this.o0.setInterpolator(q53.h);
            this.o0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.d0 = new qe0(i2b.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.e0 = new qe0(i2b.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.f0 = new qe0(i2b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.E[1].setTextSize(1, 14.0f);
        this.I.setVisibility(8);
        this.z0 = 0.0f;
        this.y0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.e0.b(), true);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = (TL_stars.starGiftAttributeModel) this.d0.b();
        ne0[] ne0VarArr = this.d;
        l4b.d1(ne0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, 160);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.f0.b();
        this.c0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.d0.f;
        l4b.d1(ne0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, 160);
        hoa hoaVar = this.p0;
        gl.r(hoaVar);
        gl.e3(hoaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(nj njVar) {
        boolean z;
        boolean z2;
        float f;
        boolean l = njVar.l();
        oj ojVar = njVar.a;
        this.O = !l;
        t96[] t96VarArr = this.E;
        TextView textView = this.P;
        if (!l) {
            oj ojVar2 = oj.b;
            if (ojVar == ojVar2) {
                z = true;
            } else {
                z = false;
            }
            if (ojVar == ojVar2) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str = "⭐️ " + ((Object) l4b.G0(njVar.q(), 1.0f, ','));
            if (ojVar == ojVar2) {
                f = 1.3f;
            } else {
                f = 0.9f;
            }
            textView.setText(l4b.s1(ve6.V(null, null, 2131749618, l4b.W0(z2, str, f, null)), z));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.c0[0];
            textView.setBackground(ctb.b0(gl.M(12.0f), yn2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.k0 = true;
            ViewPropertyAnimator duration = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).setListener(new qza(this, (byte) 0)).start();
            t96VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(q53Var).start();
        } else {
            ViewPropertyAnimator duration2 = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            q53 q53Var2 = q53.h;
            duration2.setInterpolator(q53Var2).setListener(new qza(this, (byte) 2)).setListener(new qza(this, (byte) 1)).start();
            t96VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(q53Var2).start();
        }
        boolean z3 = this.O;
        rt[] rtVarArr = this.J;
        if (z3) {
            rtVarArr[2].e(2131231123, ve6.M0(2131750385, null), true);
        } else {
            rtVarArr[2].e(2131231124, ve6.M0(2131750399, null), true);
        }
        rtVarArr[2].setOnClickListener(this.W);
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
        rt rtVar = this.J[1];
        if (z) {
            i = 2131231100;
            i2 = 2131742744;
        } else {
            i = 2131231097;
            i2 = 2131742752;
        }
        rtVar.e(i, ve6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        float f;
        rt rtVar = this.J[1];
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        rtVar.setAlpha(f);
    }

    public void setWearPreview(TLObject tLObject) {
        String lowerCase;
        String str;
        String str2;
        if (tLObject instanceof TLRPC.User) {
            str2 = ogc.r((TLRPC.User) tLObject);
            str = ve6.M0(2131747545, null);
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str3 = chat.title;
            boolean V = ae2.V(chat);
            int i = chat.participants_count;
            if (V) {
                if (i > 1) {
                    lowerCase = ve6.H(',', "Subscribers", i);
                } else {
                    lowerCase = ve6.M0(2131751347, null);
                }
            } else if (i > 1) {
                lowerCase = ve6.H(',', "Members", i);
            } else {
                lowerCase = ve6.M0(2131754872, null).toLowerCase();
            }
            str = lowerCase;
            str2 = str3;
        } else {
            return;
        }
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.k(tLObject);
        this.M.g(tLObject, bc0Var);
        this.r[2].setText(str2);
        this.E[2].setText(str);
        n();
        d(this.b0);
    }

    public void k(int i) {
    }
}
