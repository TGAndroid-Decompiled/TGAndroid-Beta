package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class d05 extends FrameLayout {
    public static final t43 l0 = new t43(0.33d, 1.0d, 0.68d, 1.0d);
    public final RectF H;
    public final RectF I;
    private final Path J;
    public final boolean K;
    public final int L;
    public final int M;
    public final int N;
    public int O;
    public int P;
    public float Q;
    public boolean R;
    public Object S;
    public Drawable T;
    public Runnable U;
    public cn0 V;
    public int W;
    public final View a;
    public int a0;
    public final wue b;
    public qo1 b0;
    public final c05 c;
    public o11 c0;
    public LinearLayout d;
    public boolean d0;
    public LinearLayout e;
    public boolean e0;
    public final FrameLayout f;
    public boolean f0;
    public ValueAnimator g0;
    public final ScrollView h;
    public final RectF h0;
    public final RectF i0;
    public int j0;
    public ata k0;
    public int n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final RectF y;

    public d05(Context context, View view, wue wueVar, c05 c05Var) {
        super(context);
        boolean z;
        float f;
        int i;
        this.n = Integer.MAX_VALUE;
        Paint paint = new Paint(1);
        this.r = paint;
        Paint paint2 = new Paint(1);
        this.s = paint2;
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.y = new RectF();
        this.H = new RectF();
        this.I = new RectF();
        this.J = new Path();
        this.P = pm.M(220.0f);
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.a = view;
        this.b = wueVar;
        this.c = c05Var;
        setWillNotDraw(false);
        setClipChildren(false);
        int u0 = ave.u0(ave.X5, wueVar);
        int u02 = ave.u0(ave.A6, wueVar);
        this.N = u02;
        if (pm.B(u0) < 0.5f) {
            z = true;
        } else {
            z = false;
        }
        this.K = z;
        if (Build.VERSION.SDK_INT >= 31) {
            if (z) {
                f = 0.78f;
            } else {
                f = 0.74f;
            }
        } else {
            f = 0.97f;
        }
        paint.setColor(ave.q1(f, u0));
        this.L = paint.getAlpha();
        this.O = ave.q1(0.06f, u02);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pm.M(0.66f));
        if (z) {
            i = 620756991;
        } else {
            i = 385875968;
        }
        this.M = i;
        paint2.setColor(i);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setPadding(0, pm.M(6.0f), 0, pm.M(6.0f));
        ScrollView scrollView = new ScrollView(context);
        this.h = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setOverScrollMode(2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.addView(this.d, new FrameLayout.LayoutParams(-1, -2));
        scrollView.addView(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        addView(scrollView, new FrameLayout.LayoutParams(-2, -2));
        setOnClickListener(new b05(this, (byte) 0));
    }

    public final void a(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(ave.d0(ave.q1(0.08f, this.N), 2, -1));
        if (runnable != null) {
            frameLayout.setOnClickListener(new zz4(this, runnable, (byte) 0));
        }
        this.d.addView(frameLayout, g2i.o(-1, i));
    }

    public final void b(float f) {
        this.Q = f;
        RectF rectF = this.H;
        if (!rectF.isEmpty()) {
            float width = rectF.width();
            RectF rectF2 = this.y;
            float max = Math.max(0.0f, Math.min(width, rectF2.centerX() - rectF.left));
            ScrollView scrollView = this.h;
            scrollView.setPivotX(max);
            scrollView.setPivotY(Math.max(0.0f, Math.min(rectF.height(), rectF2.centerY() - rectF.top)));
            float max2 = (Math.max(0.0f, f) * 0.1f) + 0.9f;
            scrollView.setScaleX(max2);
            scrollView.setScaleY(max2);
        }
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            float max3 = 1.0f - Math.max(0.0f, Math.min(1.0f, ((f - 0.3f) - (Math.min(i, 6) * 0.045f)) / 0.42f));
            float f2 = 1.0f - (max3 * max3);
            childAt.setAlpha(f2);
            childAt.setTranslationY((1.0f - f2) * (-pm.M(6.0f)));
            float f3 = (f2 * 0.04f) + 0.96f;
            childAt.setScaleX(f3);
            childAt.setScaleY(f3);
        }
        this.a.setAlpha(1.0f - Math.max(0.0f, Math.min(1.0f, (f - 0.1f) / 0.45f)));
        Drawable drawable = this.T;
        if (drawable != null && !this.e0) {
            drawable.setAlpha(Math.round((1.0f - Math.max(0.0f, Math.min(1.0f, f))) * 255.0f));
        }
        invalidate();
    }

    public final void c(Runnable runnable) {
        if (this.R) {
            return;
        }
        this.R = true;
        if (runnable != null) {
            runnable.run();
        }
        lj4 lj4Var = new lj4(this, (byte) 23);
        ata ataVar = this.k0;
        if (ataVar != null) {
            ataVar.d();
        }
        ata ataVar2 = new ata(new dn4(this.Q * 1000.0f));
        ataVar2.m = vp1.k(0.0f, 650.0f, 1.0f);
        this.k0 = ataVar2;
        ataVar2.f(1.0f);
        this.k0.b(new a05(this, (byte) 1));
        this.k0.a(new f31(this, lj4Var, (byte) 3));
        this.k0.h();
    }

    public final boolean d() {
        LinearLayout linearLayout = this.e;
        if (linearLayout == null || this.R) {
            return false;
        }
        this.e = null;
        j(linearLayout, false);
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        c05 c05Var;
        int[] iArr;
        int[] iArr2;
        float f2;
        float f3;
        RectF rectF = this.y;
        if (rectF.isEmpty() && getWidth() > 0) {
            f();
        }
        if (this.R) {
            e();
        }
        float f4 = this.Q;
        float f5 = rectF.left;
        RectF rectF2 = this.H;
        float V1 = pm.V1(f5, rectF2.left, f4);
        float V12 = pm.V1(rectF.top, rectF2.top, f4);
        float V13 = pm.V1(rectF.right, rectF2.right, f4);
        float V14 = pm.V1(rectF.bottom, rectF2.bottom, f4);
        RectF rectF3 = this.I;
        rectF3.set(V1, V12, V13, V14);
        if (rectF3.width() > 1.0f && rectF3.height() > 1.0f) {
            float max = Math.max(0.0f, Math.min(1.0f, f4));
            if (this.d0 && !this.R) {
                f = Math.min(1.0f, 2.5f * max);
            } else {
                f = max;
            }
            float V15 = pm.V1(rectF.height() / 2.0f, pm.M(16.0f), max);
            this.J.rewind();
            this.J.addRoundRect(rectF3, V15, V15, Path.Direction.CW);
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i > 0) {
                canvas.save();
                int i2 = Build.VERSION.SDK_INT;
                Path path = this.J;
                if (i2 >= 26) {
                    canvas.clipOutPath(path);
                } else {
                    canvas.clipPath(path, Region.Op.DIFFERENCE);
                }
                int q1 = ave.q1(0.01f, ave.u0(ave.X5, this.b));
                Paint paint = this.w;
                paint.setColor(q1);
                float M = pm.M(6.0f);
                float M2 = pm.M(1.5f);
                boolean z = this.K;
                if (z) {
                    f2 = 0.3f;
                } else {
                    f2 = 0.1f;
                }
                paint.setShadowLayer(M, 0.0f, M2, ave.q1(f2 * f, -16777216));
                canvas.drawRoundRect(rectF3, V15, V15, paint);
                float M3 = pm.M(1.0f);
                float M4 = pm.M(0.5f);
                if (z) {
                    f3 = 0.25f;
                } else {
                    f3 = 0.07f;
                }
                paint.setShadowLayer(M3, 0.0f, M4, ave.q1(f3 * f, -16777216));
                canvas.drawRoundRect(rectF3, V15, V15, paint);
                canvas.restore();
            }
            cn0 cn0Var = this.V;
            if (cn0Var != null && f < 1.0f) {
                cn0Var.s(V15);
                this.V.setBounds((int) rectF3.left, (int) rectF3.top, (int) Math.ceil(rectF3.right), (int) Math.ceil(rectF3.bottom));
                this.V.setAlpha((int) ((1.0f - f) * 255.0f));
                this.V.draw(canvas);
            }
            if (this.c0 != null) {
                View view = this.a;
                if (view.getAlpha() > 0.0f) {
                    canvas.save();
                    canvas.clipPath(this.J);
                    o11 o11Var = this.c0;
                    float alpha = view.getAlpha();
                    lwf lwfVar = (lwf) o11Var.c;
                    ((d05) o11Var.b).getLocationInWindow(new int[2]);
                    lwfVar.getLocationInWindow(new int[2]);
                    canvas.save();
                    canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                    RectF rectF4 = lwfVar.T1;
                    if (!rectF4.isEmpty() && alpha > 0.0f) {
                        lwfVar.h(canvas, rectF4, alpha);
                    }
                    canvas.restore();
                    canvas.restore();
                }
            }
            canvas.save();
            canvas.clipPath(this.J);
            if (i > 0) {
                int saveLayerAlpha = canvas.saveLayerAlpha(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, (int) (255.0f * f));
                int ceil = (int) Math.ceil(rectF3.width());
                int ceil2 = (int) Math.ceil(rectF3.height());
                if (Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (c05Var = this.c) != null && ceil > 0 && ceil2 > 0) {
                    RenderNode h = jn0.h(this.S);
                    if (h == null) {
                        h = new RenderNode("marketMorphBlur");
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.35f);
                        h.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix)), RenderEffect.createBlurEffect(pm.M(22.0f), pm.M(22.0f), Shader.TileMode.CLAMP)));
                        this.S = h;
                    }
                    int M5 = pm.M(24.0f);
                    int i3 = M5 << 1;
                    int i4 = ceil + i3;
                    int i5 = ceil2 + i3;
                    h.setPosition(0, 0, i4, i5);
                    RecordingCanvas beginRecording = h.beginRecording(i4, i5);
                    float f6 = M5;
                    try {
                        beginRecording.translate(f6 - rectF3.left, f6 - rectF3.top);
                        c05Var.b(beginRecording);
                        h.endRecording();
                        canvas.save();
                        canvas.translate(rectF3.left - f6, rectF3.top - f6);
                        canvas.drawRenderNode(h);
                        canvas.restore();
                    } catch (Throwable th) {
                        h.endRecording();
                        throw th;
                    }
                }
                canvas.restoreToCount(saveLayerAlpha);
            }
            Paint paint2 = this.r;
            paint2.setAlpha((int) (this.L * f));
            canvas.drawRect(rectF3, paint2);
            if (this.T == null && Color.alpha(this.O) > 0) {
                int i6 = this.O;
                Paint paint3 = this.x;
                paint3.setColor(i6);
                paint3.setAlpha(Math.round((1.0f - f) * Color.alpha(this.O)));
                canvas.drawRect(rectF3, paint3);
            }
            canvas.restore();
            canvas.save();
            canvas.clipPath(this.J);
            super.dispatchDraw(canvas);
            canvas.restore();
            Paint paint4 = this.s;
            paint4.setAlpha((int) (Color.alpha(this.M) * f));
            RectF rectF5 = pm.P;
            rectF5.set(rectF3.left + pm.M(0.33f), rectF3.top + pm.M(0.33f), rectF3.right - pm.M(0.33f), rectF3.bottom - pm.M(0.33f));
            canvas.drawRoundRect(rectF5, V15, V15, paint4);
        }
    }

    public final void e() {
        qo1 qo1Var = this.b0;
        if (qo1Var != null && this.R) {
            qo1Var.run();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        View view = this.a;
        view.getLocationInWindow(iArr);
        getLocationInWindow(iArr2);
        float scaleX = ((iArr[0] - iArr2[0]) - ((1.0f - view.getScaleX()) * view.getPivotX())) - view.getTranslationX();
        float scaleY = ((iArr[1] - iArr2[1]) - ((1.0f - view.getScaleY()) * view.getPivotY())) - view.getTranslationY();
        RectF rectF = this.y;
        rectF.set(scaleX, scaleY, view.getWidth() + scaleX, view.getHeight() + scaleY);
        rectF.inset(0.0f, 0.0f);
    }

    public final void f() {
        float f;
        e();
        this.d.measure(0, 0);
        int i = this.n;
        boolean z = this.f0;
        RectF rectF = this.y;
        if (z) {
            int i2 = this.a0;
            if (i2 > 0) {
                i = Math.min(i, i2 - this.W);
            } else {
                float f2 = rectF.top;
                if (f2 > 0.0f) {
                    i = c50.z(16.0f, (int) f2, i);
                }
            }
        }
        if (!this.f0 && getHeight() > 0) {
            i = c50.z(16.0f, getHeight(), i);
        }
        int max = Math.max(this.P, this.d.getMeasuredWidth());
        int min = Math.min(this.d.getMeasuredHeight(), Math.max(pm.M(48.0f), i));
        if (rectF.centerX() > getWidth() / 2.0f) {
            f = rectF.right - max;
        } else {
            f = rectF.left;
        }
        float f3 = max;
        if (f + f3 > getWidth() - pm.M(8.0f)) {
            f = zo6.A(8.0f, getWidth(), max);
        }
        float max2 = Math.max(pm.M(8.0f), f);
        boolean z2 = this.f0;
        RectF rectF2 = this.H;
        if (z2) {
            if (this.d0) {
                float f4 = rectF.left;
                if (f4 + f3 > getWidth() - pm.M(8.0f)) {
                    f4 = rectF.centerX() - (f3 / 2.0f);
                }
                float max3 = Math.max(pm.M(8.0f), Math.min(zo6.A(8.0f, getWidth(), max), f4));
                int i3 = this.a0;
                if (i3 > 0) {
                    float f5 = rectF.bottom;
                    float f6 = min;
                    float f7 = this.W;
                    if (f5 - f6 < f7) {
                        rectF2.set(max3, f7, f3 + max3, Math.min(f6 + f7, Math.max(f5, i3)));
                        return;
                    }
                }
                rectF2.set(max3, Math.max(pm.M(8.0f), rectF.bottom - min), f3 + max3, rectF.bottom);
                return;
            }
            float f8 = min;
            float max4 = Math.max(pm.M(8.0f), (rectF.top - pm.M(8.0f)) - f8);
            rectF2.set(max2, max4, f3 + max2, f8 + max4);
            return;
        }
        float f9 = rectF.top;
        if (getHeight() > 0 && min + f9 > getHeight() - pm.M(8.0f)) {
            f9 = Math.max(pm.M(8.0f), (getHeight() - pm.M(8.0f)) - min);
        }
        rectF2.set(max2, f9, f3 + max2, min + f9);
    }

    public final void g() {
        this.T = this.a.getBackground();
        b(this.Q);
        ata ataVar = new ata(new dn4(this.Q * 1000.0f));
        ataVar.m = vp1.k(1000.0f, 560.0f, 0.86f);
        this.k0 = ataVar;
        ataVar.b(new a05(this, (byte) 0));
        this.k0.h();
    }

    public final void h(ArrayList arrayList, ArrayList arrayList2) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, pm.M(6.0f), 0, pm.M(6.0f));
        c8 c8Var = new c8(0, this.b, getContext(), false, false);
        c8Var.k(rf6.M0(2131753710, null), 2131232072, null);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        int u0 = ave.u0(ave.z8, this.b);
        int i = this.N;
        c8Var.d(i, u0);
        c8Var.setBackground(ave.d0(ave.q1(0.08f, i), 2, -1));
        c8Var.setOnClickListener(new b05(this, (byte) 1));
        linearLayout.addView(c8Var, g2i.o(-1, 44));
        View view = new View(getContext());
        view.setBackgroundColor(ave.q1(0.06f, i));
        linearLayout.addView(view, g2i.o(-1, 8));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            View view2 = (View) arrayList.get(i2);
            Runnable runnable = (Runnable) arrayList2.get(i2);
            view2.setBackground(ave.d0(ave.q1(0.08f, i), 2, -1));
            if (runnable != null) {
                view2.setOnClickListener(new zz4(this, runnable, (byte) 1));
            }
            linearLayout.addView(view2, g2i.o(-1, 44));
        }
        this.e = this.d;
        j(linearLayout, true);
    }

    public final void i(int i) {
        this.P = pm.M(i);
    }

    public final void j(final LinearLayout linearLayout, boolean z) {
        int i;
        float f;
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        final LinearLayout linearLayout2 = this.d;
        final int scrollY = this.h.getScrollY();
        int i2 = 0;
        if (z) {
            this.j0 = scrollY;
            i = 0;
        } else {
            i = this.j0;
        }
        RectF rectF = this.h0;
        RectF rectF2 = this.H;
        rectF.set(rectF2);
        this.d = linearLayout;
        if (linearLayout.getParent() == null) {
            this.f.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        }
        while (true) {
            f = 1.0f;
            if (i2 >= linearLayout.getChildCount()) {
                break;
            }
            View childAt = linearLayout.getChildAt(i2);
            childAt.setAlpha(1.0f);
            childAt.setTranslationY(0.0f);
            childAt.setScaleX(1.0f);
            childAt.setScaleY(1.0f);
            i2++;
        }
        f();
        this.i0.set(rectF2);
        rectF2.set(rectF);
        if (!z) {
            f = -1.0f;
        }
        final float f2 = f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.g0 = ofFloat;
        final int i3 = i;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                d05 d05Var = d05.this;
                RectF rectF3 = d05Var.H;
                RectF rectF4 = d05Var.h0;
                float f3 = rectF4.left;
                RectF rectF5 = d05Var.i0;
                rectF3.set(pm.V1(f3, rectF5.left, floatValue), pm.V1(rectF4.top, rectF5.top, floatValue), pm.V1(rectF4.right, rectF5.right, floatValue), pm.V1(rectF4.bottom, rectF5.bottom, floatValue));
                float max = Math.max(rectF4.width(), rectF5.width());
                float f4 = f2;
                LinearLayout linearLayout3 = linearLayout2;
                linearLayout3.setTranslationX((-f4) * max * floatValue);
                float f5 = 1.0f - floatValue;
                linearLayout3.setAlpha(f5);
                LinearLayout linearLayout4 = linearLayout;
                linearLayout4.setTranslationX(f4 * max * f5);
                linearLayout4.setTranslationY(scrollY - i3);
                linearLayout4.setAlpha(floatValue);
                d05Var.requestLayout();
                d05Var.invalidate();
            }
        });
        this.g0.addListener(new vq1(this, linearLayout2, linearLayout, i3, (byte) 2));
        this.g0.setDuration(260L);
        this.g0.setInterpolator(l0);
        this.g0.start();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.g0 == null) {
            f();
        }
        RectF rectF = this.H;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) rectF.width(), 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((int) rectF.height(), 1073741824);
        ScrollView scrollView = this.h;
        scrollView.measure(makeMeasureSpec, makeMeasureSpec2);
        scrollView.layout((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
