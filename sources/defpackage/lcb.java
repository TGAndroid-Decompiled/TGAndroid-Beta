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
public class lcb extends FrameLayout {
    public final TL_stars.starGiftAttributePattern[] A0;
    public final pm[] B0;
    public int C0;
    public float D0;
    public float E0;
    public ValueAnimator F0;
    public final RectF G0;
    public final mi6[] H;
    public qhb H0;
    public final LinearLayout.LayoutParams[] I;
    public final int[] I0;
    public final g65[] J;
    public final int[] J0;
    public final TextPaint K;
    public final int[] K0;
    public final y6c L;
    public final je9[] M;
    public final je9 N;
    public final FrameLayout O;
    public final xf0 P;
    public final obb Q;
    public boolean R;
    public boolean S;
    public final TextView T;
    public final ImageView U;
    public final ImageView V;
    public final ImageView W;
    public final f6c a;
    public boolean a0;
    public final FrameLayout b;
    public Boolean b0;
    public final ecb c;
    public final View.OnClickListener c0;
    public final xf0[] d;
    public final View.OnClickListener d0;
    public final TL_stars.starGiftAttributeModel[] e;
    public final View.OnClickListener e0;
    public final LinearLayout[] f;
    public rbb f0;
    public final TL_stars.starGiftAttributeBackdrop[] g0;
    public final FrameLayout.LayoutParams[] h;
    public ag0 h0;
    public ag0 i0;
    public ag0 j0;
    public boolean k0;
    public CharSequence l0;
    public boolean m0;
    public final p75 n;
    public boolean n0;
    public boolean o0;
    public float p0;
    public float q0;
    public final mi6[] r;
    public float r0;
    public final mi6 s;
    public ValueAnimator s0;
    public final ibb t0;
    public final Paint[] u0;
    public final RadialGradient[] v0;
    public final TextView w;
    public final Matrix[] w0;
    public int x;
    public RadialGradient x0;
    public final FrameLayout y;
    public final Matrix y0;
    public final Paint z0;

    public lcb(Context context, f6c f6cVar, Runnable runnable, View.OnClickListener onClickListener, v8b v8bVar, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, View.OnClickListener onClickListener4, View.OnClickListener onClickListener5, View.OnClickListener onClickListener6) {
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
        je9[] je9VarArr;
        int i5;
        this.d = new xf0[5];
        this.e = new TL_stars.starGiftAttributeModel[3];
        this.f = new LinearLayout[5];
        this.h = new FrameLayout.LayoutParams[5];
        this.r = new mi6[5];
        this.H = new mi6[5];
        this.I = new LinearLayout.LayoutParams[5];
        this.J = new g65[5];
        this.f0 = new rbb(0, 0);
        this.g0 = new TL_stars.starGiftAttributeBackdrop[3];
        int i6 = 2;
        this.t0 = new ibb(this, (byte) 2);
        this.u0 = new Paint[3];
        this.v0 = new RadialGradient[3];
        this.w0 = new Matrix[3];
        this.y0 = new Matrix();
        int i7 = 1;
        this.z0 = new Paint(1);
        this.A0 = new TL_stars.starGiftAttributePattern[2];
        this.B0 = new pm[2];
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
            pm[] pmVarArr = this.B0;
            f = 28.0f;
            if (i9 >= pmVarArr.length) {
                break;
            }
            pmVarArr[i9] = new pm(cm.M(28.0f), this);
            i9++;
        }
        this.E0 = 1.0f;
        this.G0 = new RectF();
        this.I0 = new int[12];
        this.J0 = new int[12];
        this.K0 = new int[12];
        this.a = f6cVar;
        this.c0 = onClickListener4;
        this.d0 = onClickListener5;
        this.e0 = onClickListener6;
        setWillNotDraw(false);
        this.b = new FrameLayout(context);
        int i10 = 0;
        while (true) {
            xf0[] xf0VarArr = this.d;
            float f6 = 0.0f;
            f2 = f;
            if (i10 >= xf0VarArr.length) {
                break;
            }
            xf0VarArr[i10] = new c25(context, (byte) 1);
            this.d[i10].setLayerNum(6660);
            if (i10 > 0) {
                this.d[i10].getImageReceiver().v1 = (short) 1;
            }
            this.b.addView(this.d[i10], zdf.e(-1, -1, 119));
            xf0 xf0Var = this.d[i10];
            if (i10 == 0) {
                f6 = 1.0f;
            }
            xf0Var.setAlpha(f6);
            i10++;
            f = f2;
        }
        mi6 mi6Var = new mi6(context, null);
        this.s = mi6Var;
        mi6Var.setTextSize(1, 12.0f);
        mi6Var.setGravity(17);
        m7c.X(mi6Var, j6c.A6, f6cVar);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        mi6Var.setPadding(cm.M(4.0f), 0, cm.M(4.0f), 0);
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setOnClickListener(new hcb(this, (byte) 0));
        nkf.b(textView, 0.05f, 1.25f);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        textView.setLinkTextColor(-1);
        textView.setPadding(cm.M(7.0f), 0, cm.M(7.0f), 0);
        TextView textView2 = new TextView(context);
        this.T = textView2;
        textView2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        textView2.setTextSize(1, 13.0f);
        textView2.setTextColor(-1);
        textView2.setTypeface(cm.o());
        textView2.setAlpha(0.0f);
        textView2.setScaleX(0.4f);
        textView2.setScaleY(0.4f);
        textView2.setVisibility(8);
        textView2.setGravity(17);
        nkf.a(textView2);
        y6c y6cVar = new y6c((byte) 18, context, this);
        this.L = y6cVar;
        y6cVar.setOrientation(0);
        this.M = new je9[3];
        int i11 = 0;
        while (true) {
            je9[] je9VarArr2 = this.M;
            if (i11 >= je9VarArr2.length) {
                break;
            }
            je9VarArr2[i11] = new je9(context);
            if (i11 != 0) {
                if (i11 != i7) {
                    if (i11 != i6) {
                        i4 = i7;
                    } else {
                        i4 = i7;
                        this.M[i11].a(2131231174, on6.M0(2131750365, null), false);
                        this.M[i11].setOnClickListener(onClickListener4);
                    }
                } else {
                    i4 = i7;
                    this.M[i11].a(2131231108, on6.M0(2131750352, null), false);
                    this.M[i11].setOnClickListener(onClickListener3);
                }
            } else {
                i4 = i7;
                this.M[i11].a(2131231125, on6.M0(2131750360, null), false);
                this.M[i11].setOnClickListener(onClickListener2);
            }
            this.M[i11].setBackground(j6c.W(0, 285212671, 16, 16));
            nkf.b(this.M[i11], 0.075f, 1.5f);
            y6c y6cVar2 = this.L;
            je9 je9Var = this.M[i11];
            if (i11 != je9VarArr.length - 1) {
                i5 = 11;
            } else {
                i5 = 0;
            }
            y6cVar2.addView(je9Var, zdf.q(0, 56, 1.0f, 119, 0, 0, i5, 0));
            i11++;
            i7 = i4;
            i6 = 2;
        }
        je9 je9Var2 = new je9(context);
        this.N = je9Var2;
        je9Var2.a(2131231098, on6.M0(2131742624, null), false);
        je9Var2.setBackground(j6c.W(0, 285212671, 16, 16));
        nkf.b(je9Var2, 0.075f, 1.5f);
        je9Var2.setVisibility(8);
        this.L.addView(je9Var2, i7, zdf.q(0, 56, 1.0f, 119, 0, 0, 11, 0));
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
                this.f[i12].addView(frameLayout, zdf.r(-1, 144, 119));
                xf0 xf0Var2 = new xf0(context);
                this.P = xf0Var2;
                xf0Var2.setRoundRadius(cm.M(41.0f));
                frameLayout.addView(xf0Var2, zdf.d(82, 82.0f, 49, 0.0f, 2.0f, 0.0f, 0.0f));
                this.r[i12] = new mi6(context, null);
                this.r[i12].setTextColor(-1);
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(cm.o());
                this.r[i12].setSingleLine();
                mi6 mi6Var2 = this.r[i12];
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                mi6Var2.setEllipsize(truncateAt);
                this.r[i12].setGravity(17);
                frameLayout.addView(this.r[i12], zdf.d(-1, -2.0f, 49, 16.0f, 95.33f, 16.0f, 0.0f));
                this.H[i12] = new mi6(context, null);
                this.H[i12].setTextColor(j6c.u0(j6c.d5, f6cVar));
                this.H[i12].setTextSize(1, 14.0f);
                m7c.G(this.H[i12], j6c.Rc, f6cVar);
                this.H[i12].setLineSpacing(cm.M(2.0f), 1.0f);
                this.H[i12].setDisablePaddingsOffsetY(true);
                this.H[i12].setSingleLine();
                this.H[i12].setGravity(17);
                this.H[i12].setEllipsize(truncateAt);
                frameLayout.addView(this.H[i12], zdf.d(-1, -2.0f, 49, 16.0f, 122.0f, 16.0f, 0.0f));
            } else if (i12 == 4) {
                obb obbVar = new obb(context, f6cVar);
                this.Q = obbVar;
                this.f[i12].addView(obbVar, zdf.o(-1, -2));
                View view = this.f[i12];
                FrameLayout.LayoutParams[] layoutParamsArr = this.h;
                ViewGroup.LayoutParams d = zdf.d(-1, -2.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f);
                layoutParamsArr[i12] = d;
                addView(view, d);
                i12++;
            } else {
                this.r[i12] = new mi6(context, null);
                mi6[] mi6VarArr = this.r;
                if (i12 == 3) {
                    mi6VarArr[i12].setTextColor(-1);
                } else {
                    mi6VarArr[i12].setTextColor(j6c.u0(j6c.d5, f6cVar));
                }
                this.r[i12].setTextSize(1, 20.0f);
                this.r[i12].setTypeface(cm.o());
                this.r[i12].setGravity(17);
                LinearLayout linearLayout = this.f[i12];
                mi6 mi6Var3 = this.r[i12];
                if (i12 == 3) {
                    i = 10;
                } else {
                    i = 0;
                }
                linearLayout.addView(mi6Var3, zdf.t(-1, -2, 17, 24, i, 24, 0));
                if (i12 == 0) {
                    this.f[i12].addView(this.s, zdf.t(-2, -2, 17, 0, 4, 0, 4));
                    this.f[i12].addView(this.w, zdf.n(19.33f, -2, 17, 0, 6, 0, 2));
                    this.H[i12] = new mi6(context, null);
                    mi6[] mi6VarArr2 = this.H;
                    if (i12 == 3) {
                        mi6VarArr2[i12].setTextColor(j6c.p1(0.75f, -1));
                    } else {
                        mi6VarArr2[i12].setTextColor(j6c.u0(j6c.d5, f6cVar));
                    }
                    this.H[i12].setTextSize(1, 14.0f);
                    this.H[i12].setGravity(17);
                    m7c.G(this.H[i12], j6c.Rc, f6cVar);
                    this.H[i12].setLineSpacing(cm.M(2.0f), 1.0f);
                    this.H[i12].setDisablePaddingsOffsetY(true);
                    this.y.addView(this.H[i12], zdf.e(-2, -2, 17));
                    this.y.addView(this.T, zdf.d(-2, 20.33f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
                    LinearLayout linearLayout2 = this.f[i12];
                    FrameLayout frameLayout2 = this.y;
                    LinearLayout.LayoutParams[] layoutParamsArr2 = this.I;
                    if (i12 == 3) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    LinearLayout.LayoutParams t = zdf.t(-1, -2, 17, 24, 0, 24, i3);
                    layoutParamsArr2[i12] = t;
                    linearLayout2.addView(frameLayout2, t);
                } else {
                    this.H[i12] = new mi6(context, null);
                    mi6[] mi6VarArr3 = this.H;
                    if (i12 == 3) {
                        mi6VarArr3[i12].setTextColor(j6c.p1(0.75f, -1));
                    } else {
                        mi6VarArr3[i12].setTextColor(j6c.u0(j6c.d5, f6cVar));
                    }
                    this.H[i12].setTextSize(1, 14.0f);
                    this.H[i12].setGravity(17);
                    m7c.G(this.H[i12], j6c.Rc, f6cVar);
                    this.H[i12].setLineSpacing(cm.M(2.0f), 1.0f);
                    this.H[i12].setDisablePaddingsOffsetY(true);
                    LinearLayout linearLayout3 = this.f[i12];
                    mi6 mi6Var4 = this.H[i12];
                    LinearLayout.LayoutParams[] layoutParamsArr3 = this.I;
                    if (i12 == 3) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    LinearLayout.LayoutParams t2 = zdf.t(-1, -2, 17, 24, 0, 24, i2);
                    layoutParamsArr3[i12] = t2;
                    linearLayout3.addView(mi6Var4, t2);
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
                layoutParams.topMargin = cm.M(f4);
                this.J[i12] = new g65(context);
                this.J[i12].setVisibility(8);
                this.J[i12].setPadding(cm.M(30.0f), cm.M(2.0f), cm.M(30.0f), cm.M(2.0f));
                if (i12 == 0) {
                    this.K = this.J[i12].getTextPaint();
                }
                this.f[i12].addView(this.J[i12], zdf.t(-1, -2, 17, 24, 8, 24, 0));
            }
            if (i12 == 0) {
                this.f[i12].addView(this.L, zdf.t(-1, -2, 7, 0, 15, 0, 0));
            }
            View view2 = this.f[i12];
            FrameLayout.LayoutParams[] layoutParamsArr4 = this.h;
            if (i12 == 2) {
                f5 = 32.0f;
            } else {
                f5 = 170.0f;
            }
            ViewGroup.LayoutParams d2 = zdf.d(-1, -2.0f, 119, 16.0f, f5, 16.0f, 0.0f);
            layoutParamsArr4[i12] = d2;
            addView(view2, d2);
            i12++;
        }
        addView(this.b, zdf.d(160, 160.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        ecb ecbVar = new ecb(context);
        this.c = ecbVar;
        addView(ecbVar, zdf.d(-1, 160.0f, 55, 0.0f, 8.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.U = imageView;
        imageView.setBackground(j6c.H(cm.M(f2), 620756991));
        imageView.setImageResource(2131232110);
        nkf.a(imageView);
        addView(imageView, zdf.d(28, 28.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        imageView.setOnClickListener(new lq3(runnable, (byte) 10));
        imageView.setVisibility(8);
        ImageView imageView2 = new ImageView(context);
        this.V = imageView2;
        imageView2.setImageResource(2131231116);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        imageView2.setBackground(j6c.c0(553648127, 1, -1));
        nkf.a(imageView2);
        if (v8bVar != null) {
            addView(imageView2, zdf.d(42, 42.0f, 53, 0.0f, 5.0f, 47.0f, 0.0f));
            imageView2.setOnClickListener(v8bVar);
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.W = imageView3;
        imageView3.setContentDescription(on6.M0(2131754874, null));
        imageView3.setImageResource(2131231761);
        imageView3.setScaleType(scaleType);
        imageView3.setBackground(j6c.c0(553648127, 1, -1));
        nkf.a(imageView3);
        addView(imageView3, zdf.d(42, 42.0f, 53, 0.0f, 5.0f, 5.0f, 0.0f));
        imageView3.setOnClickListener(onClickListener);
        imageView3.setVisibility(8);
        p75 p75Var = new p75(context);
        this.n = p75Var;
        p75Var.b(on6.M0(2131749663, null), true);
        r75 r75Var = p75Var.a;
        if (r75Var.w == null) {
            qhb qhbVar = new qhb(2, 12);
            r75Var.w = qhbVar;
            qhbVar.h = 5.0f;
        }
        r75Var.g();
        p75Var.setScaleX(1.2f);
        p75Var.setScaleY(1.2f);
        addView(p75Var, zdf.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        p75Var.setVisibility(8);
    }

    public final void a() {
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new icb(this, (byte) 1));
        this.F0.addListener(new jcb(this, (byte) 4));
        this.F0.setDuration(320L);
        this.F0.setInterpolator(i83.g);
        this.F0.start();
    }

    public final int b(float f, float f2, float f3, float f4, Canvas canvas) {
        int i = this.C0;
        float f5 = this.D0;
        RadialGradient[] radialGradientArr = this.v0;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        Matrix[] matrixArr = this.w0;
        Paint[] paintArr = this.u0;
        int i2 = 0;
        if (i == 0) {
            if (f5 > 0.0f && stargiftattributebackdropArr[2] != null) {
                paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f));
                matrixArr[2].reset();
                matrixArr[2].postTranslate(f, f2);
                radialGradientArr[2].setLocalMatrix(matrixArr[2]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[2];
                i2 = lq2.k(lq2.o(lq2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216)), paintArr[2].getAlpha()), 0);
            }
            if (this.D0 < 1.0f && stargiftattributebackdropArr[1] != null) {
                paintArr[1].setAlpha((int) ((1.0f - this.D0) * this.f0.a(1) * 255.0f));
                matrixArr[1].reset();
                matrixArr[1].postTranslate(f, f2);
                radialGradientArr[1].setLocalMatrix(matrixArr[1]);
                canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[1];
                return lq2.k(lq2.o(lq2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216)), paintArr[1].getAlpha()), i2);
            }
            return i2;
        }
        if (f5 < 1.0f && stargiftattributebackdropArr[1] != null) {
            paintArr[1].setAlpha((int) (this.f0.a(1) * 255.0f));
            matrixArr[1].reset();
            matrixArr[1].postTranslate(f, f2);
            radialGradientArr[1].setLocalMatrix(matrixArr[1]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[1]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[1];
            i2 = lq2.k(lq2.o(lq2.f(0.25f, stargiftattributebackdrop3.edge_color | (-16777216), stargiftattributebackdrop3.pattern_color | (-16777216)), paintArr[1].getAlpha()), 0);
        }
        if (this.D0 > 0.0f && stargiftattributebackdropArr[2] != null) {
            paintArr[2].setAlpha((int) (this.f0.a(1) * 255.0f * this.D0));
            matrixArr[2].reset();
            matrixArr[2].postTranslate(f, f2);
            radialGradientArr[2].setLocalMatrix(matrixArr[2]);
            canvas.drawRect(0.0f, 0.0f, f3, f4, paintArr[2]);
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[2];
            return lq2.k(lq2.o(lq2.f(0.25f, stargiftattributebackdrop4.edge_color | (-16777216), stargiftattributebackdrop4.pattern_color | (-16777216)), paintArr[2].getAlpha()), i2);
        }
        return i2;
    }

    public final void c(float f, float f2, float f3, float f4, Canvas canvas) {
        int i;
        canvas.save();
        canvas.translate(f, f2);
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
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
        int f5 = lq2.f(this.D0, i, i2);
        pm[] pmVarArr = this.B0;
        pmVarArr[1].k(Integer.valueOf(f5));
        k8b.a(canvas, 0, pmVarArr[1], f3, f4, this.f0.a(1), this.E0);
        canvas.restore();
    }

    public void d(defpackage.rbb r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lcb.d(rbb):void");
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
        lcb lcbVar;
        int i;
        int[] iArr3;
        float f4;
        Canvas canvas2;
        ecb ecbVar;
        float max2;
        je9 je9Var;
        float realHeight = getRealHeight();
        canvas.save();
        float f5 = 0.0f;
        canvas.clipRect(0.0f, 0.0f, getWidth(), realHeight);
        float f6 = 2.0f;
        float width = getWidth() / 2.0f;
        float M = cm.M(80.0f) + cm.X1(this.f0.a(1), cm.M(8.0f), cm.M(24.0f));
        rbb rbbVar = this.f0;
        if ((rbbVar.b(0) && rbbVar.b(2)) || ((rbbVar.b(2) && rbbVar.b(3)) || (rbbVar.b(3) && rbbVar.b(0)))) {
            max = 1.0f;
        } else {
            max = Math.max(rbbVar.a(0), Math.max(rbbVar.a(2), rbbVar.a(3)));
        }
        int i2 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr2 = this.g0;
        if (i2 > 0 && stargiftattributebackdropArr2[0] != null) {
            if (this.x0 != null && this.f0.a(2) >= 1.0f) {
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
            } else {
                Paint[] paintArr = this.u0;
                paintArr[0].setAlpha((int) (max * 255.0f));
                Matrix[] matrixArr = this.w0;
                matrixArr[0].reset();
                matrixArr[0].postTranslate(width, M);
                this.v0[0].setLocalMatrix(matrixArr[0]);
                stargiftattributebackdropArr = stargiftattributebackdropArr2;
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
            stargiftattributebackdropArr = stargiftattributebackdropArr2;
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
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = stargiftattributebackdropArr[0];
        int[] iArr4 = this.K0;
        int[] iArr5 = this.J0;
        int[] iArr6 = this.I0;
        if (stargiftattributebackdrop != null) {
            int i3 = 0;
            while (i3 < iArr6.length) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = stargiftattributebackdropArr[0];
                iArr5[i3] = stargiftattributebackdrop2.text_color | (-16777216);
                iArr6[i3] = lq2.f(0.25f, stargiftattributebackdrop2.edge_color | (-16777216), stargiftattributebackdrop2.pattern_color | (-16777216));
                iArr4[i3] = stargiftattributebackdropArr[0].pattern_color | (-16777216);
                i3++;
                f5 = f5;
                f6 = f6;
            }
        }
        float f7 = f5;
        float f8 = f6;
        ecb ecbVar2 = this.c;
        if (ecbVar2.s == null && ecbVar2.w == null && ecbVar2.x == null) {
            lcbVar = this;
            f4 = f;
            f3 = f2;
            iArr = iArr5;
            iArr2 = iArr6;
            i = 1;
            canvas2 = canvas;
            ecbVar = ecbVar2;
            iArr3 = iArr4;
        } else {
            float width2 = getWidth();
            float f9 = f2;
            ybb ybbVar = ecbVar2.s;
            float f10 = ecbVar2.y;
            int[] iArr7 = this.J0;
            int[] iArr8 = this.I0;
            int[] iArr9 = this.K0;
            f3 = f9;
            iArr = iArr5;
            iArr2 = iArr6;
            lcbVar = this;
            i = 1;
            iArr3 = iArr4;
            f4 = f;
            canvas2 = canvas;
            ecbVar2.a(canvas2, ybbVar, f10, width2, realHeight, iArr7, iArr8, iArr9);
            ecbVar2.a(canvas2, ecbVar2.w, ecbVar2.H, width2, realHeight, iArr7, iArr8, iArr9);
            ecbVar2.a(canvas2, ecbVar2.x, ecbVar2.I, width2, realHeight, iArr7, iArr8, iArr9);
            ecbVar = ecbVar2;
            lcbVar.invalidate();
        }
        if (i2 > 0 && stargiftattributebackdropArr[0] != null) {
            int i4 = iArr3[iArr3.length / 2];
            rbb rbbVar2 = lcbVar.f0;
            if (rbbVar2.b(0) && rbbVar2.b(3)) {
                max2 = 1.0f;
            } else {
                max2 = Math.max(rbbVar2.a(0), rbbVar2.a(3));
            }
            int i5 = (max2 > f7 ? 1 : (max2 == f7 ? 0 : -1));
            pm[] pmVarArr = lcbVar.B0;
            if (i5 > 0) {
                canvas2.save();
                canvas2.translate(f4, f3);
                pmVarArr[0].k(Integer.valueOf(i4));
                float f11 = realHeight;
                k8b.a(canvas, 0, pmVarArr[0], lcbVar.getWidth(), f11, max2, 1.0f);
                realHeight = f11;
                canvas.restore();
            }
            if (lcbVar.f0.a(2) > f7) {
                canvas.save();
                pmVarArr[0].k(Integer.valueOf(i4));
                float f12 = realHeight;
                RectF rectF = cm.P;
                LinearLayout[] linearLayoutArr = lcbVar.f;
                float x = linearLayoutArr[2].getX();
                FrameLayout frameLayout = lcbVar.O;
                float x2 = frameLayout.getX() + x;
                xf0 xf0Var = lcbVar.P;
                rectF.set(xf0Var.getX() + x2, xf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY(), xf0Var.getX() + frameLayout.getX() + linearLayoutArr[2].getX() + xf0Var.getWidth(), xf0Var.getY() + frameLayout.getY() + linearLayoutArr[2].getY() + xf0Var.getHeight());
                k8b.c(canvas, pmVarArr[0], lcbVar.getWidth(), f12 * 0.7f, 1.0f, rectF, lcbVar.f0.a(2));
                canvas2 = canvas;
                canvas2.restore();
            } else {
                canvas2 = canvas;
            }
            int i6 = 0;
            while (true) {
                je9[] je9VarArr = lcbVar.M;
                if (i6 > je9VarArr.length) {
                    break;
                }
                if (i6 < je9VarArr.length) {
                    je9Var = je9VarArr[i6];
                } else {
                    je9Var = lcbVar.N;
                }
                int[] iArr10 = iArr2;
                if (j6c.F1(je9Var.getBackground(), iArr10[Utilities.j(Math.round((((je9Var.getWidth() / f8) + je9Var.getX()) / lcbVar.getWidth()) * (iArr10.length - 1)), iArr10.length - 1, 0)], false)) {
                    je9Var.invalidate();
                }
                i6++;
                iArr2 = iArr10;
            }
            int[] iArr11 = iArr;
            int[] iArr12 = iArr2;
            int i7 = iArr11[iArr11.length / 2];
            int i8 = iArr12[iArr12.length / 2];
            TextView textView = lcbVar.w;
            if (textView != null && lcbVar.x != i7) {
                lcbVar.x = i7;
                textView.setTextColor(i7);
                j6c.F1(textView.getBackground(), i8, false);
            }
            if (ecbVar.s != null || ecbVar.w != null || ecbVar.x != null) {
                lcbVar.H[0].setTextColor(i7);
            }
            if (lcbVar.f0.a(2) > f7) {
                if (lcbVar.H0 == null) {
                    lcbVar.H0 = new qhb(i, 12);
                }
                FrameLayout frameLayout2 = lcbVar.b;
                float measuredWidth = (frameLayout2.getMeasuredWidth() / f8) + frameLayout2.getX();
                float scaleX = (frameLayout2.getScaleX() * frameLayout2.getMeasuredWidth()) / f8;
                float measuredHeight = (frameLayout2.getMeasuredHeight() / f8) + frameLayout2.getY();
                float scaleY = (frameLayout2.getScaleY() * frameLayout2.getMeasuredHeight()) / f8;
                float f13 = measuredHeight + scaleY;
                RectF rectF2 = lcbVar.G0;
                rectF2.set(measuredWidth - scaleX, measuredHeight - scaleY, measuredWidth + scaleX, f13);
                lcbVar.H0.g(rectF2);
                lcbVar.H0.d();
                lcbVar.H0.a(canvas2, j6c.p1(lcbVar.f0.a(2), -1));
                lcbVar.invalidate();
            }
        }
        if (lcbVar.f0.a(1) > f7) {
            lcbVar.c(f4, f3, lcbVar.getWidth(), lcbVar.getRealHeight(), canvas2);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void e(int i, TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (stargiftattributebackdrop == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, cm.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
        RadialGradient[] radialGradientArr = this.v0;
        radialGradientArr[i] = radialGradient;
        if (i == 0) {
            RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, cm.M(168.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, tileMode);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lcb.f(org.telegram.tgnet.tl.TL_stars$StarGift, boolean, boolean, boolean):void");
    }

    public final void g(int i, TL_stars.starGiftAttributePattern stargiftattributepattern, boolean z) {
        if (stargiftattributepattern != null) {
            TL_stars.starGiftAttributePattern[] stargiftattributepatternArr = this.A0;
            if (stargiftattributepatternArr[i] != stargiftattributepattern) {
                stargiftattributepatternArr[i] = stargiftattributepattern;
                this.B0[i].i(stargiftattributepattern.document, z);
            }
        }
    }

    public int getFinalHeight() {
        int M;
        int measuredHeight;
        boolean d = this.f0.d(0);
        float f = 10.0f;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        LinearLayout[] linearLayoutArr = this.f;
        if (d) {
            if (stargiftattributebackdropArr[0] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[0].getMeasuredHeight() + cm.M(160.0f) + cm.M(f);
        } else if (this.f0.d(1)) {
            if (stargiftattributebackdropArr[1] != null) {
                f = 24.0f;
            }
            return linearLayoutArr[1].getMeasuredHeight() + cm.M(160.0f) + cm.M(f);
        } else {
            if (this.f0.d(2)) {
                M = cm.M(64.0f);
                measuredHeight = linearLayoutArr[2].getMeasuredHeight();
            } else if (this.f0.d(3)) {
                M = cm.M(160.0f);
                measuredHeight = linearLayoutArr[3].getMeasuredHeight();
            } else if (!this.f0.d(4)) {
                return 0;
            } else {
                obb obbVar = this.Q;
                if (obbVar.getMeasuredHeight() > 0) {
                    return obbVar.getMeasuredHeight();
                }
                return cm.M(550.0f);
            }
            return measuredHeight + M;
        }
    }

    public float getRealHeight() {
        float f;
        float f2;
        int M;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        float f3 = 10.0f;
        if (stargiftattributebackdropArr[0] != null) {
            f = 24.0f;
        } else {
            f = 10.0f;
        }
        int M2 = cm.M(160.0f) + cm.M(f);
        LinearLayout[] linearLayoutArr = this.f;
        float a = (this.f0.a(0) * (linearLayoutArr[0].getMeasuredHeight() + M2)) + 0.0f;
        if (stargiftattributebackdropArr[1] != null) {
            f2 = 24.0f;
        } else {
            f2 = 10.0f;
        }
        int M3 = cm.M(160.0f) + cm.M(f2);
        float a2 = (this.f0.a(2) * (linearLayoutArr[2].getMeasuredHeight() + cm.M(64.0f))) + (this.f0.a(1) * (linearLayoutArr[1].getMeasuredHeight() + M3)) + a;
        if (stargiftattributebackdropArr[0] != null) {
            f3 = 24.0f;
        }
        int M4 = cm.M(f3);
        float a3 = (this.f0.a(3) * (linearLayoutArr[3].getMeasuredHeight() + cm.M(160.0f) + M4)) + a2;
        obb obbVar = this.Q;
        if (obbVar.getMeasuredHeight() > 0) {
            M = obbVar.getMeasuredHeight();
        } else {
            M = cm.M(550.0f);
        }
        return (this.f0.a(4) * M) + a3;
    }

    public TL_stars.starGiftAttributeBackdrop getUpgradeBackdropAttribute() {
        int i = (this.D0 > 0.5f ? 1 : (this.D0 == 0.5f ? 0 : -1));
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr = this.g0;
        if (i > 0) {
            return stargiftattributebackdropArr[2];
        }
        return stargiftattributebackdropArr[1];
    }

    public xf0 getUpgradeImageView() {
        int i = (this.D0 > 0.5f ? 1 : (this.D0 == 0.5f ? 0 : -1));
        xf0[] xf0VarArr = this.d;
        if (i > 0) {
            return xf0VarArr[2];
        }
        return xf0VarArr[1];
    }

    public TL_stars.starGiftAttributeModel getUpgradeImageViewAttribute() {
        int i = (this.D0 > 0.5f ? 1 : (this.D0 == 0.5f ? 0 : -1));
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        if (i > 0) {
            return stargiftattributemodelArr[2];
        }
        return stargiftattributemodelArr[1];
    }

    public TL_stars.starGiftAttributePattern getUpgradePatternAttribute() {
        return this.A0[1];
    }

    public final void h(int r7, java.lang.CharSequence r8, java.lang.CharSequence r9, android.text.SpannableStringBuilder r10, android.text.SpannableStringBuilder r11, org.telegram.tgnet.TLObject r12, android.text.Spannable r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lcb.h(int, java.lang.CharSequence, java.lang.CharSequence, android.text.SpannableStringBuilder, android.text.SpannableStringBuilder, org.telegram.tgnet.TLObject, android.text.Spannable):void");
    }

    public final void i(int i, String str, CharSequence charSequence, SpannableStringBuilder spannableStringBuilder) {
        h(i, str, charSequence, null, spannableStringBuilder, null, null);
    }

    public final void j(View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, boolean z) {
        int i;
        y6c y6cVar = this.L;
        y6cVar.setVisibility(0);
        je9[] je9VarArr = this.M;
        je9VarArr[0].setAlpha(1.0f);
        je9VarArr[0].a(2131231125, on6.M0(2131750360, null), false);
        je9VarArr[0].setOnClickListener(onClickListener);
        if (onClickListener2 != null) {
            i = 0;
        } else {
            i = 8;
        }
        je9 je9Var = this.N;
        je9Var.setVisibility(i);
        je9Var.setOnClickListener(onClickListener2);
        je9VarArr[1].a(2131231108, on6.M0(2131750352, null), false);
        je9VarArr[1].setOnClickListener(onClickListener3);
        ((LinearLayout.LayoutParams) je9VarArr[1].getLayoutParams()).rightMargin = 0;
        setWalletDisplayed(z);
        je9VarArr[2].setVisibility(8);
        y6cVar.requestLayout();
    }

    public final void l() {
        mi6[] mi6VarArr;
        TL_stars.starGiftAttributeBackdrop[] stargiftattributebackdropArr;
        mi6 mi6Var;
        int i;
        int i2;
        int i3;
        int i4;
        mi6[] mi6VarArr2 = this.r;
        if (mi6VarArr2 != null && (mi6VarArr = this.H) != null && (stargiftattributebackdropArr = this.g0) != null) {
            int u0 = j6c.u0(j6c.d5, this.a);
            for (int i5 = 0; i5 < 2; i5++) {
                mi6 mi6Var2 = mi6VarArr2[i5];
                if (mi6Var2 != null && mi6VarArr[i5] != null) {
                    if (stargiftattributebackdropArr[Math.min(1, i5)] == null) {
                        i = u0;
                    } else {
                        i = -1;
                    }
                    mi6Var2.setTextColor(i);
                    mi6 mi6Var3 = mi6VarArr[i5];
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
                        i2 = lq2.f(this.D0, i3, i4);
                    } else {
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop3 = stargiftattributebackdropArr[i5];
                        if (stargiftattributebackdrop3 == null) {
                            i2 = u0;
                        } else {
                            i2 = (-16777216) | stargiftattributebackdrop3.text_color;
                        }
                    }
                    mi6Var3.setTextColor(i2);
                }
            }
            if (mi6VarArr.length > 2 && (mi6Var = mi6VarArr[2]) != null) {
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop4 = stargiftattributebackdropArr[0];
                if (stargiftattributebackdrop4 != null) {
                    u0 = stargiftattributebackdrop4.text_color | (-16777216);
                }
                mi6Var.setTextColor(u0);
            }
        }
    }

    public final void m() {
        boolean z = this.n0;
        je9[] je9VarArr = this.M;
        if (!z && !this.m0) {
            je9VarArr[0].setAlpha(0.5f);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("L ");
            spannableStringBuilder.setSpan(new mq2(2131232256, 0), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) on6.M0(2131750360, null));
            je9VarArr[0].a(2131231125, spannableStringBuilder, false);
            return;
        }
        je9VarArr[0].setAlpha(1.0f);
        je9VarArr[0].a(2131231125, on6.M0(2131750360, null), false);
    }

    public final void n() {
        this.r0 = cm.O(33.33f) / cm.O(160.0f);
        FrameLayout frameLayout = this.b;
        mi6[] mi6VarArr = this.r;
        this.p0 = ((((Math.min(mi6VarArr[2].getPaint().measureText(mi6VarArr[2].getText().toString()), mi6VarArr[2].getWidth()) + mi6VarArr[2].getWidth()) / 2.0f) + (mi6VarArr[2].getX() + (-frameLayout.getLeft()))) + cm.M(24.0f)) - (cm.M(126.67f) / 2.0f);
        this.q0 = (cm.M(124.0f) + (-frameLayout.getTop())) - (cm.M(126.67f) / 2.0f);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pm[] pmVarArr = this.B0;
        pmVarArr[0].a();
        pmVarArr[1].a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm[] pmVarArr = this.B0;
        pmVarArr[0].b();
        pmVarArr[1].b();
        cm.r(this.t0);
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

    public void setPreviewAttributes(p8b p8bVar) {
        rbb rbbVar = this.f0;
        if (rbbVar != null && rbbVar.b == 1 && isAttachedToWindow()) {
            cm.r(this.t0);
            ValueAnimator valueAnimator = this.s0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.s0 = null;
            }
            int i = 1 - this.C0;
            this.C0 = i;
            xf0[] xf0VarArr = this.d;
            bi9 x = xf0VarArr[2 - i].getImageReceiver().x();
            bi9 x2 = xf0VarArr[this.C0 + 1].getImageReceiver().x();
            if (x2 != null && x != null) {
                x2.P(false, x.p());
            }
            int i2 = this.C0 + 1;
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = p8bVar.a;
            this.g0[i2] = stargiftattributebackdrop;
            e(i2, stargiftattributebackdrop);
            g(1, p8bVar.b, true);
            int i3 = this.C0 + 1;
            TL_stars.starGiftAttributeModel stargiftattributemodel = p8bVar.c;
            TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
            stargiftattributemodelArr[i3] = stargiftattributemodel;
            fhb.m1(xf0VarArr[i3].getImageReceiver(), stargiftattributemodelArr[this.C0 + 1].document, 160);
            a();
            float f = this.C0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f - f, f);
            this.s0 = ofFloat;
            ofFloat.addUpdateListener(new icb(this, (byte) 0));
            this.s0.addListener(new jcb(this, (byte) 3));
            this.s0.setDuration(320L);
            this.s0.setInterpolator(i83.h);
            this.s0.start();
        }
    }

    public void setPreviewingAttributes(ArrayList<TL_stars.StarGiftAttribute> arrayList) {
        this.h0 = new ag0(afb.j(arrayList, TL_stars.starGiftAttributeModel.class));
        this.i0 = new ag0(afb.j(arrayList, TL_stars.starGiftAttributePattern.class));
        this.j0 = new ag0(afb.j(arrayList, TL_stars.starGiftAttributeBackdrop.class));
        this.H[1].setTextSize(1, 14.0f);
        this.L.setVisibility(8);
        this.D0 = 0.0f;
        this.C0 = 0;
        g(1, (TL_stars.starGiftAttributePattern) this.i0.e(), true);
        TL_stars.starGiftAttributeModel[] stargiftattributemodelArr = this.e;
        stargiftattributemodelArr[1] = (TL_stars.starGiftAttributeModel) this.h0.e();
        xf0[] xf0VarArr = this.d;
        fhb.m1(xf0VarArr[1].getImageReceiver(), stargiftattributemodelArr[1].document, 160);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) this.j0.e();
        this.g0[1] = stargiftattributebackdrop;
        e(1, stargiftattributebackdrop);
        stargiftattributemodelArr[2] = (TL_stars.starGiftAttributeModel) this.h0.f;
        fhb.m1(xf0VarArr[2].getImageReceiver(), stargiftattributemodelArr[2].document, 160);
        ibb ibbVar = this.t0;
        cm.r(ibbVar);
        cm.g3(ibbVar, 2500L);
        invalidate();
    }

    public void setResellPrice(jk jkVar) {
        boolean z;
        boolean z2;
        float f;
        boolean l = jkVar.l();
        kk kkVar = jkVar.a;
        this.R = !l;
        mi6[] mi6VarArr = this.H;
        TextView textView = this.T;
        if (!l) {
            kk kkVar2 = kk.b;
            if (kkVar == kkVar2) {
                z = true;
            } else {
                z = false;
            }
            if (kkVar == kkVar2) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str = "⭐️ " + ((Object) fhb.P0(jkVar.q(), 1.0f, ','));
            if (kkVar == kkVar2) {
                f = 1.3f;
            } else {
                f = 0.9f;
            }
            textView.setText(fhb.B1(on6.V(null, null, 2131749572, fhb.f1(z2, str, f, null)), z));
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.g0[0];
            textView.setBackground(j6c.Y(cm.M(12.0f), lq2.f(0.25f, stargiftattributebackdrop.edge_color | (-16777216), stargiftattributebackdrop.pattern_color | (-16777216))));
            textView.setVisibility(0);
            this.o0 = true;
            ViewPropertyAnimator duration = textView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(420L);
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).setListener(new jcb(this, (byte) 0)).start();
            mi6VarArr[0].animate().alpha(0.0f).setDuration(420L).setInterpolator(i83Var).start();
        } else {
            ViewPropertyAnimator duration2 = textView.animate().scaleX(0.4f).scaleY(0.4f).alpha(0.0f).setDuration(420L);
            i83 i83Var2 = i83.h;
            duration2.setInterpolator(i83Var2).setListener(new jcb(this, (byte) 2)).setListener(new jcb(this, (byte) 1)).start();
            mi6VarArr[0].animate().alpha(1.0f).setDuration(420L).setInterpolator(i83Var2).start();
        }
        boolean z3 = this.R;
        je9[] je9VarArr = this.M;
        if (z3) {
            je9VarArr[2].a(2131231123, on6.M0(2131750359, null), true);
        } else {
            je9VarArr[2].a(2131231124, on6.M0(2131750373, null), true);
        }
        je9VarArr[2].setOnClickListener(this.d0);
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
        je9 je9Var = this.M[1];
        if (z) {
            i = 2131231100;
            i2 = 2131742617;
        } else {
            i = 2131231097;
            i2 = 2131742625;
        }
        je9Var.a(i, on6.M0(i2, null), false);
    }

    public void setWalletDisplayed(boolean z) {
        float f;
        je9 je9Var = this.M[1];
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        je9Var.setAlpha(f);
    }

    public void setWearPreview(TLObject tLObject) {
        String lowerCase;
        String str;
        String str2;
        if (tLObject instanceof TLRPC.User) {
            str2 = muc.r((TLRPC.User) tLObject);
            str = on6.M0(2131747432, null);
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String str3 = chat.title;
            boolean V = dg2.V(chat);
            int i = chat.participants_count;
            if (V) {
                if (i > 1) {
                    lowerCase = on6.H(',', "Subscribers", i);
                } else {
                    lowerCase = on6.M0(2131751349, null);
                }
            } else if (i > 1) {
                lowerCase = on6.H(',', "Members", i);
            } else {
                lowerCase = on6.M0(2131754872, null).toLowerCase();
            }
            str = lowerCase;
            str2 = str3;
        } else {
            return;
        }
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.k(tLObject);
        this.P.g(tLObject, ld0Var);
        this.r[2].setText(str2);
        this.H[2].setText(str);
        n();
        d(this.f0);
    }

    public void k(int i) {
    }
}
