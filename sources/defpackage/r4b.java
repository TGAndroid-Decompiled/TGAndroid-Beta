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
public class r4b extends FrameLayout {
    public final psc[] A0;
    public final an[] B0;
    public int C0;
    public float D0;
    public float E0;
    public ValueAnimator F0;
    public final RectF G0;
    public final od6[] H;
    public w9b H0;
    public final LinearLayout.LayoutParams[] I;
    public final int[] I0;
    public final i35[] J;
    public final int[] J0;
    public final TextPaint K;
    public final int[] K0;
    public final mme L;
    public final r89[] M;
    public final r89 N;
    public final FrameLayout O;
    public final cg0 P;
    public final u3b Q;
    public boolean R;
    public boolean S;
    public final TextView T;
    public final ImageView U;
    public final ImageView V;
    public final ImageView W;
    public final ule a;
    public boolean a0;
    public final FrameLayout b;
    public Boolean b0;
    public final k4b c;
    public final View.OnClickListener c0;
    public final cg0[] d;
    public final View.OnClickListener d0;
    public final lsc[] e;
    public final View.OnClickListener e0;
    public final LinearLayout[] f;
    public x3b f0;
    public final jsc[] g0;
    public final FrameLayout.LayoutParams[] h;
    public fg0 h0;
    public fg0 i0;
    public fg0 j0;
    public boolean k0;
    public CharSequence l0;
    public boolean m0;
    public final r45 n;
    public boolean n0;
    public boolean o0;
    public float p0;
    public float q0;
    public final od6[] r;
    public float r0;
    public final od6 s;
    public ValueAnimator s0;
    public final qwa t0;
    public final Paint[] u0;
    public final RadialGradient[] v0;
    public final TextView w;
    public final Matrix[] w0;
    public int x;
    public RadialGradient x0;
    public final FrameLayout y;
    public final Matrix y0;
    public final Paint z0;

    public r4b(Context context, ule uleVar, Runnable runnable, View.OnClickListener onClickListener, b1b b1bVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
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
        r89[] r89VarArr;
        int i5;
        this.d = new cg0[5];
        this.e = new lsc[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new od6[5];
        this.H = new od6[5];
        this.I = new LinearLayout.LayoutParams[5];
        this.J = new i35[5];
        this.f0 = new x3b(0, 0);
        this.g0 = new jsc[3];
        this.t0 = new qwa(this, (byte) 10);
        this.u0 = new Paint[3];
        this.v0 = new RadialGradient[3];
        this.w0 = new Matrix[3];
        this.y0 = new Matrix();
        int i6 = 1;
        this.z0 = new Paint(1);
        int i7 = 2;
        this.A0 = new psc[2];
        this.B0 = new an[2];
        int i8 = 0;
        while (true) {
            Paint[] paintArr = this.u0;
            if (i8 >= paintArr.length) {
                break;
            }
            paintArr[i8] = new Paint(1);
            i8++;
        }
        int i9 = 0;
        while (true) {
            an[] anVarArr = this.B0;
            f = 28.0f;
            if (i9 >= anVarArr.length) {
                break;
            }
            anVarArr[i9] = new an(nm.M(28.0f), this);
            i9++;
        }
        this.E0 = 1.0f;
        this.G0 = new RectF();
        this.I0 = new int[12];
        this.J0 = new int[12];
        this.K0 = new int[12];
        this.a = uleVar;
        this.c0 = onClickListener4;
        this.d0 = onClickListener5;
        this.e0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i10 = 0;
        while (true) {
            cg0[] cg0VarArr = this.d;
            float f6 = 0.0f;
            f2 = f;
            if (i10 >= cg0VarArr.length) {
                break;
            }
            cg0VarArr[i10] = new bz4(context, (byte) 1);
            this.d[i10].setLayerNum(6660);
            if (i10 > 0) {
                this.d[i10].getImageReceiver().v1 = (short) 1;
            }
            this.b.addView(this.d[i10], euh.e(-1, -1, 119));
            cg0 cg0Var = this.d[i10];
            if (i10 == 0) {
                f6 = 1.0f;
            }
            cg0Var.setAlpha(f6);
            i10++;
            f = f2;
        }
        od6 od6Var = new od6(context, null);
        this.s = od6Var;
        od6Var.setTextSize(1, 12.0f);
        od6Var.setGravity(17);
        ane.X(od6Var, yle.A6, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        od6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new n4b(this, (byte) 0));
        u0i.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setLinkTextColor(-1);
        textView.setPadding(nm.M(7.0f), 0, nm.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.T = textView2;
        textView2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(nm.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        u0i.a(textView2);
        mme mmeVar = new mme((byte) 19, context, this);
        this.L = mmeVar;
        mmeVar.setOrientation(0);
        this.M = new r89[3];
        int i11 = 0;
        while (true) {
            r89[] r89VarArr2 = this.M;
            if (i11 >= r89VarArr2.length) {
                break;
            }
            r89VarArr2[i11] = new r89(context);
            if (i11 != 0) {
                if (i11 != i6) {
                    if (i11 != i7) {
                        i4 = i6;
                    } else {
                        i4 = i6;
                        this.M[i11].a(2131231175, fj6.M0(2131750318, null), false);
                        this.M[i11].setOnClickListener(onClickListener4);
                    }
                } else {
                    i4 = i6;
                    this.M[i11].a(2131231109, fj6.M0(2131750305, null), false);
                    this.M[i11].setOnClickListener(onClickListener3);
                }
            } else {
                i4 = i6;
                this.M[i11].a(2131231126, fj6.M0(2131750313, null), false);
                this.M[i11].setOnClickListener(onClickListener2);
            }
            this.M[i11].setBackground(yle.X(0, 285212671, 16, 16));
            u0i.b(this.M[i11], 0.075f, 1.5f);
            mme mmeVar2 = this.L;
            r89 r89Var = this.M[i11];
            if (i11 != r89VarArr.length - 1) {
                i5 = 11;
            } else {
                i5 = 0;
            }
            mmeVar2.addView(r89Var, euh.q(0, 56, 1.0f, 119, 0, 0, i5, 0));
            i11++;
            i6 = i4;
            i7 = 2;
        }
        r89 r89Var2 = new r89(context);
        this.N = r89Var2;
        r89Var2.a(2131231099, fj6.M0(2131742516, null), false);
        r89Var2.setBackground(yle.X(0, 285212671, 16, 16));
        u0i.b(r89Var2, 0.075f, 1.5f);
        r89Var2.setVisibility(8);
        this.L.addView(r89Var2, i6, euh.q(0, 56, 1.0f, 119, 0, 0, 11, 0));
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
                this.O = frameLayout;
                this.f[i12].addView(frameLayout, euh.r(-1, 144, 119));
                cg0 cg0Var2 = new cg0(context);
                this.P = cg0Var2;
                cg0Var2.setRoundRadius(nm.M(41.0f));
                frameLayout.addView(cg0Var2, euh.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i12] = new od6(context, null);
                this.r[i12].setTextColor(-1);
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(nm.o());
                this.r[i12].setSingleLine();
                od6 od6Var2 = this.r[i12];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                od6Var2.setEllipsize(truncateAt);
                this.r[i12].setGravity(17);
                frameLayout.addView(this.r[i12], euh.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.H[i12] = new od6(context, null);
                this.H[i12].setTextColor(yle.u0(yle.d5, uleVar));
                this.H[i12].setTextSize(1, 14.0f);
                ane.G(this.H[i12], yle.Rc, uleVar);
                this.H[i12].setLineSpacing(nm.M(2.0f), 1.0f);
                this.H[i12].setDisablePaddingsOffsetY(true);
                this.H[i12].setSingleLine();
                this.H[i12].setGravity(17);
                this.H[i12].setEllipsize(truncateAt);
                frameLayout.addView(this.H[i12], euh.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i12 == 4) {
                u3b u3bVar = new u3b(context, uleVar);
                this.Q = u3bVar;
                this.f[i12].addView(u3bVar, euh.o(-1, -2));
                View view = this.f[i12];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = euh.d(-1, -2.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i12] = d;
                addView(view, d);
                i12++;
            } else {
                this.r[i12] = new od6(context, null);
                od6[] od6VarArr = this.r;
                if (i12 == 3) {
                    od6VarArr[i12].setTextColor(-1);
                } else {
                    od6VarArr[i12].setTextColor(yle.u0(yle.d5, uleVar));
                }
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(nm.o());
                this.r[i12].setGravity(17);
                LinearLayout linearLayout = this.f[i12];
                od6 od6Var3 = this.r[i12];
                if (i12 == 3) {
                    i = 10;
                } else {
                    i = 0;
                }
                linearLayout.addView(od6Var3, euh.t(-1, -2, 17, 24, i, 24, 0));
                if (i12 == 0) {
                    this.f[i12].addView(this.s, euh.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i12].addView(this.w, euh.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.H[i12] = new od6(context, null);
                    od6[] od6VarArr2 = this.H;
                    if (i12 == 3) {
                        od6VarArr2[i12].setTextColor(yle.q1(0.75f, -1));
                    } else {
                        od6VarArr2[i12].setTextColor(yle.u0(yle.d5, uleVar));
                    }
                    this.H[i12].setTextSize(1, 14.0f);
                    this.H[i12].setGravity(17);
                    ane.G(this.H[i12], yle.Rc, uleVar);
                    this.H[i12].setLineSpacing(nm.M(2.0f), 1.0f);
                    this.H[i12].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.H[i12], euh.e(-2, -2, 17));
                    this.y.addView(this.T, euh.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout2 = this.f[i12];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
                    if (i12 == 3) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    LinearLayout.LayoutParams t = euh.t(-1, -2, 17, 24, 0, 24, i3);
                    layoutParamsArr2[i12] = t;
                    linearLayout2.addView(frameLayout2, t);
                } else {
                    this.H[i12] = new od6(context, null);
                    od6[] od6VarArr3 = this.H;
                    if (i12 == 3) {
                        od6VarArr3[i12].setTextColor(yle.q1(0.75f, -1));
                    } else {
                        od6VarArr3[i12].setTextColor(yle.u0(yle.d5, uleVar));
                    }
                    this.H[i12].setTextSize(1, 14.0f);
                    this.H[i12].setGravity(17);
                    ane.G(this.H[i12], yle.Rc, uleVar);
                    this.H[i12].setLineSpacing(nm.M(2.0f), 1.0f);
                    this.H[i12].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout3 = this.f[i12];
                    od6 od6Var4 = this.H[i12];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.I;
                    if (i12 == 3) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    LinearLayout.LayoutParams t2 = euh.t(-1, -2, 17, 24, 0, 24, i2);
                    layoutParamsArr3[i12] = t2;
                    linearLayout3.addView(od6Var4, t2);
                }
                LinearLayout.LayoutParams layoutParams = this.I[i12];
                if (i12 == 3) {
                    f4 = 6.0f;
                } else {
                    if (i12 == 1) {
                        f3 = 7.33f;
                    } else if (this.g0[0] == null) {
                        f3 = 9.0f;
                    } else {
                        f3 = 5.66f;
                    }
                    f4 = f3 - 4.0f;
                }
                layoutParams.topMargin = nm.M(f4);
                this.J[i12] = new i35(context);
                this.J[i12].setVisibility(8);
                this.J[i12].setPadding(nm.M(30.0f), nm.M(2.0f), nm.M(30.0f), nm.M(2.0f));
                if (i12 == 0) {
                    this.K = this.J[i12].getTextPaint();
                }
                this.f[i12].addView(this.J[i12], euh.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i12 == 0) {
                this.f[i12].addView(this.L, euh.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i12];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            if (i12 == 2) {
                f5 = 32.0f;
            } else {
                f5 = 170.0f;
            }
            ViewGroup.LayoutParams d2 = euh.d(-1, -2.0f, 119, 16.0f, f5, 16.0f, 0.0f);
            layoutParamsArr4[i12] = d2;
            addView(view2, d2);
            i12++;
        }
        addView(this.b, euh.d(160, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        k4b k4bVar = new k4b(context);
        this.c = k4bVar;
        addView(k4bVar, euh.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setBackground(yle.I(nm.M(f2), 620756991));
        imageView.setImageResource(2131232111);
        u0i.a(imageView);
        addView(imageView, euh.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new ko3(runnable, (byte) 11));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.V = imageView2;
        imageView2.setImageResource(2131231117);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(yle.d0(553648127, 1, -1));
        u0i.a(imageView2);
        if (b1bVar != null) {
            addView(imageView2, euh.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(b1bVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.W = imageView3;
        imageView3.setContentDescription(fj6.M0(2131754874, null));
        imageView3.setImageResource(2131231762);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(yle.d0(553648127, 1, -1));
        u0i.a(imageView3);
        addView(imageView3, euh.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        r45 r45Var = new r45(context);
        this.n = r45Var;
        r45Var.b(fj6.M0(2131749616, null), true);
        u45 u45Var = r45Var.a;
        if (u45Var.w == null) {
            w9b w9bVar = new w9b(2, 12);
            u45Var.w = w9bVar;
            w9bVar.h = 5.0f;
        }
        u45Var.g();
        r45Var.setScaleX(1.2f);
        r45Var.setScaleY(1.2f);
        addView(r45Var, euh.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        r45Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new o4b(this, (byte) 1));
        this.F0.addListener(new p4b(this, (byte) 4));
        this.F0.setDuration(320L);
        this.F0.setInterpolator(i63.g);
        this.F0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.C0;
        float f5 = this.D0;
        RadialGradient[] radialGradientArr = this.v0;
        jsc[] jscVarArr = this.g0;
        Matrix[] matrixArr = this.w0;
        Paint[] paintArr = this.u0;
        int i2 = 0;
        if (i == 0) {
            if (f5 > 0.0f && jscVarArr[2] != null) {
                paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f));
                matrixArr[2].reset();
                matrixArr[2].postTranslate(f, f2);
                radialGradientArr[2].setLocalMatrix(matrixArr[2]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
                jsc jscVar = jscVarArr[2];
                i2 = so2.l(so2.p(so2.f(0.25f, jscVar.edge_color | (-16777216), jscVar.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
            }
            if (this.D0 < 1.0f && jscVarArr[1] != null) {
                paintArr[1].setAlpha((int) ((1.0f - this.D0) * this.f0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                jsc jscVar2 = jscVarArr[1];
                return so2.l(so2.p(so2.f(0.25f, jscVar2.edge_color | (-16777216), jscVar2.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
            }
            return i2;
        }
        if (f5 < 1.0f && jscVarArr[1] != null) {
            paintArr[1].setAlpha((int) (this.f0.a(1) * 255.0f));
            matrixArr[1].reset();
            matrixArr[1].postTranslate(f, f2);
            radialGradientArr[1].setLocalMatrix(matrixArr[1]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
            jsc jscVar3 = jscVarArr[1];
            i2 = so2.l(so2.p(so2.f(0.25f, jscVar3.edge_color | (-16777216), jscVar3.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
        }
        if (this.D0 > 0.0f && jscVarArr[2] != null) {
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f * this.D0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            jsc jscVar4 = jscVarArr[2];
            return so2.l(so2.p(so2.f(0.25f, jscVar4.edge_color | (-16777216), jscVar4.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        return i2;
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        int i;
        canvas.save();
        canvas.translate(f, f2);
        jsc[] jscVarArr = this.g0;
        jsc jscVar = jscVarArr[1];
        int i2 = 0;
        if (jscVar == null) {
            i = 0;
        } else {
            i = jscVar.pattern_color | (-16777216);
        }
        jsc jscVar2 = jscVarArr[2];
        if (jscVar2 != null) {
            i2 = jscVar2.pattern_color | (-16777216);
        }
        int f5 = so2.f(this.D0, i, i2);
        an[] anVarArr = this.B0;
        anVarArr[1].k(Integer.valueOf(f5));
        s0b.a(canvas, 0, anVarArr[1], f3, f4, this.f0.a(1), this.E0);
        canvas.restore();
    }

    public void d(defpackage.x3b r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r4b.d(x3b):void");
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        float max;
        jsc[] jscVarArr;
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
        k4b k4bVar;
        float max2;
        r89 r89Var;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = nm.M(80.0f) + nm.Y1(this.f0.a(1), nm.M(8.0f), nm.M(24.0f));
        x3b x3bVar = this.f0;
        if ((x3bVar.b(0) && x3bVar.b(2)) || ((x3bVar.b(2) && x3bVar.b(3)) || (x3bVar.b(3) && x3bVar.b(0)))) {
            max = 1.0f;
        } else {
            max = Math.max(x3bVar.a(0), Math.max(x3bVar.a(2), x3bVar.a(3)));
        }
        int i2 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
        jsc[] jscVarArr2 = this.g0;
        if (i2 > 0 && jscVarArr2[0] != null) {
            if (this.x0 != null && this.f0.a(2) >= 1.0f) {
                jscVarArr = jscVarArr2;
            } else {
                Paint[] paintArr = this.u0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.w0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.v0[0].setLocalMatrix(matrixArr[0]);
                jscVarArr = jscVarArr2;
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paintArr[0]);
            }
            if (this.x0 != null && this.f0.a(2) > 0.0f) {
                Paint paint = this.z0;
                paint.setAlpha((int) (this.f0.a(2) * 255.0f));
                Matrix matrix = this.y0;
                matrix.reset();
                matrix.postTranslate(getWidth() / 2.0f, 0.4f * realHeight);
                this.x0.setLocalMatrix(matrix);
                canvas.drawRect(0.0f, 0.0f, getWidth(), realHeight, paint);
            }
        } else {
            jscVarArr = jscVarArr2;
        }
        if (this.f0.a(1) > 0.0f) {
            f = width;
            f2 = M;
            int b = b(f, f2, getWidth(), realHeight, canvas);
            realHeight = realHeight;
            k(b);
        } else {
            f = width;
            f2 = M;
        }
        jsc jscVar = jscVarArr[0];
        int[] iArr4 = this.K0;
        int[] iArr5 = this.J0;
        int[] iArr6 = this.I0;
        if (jscVar != null) {
            int i3 = 0;
            while (i3 < iArr6.length) {
                jsc jscVar2 = jscVarArr[0];
                iArr5[i3] = jscVar2.text_color | (-16777216);
                iArr6[i3] = so2.f(0.25f, jscVar2.edge_color | (-16777216), jscVar2.pattern_color | (-16777216));
                iArr4[i3] = jscVarArr[0].pattern_color | (-16777216);
                i3++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        k4b k4bVar2 = this.c;
        if (k4bVar2.s == null && k4bVar2.w == null && k4bVar2.x == null) {
            r4bVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            k4bVar = k4bVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            e4b e4bVar = k4bVar2.s;
            float f10 = k4bVar2.y;
            int[] iArr7 = this.J0;
            int[] iArr8 = this.I0;
            int[] iArr9 = this.K0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            r4bVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            k4bVar2.a(canvas2, e4bVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            k4bVar2.a(canvas2, k4bVar2.w, k4bVar2.H, width2, realHeight, iArr7, iArr8, iArr9);
            k4bVar2.a(canvas2, k4bVar2.x, k4bVar2.I, width2, realHeight, iArr7, iArr8, iArr9);
            k4bVar = k4bVar2;
            r4bVar.invalidate();
        }
        if (i2 > 0 && jscVarArr[0] != null) {
            int i4 = iArr3[iArr3.length / 2];
            x3b x3bVar2 = r4bVar.f0;
            if (x3bVar2.b(0) && x3bVar2.b(3)) {
                max2 = 1.0f;
            } else {
                max2 = Math.max(x3bVar2.a(0), x3bVar2.a(3));
            }
            int i5 = (max2 > f7 ? 1 : (max2 == f7 ? 0 : -1));
            an[] anVarArr = r4bVar.B0;
            if (i5 > 0) {
                canvas2.save();
                canvas2.translate(f4, f3);
                anVarArr[0].k(Integer.valueOf(i4));
                float f11 = realHeight;
                s0b.a(canvas, 0, anVarArr[0], r4bVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (r4bVar.f0.a(2) > f7) {
                canvas.save();
                anVarArr[0].k(Integer.valueOf(i4));
                float f12 = realHeight;
                RectF rectF = nm.P;
                LinearLayout[] linearLayoutArr = r4bVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = r4bVar.O;
                float x2 = frameLayout.getX() + x;
                cg0 cg0Var = r4bVar.P;
                rectF.set(cg0Var.getX() + x2, cg0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), cg0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + cg0Var.getWidth(), cg0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + cg0Var.getHeight());
                s0b.c(canvas, anVarArr[0], r4bVar.getWidth(), f12 * 0.7f, 1.0f, rectF, r4bVar.f0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i6 = 0;
            while (true) {
                r89[] r89VarArr = r4bVar.M;
                if (i6 > r89VarArr.length) {
                    break;
                }
                if (i6 < r89VarArr.length) {
                    r89Var = r89VarArr[i6];
                } else {
                    r89Var = r4bVar.N;
                }
                int[] iArr10 = iArr2;
                if (yle.G1(r89Var.getBackground(), iArr10[Utilities.j(Math.round((((r89Var.getWidth() / f8) + r89Var.getX()) / r4bVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    r89Var.invalidate();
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
                yle.G1(textView.getBackground(), i8, false);
            }
            if (k4bVar.s != null || k4bVar.w != null || k4bVar.x != null) {
                r4bVar.H[0].setTextColor(i7);
            }
            if (r4bVar.f0.a(2) > f7) {
                if (r4bVar.H0 == null) {
                    r4bVar.H0 = new w9b(i, 12);
                }
                FrameLayout frameLayout2 = r4bVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = r4bVar.G0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                r4bVar.H0.g(rectF2);
                r4bVar.H0.d();
                r4bVar.H0.a(canvas2, yle.q1(r4bVar.f0.a(2), -1));
                r4bVar.invalidate();
            }
        }
        if (r4bVar.f0.a(1) > f7) {
            r4bVar.c(f4, f3, r4bVar.getWidth(), r4bVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, jsc jscVar) {
        if (jscVar == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, nm.M(200.0f), new int[]{jscVar.center_color | (-16777216), jscVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.v0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, nm.M(168.0f), new int[]{jscVar.center_color | (-16777216), jscVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
            this.x0 = radialGradient2;
            this.z0.setShader(radialGradient2);
        }
        Matrix[] matrixArr = this.w0;
        if (matrixArr[i] == null) {
            matrixArr[i] = new Matrix();
        }
        this.u0[i].setShader(radialGradientArr[i]);
    }

    public final void f(org.telegram.tgnet.tl.TL_stars.StarGift r20, boolean r21, boolean r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r4b.f(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean):void");
    }

    public final void g(int i, psc pscVar, boolean z) {
        if (pscVar != null) {
            psc[] pscVarArr = this.A0;
            if (pscVarArr[i] != pscVar) {
                pscVarArr[i] = pscVar;
                this.B0[i].i(pscVar.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.f0.d(0);
        float f = 10.0f;
        jsc[] jscVarArr = this.g0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            if (jscVarArr[0] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[0].getMeasuredHeight() + nm.M(160.0f) + nm.M(f);
        } else if (this.f0.d(1)) {
            if (jscVarArr[1] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[1].getMeasuredHeight() + nm.M(160.0f) + nm.M(f);
        } else {
            if (this.f0.d(2)) {
                M = nm.M(64.0f);
                measuredHeight = linearLayoutArr[2].getMeasuredHeight();
            } else if (this.f0.d(3)) {
                M = nm.M(160.0f);
                measuredHeight = linearLayoutArr[3].getMeasuredHeight();
            } else if (!this.f0.d(4)) {
                return 0;
            } else {
                u3b u3bVar = this.Q;
                if (u3bVar.getMeasuredHeight() > 0) {
                    return u3bVar.getMeasuredHeight();
                }
                return nm.M(550.0f);
            }
            return measuredHeight + M;
        }
    }

    public float getRealHeight() {
        float f;
        float f2;
        int M;
        jsc[] jscVarArr = this.g0;
        float f3 = 10.0f;
        if (jscVarArr[0] != null) {
            f = 24.0f;
        } else {
            f = 10.0f;
        }
        int M2 = nm.M(160.0f) + nm.M(f);
        LinearLayout[] linearLayoutArr = this.f;
        float a = (this.f0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M2)) + 0.0f;
        if (jscVarArr[1] != null) {
            f2 = 24.0f;
        } else {
            f2 = 10.0f;
        }
        int M3 = nm.M(160.0f) + nm.M(f2);
        float a2 = (this.f0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + nm.M(64.0f))) + (this.f0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + M3)) + a;
        if (jscVarArr[0] != null) {
            f3 = 24.0f;
        }
        int M4 = nm.M(f3);
        float a3 = (this.f0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + nm.M(160.0f) + M4)) + a2;
        u3b u3bVar = this.Q;
        if (u3bVar.getMeasuredHeight() > 0) {
            M = u3bVar.getMeasuredHeight();
        } else {
            M = nm.M(550.0f);
        }
        return (this.f0.a(4) * M) + a3;
    }

    public jsc getUpgradeBackdropAttribute() {
        int i = (this.D0 > 0.5f ? 1 : (this.D0 == 0.5f ? 0 : -1));
        jsc[] jscVarArr = this.g0;
        if (i > 0) {
            return jscVarArr[2];
        }
        return jscVarArr[1];
    }

    public cg0 getUpgradeImageView() {
        int i = (this.D0 > 0.5f ? 1 : (this.D0 == 0.5f ? 0 : -1));
        cg0[] cg0VarArr = this.d;
        if (i > 0) {
            return cg0VarArr[2];
        }
        return cg0VarArr[1];
    }

    public lsc getUpgradeImageViewAttribute() {
        int i = (this.D0 > 0.5f ? 1 : (this.D0 == 0.5f ? 0 : -1));
        lsc[] lscVarArr = this.e;
        if (i > 0) {
            return lscVarArr[2];
        }
        return lscVarArr[1];
    }

    public psc getUpgradePatternAttribute() {
        return this.A0[1];
    }

    public final void h(int r7, java.lang.CharSequence r8, java.lang.CharSequence r9, android.text.SpannableStringBuilder r10, android.text.SpannableStringBuilder r11, org.telegram.tgnet.TLObject r12, android.text.Spannable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r4b.h(int, java.lang.CharSequence, java.lang.CharSequence, android.text.SpannableStringBuilder, android.text.SpannableStringBuilder, org.telegram.tgnet.TLObject, android.text.Spannable):void");
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        int i;
        mme mmeVar = this.L;
        mmeVar.setVisibility(0);
        r89[] r89VarArr = this.M;
        r89VarArr[0].setAlpha(1.0f);
        r89VarArr[0].a(2131231126, fj6.M0(2131750313, null), false);
        r89VarArr[0].setOnClickListener(onClickListener);
        if (onClickListener2 != null) {
            i = 0;
        } else {
            i = 8;
        }
        r89 r89Var = this.N;
        r89Var.setVisibility(i);
        r89Var.setOnClickListener(onClickListener2);
        r89VarArr[1].a(2131231109, fj6.M0(2131750305, null), false);
        r89VarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) r89VarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        r89VarArr[2].setVisibility(8);
        mmeVar.requestLayout();
    }

    public final void l() {
        od6[] od6VarArr;
        jsc[] jscVarArr;
        od6 od6Var;
        int i;
        int i2;
        int i3;
        int i4;
        od6[] od6VarArr2 = this.r;
        if (od6VarArr2 != null && (od6VarArr = this.H) != null && (jscVarArr = this.g0) != null) {
            int u0 = yle.u0(yle.d5, this.a);
            for (int i5 = 0; i5 < 2; i5++) {
                od6 od6Var2 = od6VarArr2[i5];
                if (od6Var2 != null && od6VarArr[i5] != null) {
                    if (jscVarArr[Math.min(1, i5)] == null) {
                        i = u0;
                    } else {
                        i = -1;
                    }
                    od6Var2.setTextColor(i);
                    od6 od6Var3 = od6VarArr[i5];
                    if (i5 != 0 && i5 != 2) {
                        jsc jscVar = jscVarArr[1];
                        if (jscVar == null) {
                            i3 = u0;
                        } else {
                            i3 = jscVar.text_color | (-16777216);
                        }
                        jsc jscVar2 = jscVarArr[2];
                        if (jscVar2 == null) {
                            i4 = u0;
                        } else {
                            i4 = jscVar2.text_color | (-16777216);
                        }
                        i2 = so2.f(this.D0, i3, i4);
                    } else {
                        jsc jscVar3 = jscVarArr[i5];
                        if (jscVar3 == null) {
                            i2 = u0;
                        } else {
                            i2 = (-16777216) | jscVar3.text_color;
                        }
                    }
                    od6Var3.setTextColor(i2);
                }
            }
            if (od6VarArr.length > 2 && (od6Var = od6VarArr[2]) != null) {
                jsc jscVar4 = jscVarArr[0];
                if (jscVar4 != null) {
                    u0 = jscVar4.text_color | (-16777216);
                }
                od6Var.setTextColor(u0);
            }
        }
    }

    public final void m() {
        boolean z = this.n0;
        r89[] r89VarArr = this.M;
        if (!z && !this.m0) {
            r89VarArr[0].setAlpha(0.5f);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
            spannableStringBuilder.setSpan(new to2(2131232257, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) fj6.M0(2131750313, null));
            r89VarArr[0].a(2131231126, spannableStringBuilder, false);
            return;
        }
        r89VarArr[0].setAlpha(1.0f);
        r89VarArr[0].a(2131231126, fj6.M0(2131750313, null), false);
    }

    public final void n() {
        this.r0 = nm.O(33.33f) / nm.O(160.0f);
        FrameLayout frameLayout = this.b;
        od6[] od6VarArr = this.r;
        this.p0 = ((((Math.min(od6VarArr[2].getPaint().measureText(od6VarArr[2].getText().toString()), od6VarArr[2].getWidth()) + od6VarArr[2].getWidth()) / 2.0f) + (od6VarArr[2].getX() + (-frameLayout.getLeft()))) + nm.M(24.0f)) - (nm.M(126.67f) / 2.0f);
        this.q0 = (nm.M(124.0f) + (-frameLayout.getTop())) - (nm.M(126.67f) / 2.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        an[] anVarArr = this.B0;
        anVarArr[0].a();
        anVarArr[1].a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an[] anVarArr = this.B0;
        anVarArr[0].b();
        anVarArr[1].b();
        nm.r(this.t0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f0.b(2)) {
            n();
            d(this.f0);
        }
    }

    public void setInWallet(boolean z) {
        if (this.m0 == z) {
            return;
        }
        this.m0 = z;
        m();
    }

    public void setPreviewAttributes(w0b w0bVar) {
        x3b x3bVar = this.f0;
        if (x3bVar != null && x3bVar.b == 1 && isAttachedToWindow()) {
            nm.r(this.t0);
            ValueAnimator valueAnimator = this.s0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.s0 = null;
            }
            int i = 1 - this.C0;
            this.C0 = i;
            cg0[] cg0VarArr = this.d;
            ic9 x = cg0VarArr[2 - i].getImageReceiver().x();
            ic9 x2 = cg0VarArr[this.C0 + 1].getImageReceiver().x();
            if (x2 != null && x != null) {
                x2.P(false, x.p());
            }
            int i2 = this.C0 + 1;
            jsc jscVar = w0bVar.a;
            this.g0[i2] = jscVar;
            e(i2, jscVar);
            g(1, w0bVar.b, true);
            int i3 = this.C0 + 1;
            lsc lscVar = w0bVar.c;
            lsc[] lscVarArr = this.e;
            lscVarArr[i3] = lscVar;
            l9b.m1(cg0VarArr[i3].getImageReceiver(), lscVarArr[this.C0 + 1].document, 160);
            a();
            float f = this.C0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.s0 = ofFloat;
            ofFloat.addUpdateListener(new o4b(this, (byte) 0));
            this.s0.addListener(new p4b(this, (byte) 3));
            this.s0.setDuration(320L);
            this.s0.setInterpolator(i63.h);
            this.s0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<xrc> arrayList) {
        this.h0 = new fg0(h7b.j(arrayList, lsc.class));
        this.i0 = new fg0(h7b.j(arrayList, psc.class));
        this.j0 = new fg0(h7b.j(arrayList, jsc.class));
        this.H[1].setTextSize(1, 14.0f);
        this.L.setVisibility(8);
        this.D0 = 0.0f;
        this.C0 = 0;
        g(1, (psc) this.i0.e(), true);
        lsc[] lscVarArr = this.e;
        lscVarArr[1] = (lsc) this.h0.e();
        cg0[] cg0VarArr = this.d;
        l9b.m1(cg0VarArr[1].getImageReceiver(), lscVarArr[1].document, 160);
        jsc jscVar = (jsc) this.j0.e();
        this.g0[1] = jscVar;
        e(1, jscVar);
        lscVarArr[2] = (lsc) this.h0.f;
        l9b.m1(cg0VarArr[2].getImageReceiver(), lscVarArr[2].document, 160);
        qwa qwaVar = this.t0;
        nm.r(qwaVar);
        nm.i3(qwaVar, 2500L);
        invalidate();
    }

    public void setResellPrice(uk ukVar) {
        boolean z;
        boolean z2;
        float f;
        boolean l = ukVar.l();
        vk vkVar = ukVar.a;
        this.R = !l;
        od6[] od6VarArr = this.H;
        TextView textView = this.T;
        if (!l) {
            vk vkVar2 = vk.b;
            if (vkVar == vkVar2) {
                z = true;
            } else {
                z = false;
            }
            if (vkVar == vkVar2) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str = "⭐️ " + ((Object) l9b.P0(ukVar.q(), 1.0f, ','));
            if (vkVar == vkVar2) {
                f = 1.3f;
            } else {
                f = 0.9f;
            }
            textView.setText(l9b.B1(fj6.V(null, null, 2131749529, l9b.f1(z2, str, f, null)), z));
            jsc jscVar = this.g0[0];
            textView.setBackground(yle.Z(nm.M(12.0f), so2.f(0.25f, jscVar.edge_color | (-16777216), jscVar.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.o0 = true;
            ViewPropertyAnimator duration = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).setListener(new p4b(this, (byte) 0)).start();
            od6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(i63Var).start();
        } else {
            ViewPropertyAnimator duration2 = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            i63 i63Var2 = i63.h;
            duration2.setInterpolator(i63Var2).setListener(new p4b(this, (byte) 2)).setListener(new p4b(this, (byte) 1)).start();
            od6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(i63Var2).start();
        }
        boolean z3 = this.R;
        r89[] r89VarArr = this.M;
        if (z3) {
            r89VarArr[2].a(2131231124, fj6.M0(2131750312, null), true);
        } else {
            r89VarArr[2].a(2131231125, fj6.M0(2131750326, null), true);
        }
        r89VarArr[2].setOnClickListener(this.d0);
    }

    public void setShowOptions(boolean z) {
        this.a0 = z;
        d(this.f0);
    }

    public void setStatusPill(CharSequence charSequence) {
        this.l0 = charSequence;
    }

    public void setWalletCard(boolean z) {
        int i;
        int i2;
        r89 r89Var = this.M[1];
        if (z) {
            i = 2131231101;
            i2 = 2131742509;
        } else {
            i = 2131231098;
            i2 = 2131742517;
        }
        r89Var.a(i, fj6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        float f;
        r89 r89Var = this.M[1];
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        r89Var.setAlpha(f);
    }

    public void setWearPreview(TLObject tLObject) {
        String lowerCase;
        String str;
        String str2;
        if (tLObject instanceof k2d) {
            str2 = faf.r((k2d) tLObject);
            str = fj6.M0(2131747358, null);
        } else if (tLObject instanceof bxb) {
            bxb bxbVar = (bxb) tLObject;
            String str3 = bxbVar.title;
            boolean V = qe2.V(bxbVar);
            int i = bxbVar.participants_count;
            if (V) {
                if (i > 1) {
                    lowerCase = fj6.H(',', "Subscribers", i);
                } else {
                    lowerCase = fj6.M0(2131751313, null);
                }
            } else if (i > 1) {
                lowerCase = fj6.H(',', "Members", i);
            } else {
                lowerCase = fj6.M0(2131754872, null).toLowerCase();
            }
            str = lowerCase;
            str2 = str3;
        } else {
            return;
        }
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.n(tLObject);
        this.P.g(tLObject, sd0Var);
        this.r[2].setText(str2);
        this.H[2].setText(str);
        n();
        d(this.f0);
    }

    public void k(int i) {
    }
}
