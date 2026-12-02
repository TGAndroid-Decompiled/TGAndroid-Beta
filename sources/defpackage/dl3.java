package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class dl3 extends FrameLayout {
    public final byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public dl3(Context context) {
        super(context);
        LinearLayout j = dn9.j(context, 1);
        addView(j, tye.e(-2, -2, 17));
        af0 af0Var = new af0(context);
        this.b = af0Var;
        j.addView(af0Var, tye.r(130, 130, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(pf6.M0(2131748565, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        j.addView(textView, tye.t(-2, -2, 1, 0, 8, 0, 0));
        a61 a61Var = new a61(null, context, true);
        this.d = a61Var;
        a61Var.i(pf6.M0(2131748564, null), false, true);
        j.addView(a61Var, tye.t((int) ((a61Var.d.e() + ol.M(24.0f)) / ol.p), 38, 1, 0, 18, 0, 0));
        a61Var.setOnClickListener(new v10((byte) 1));
        setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-16777216, -11184811}));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                Paint paint = (Paint) this.b;
                if (this.c) {
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(ol.M(1.33f));
                    paint.setColor(((rl3) obj).getThemedColor(xtb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ol.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(ol.M(1.33f));
                    paint2.setColor(((fn6) obj).getThemedColor(xtb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ol.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                p5a p5aVar = (p5a) obj;
                if (!this.c && p5aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, ol.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (p5aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, ol.M(18.0f), getMeasuredHeight(), (Paint) this.b);
                    canvas.restore();
                    return;
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        switch (this.a) {
            case 1:
                boolean z2 = this.c;
                LimitPreviewView limitPreviewView = (LimitPreviewView) this.d;
                if (view instanceof TextView) {
                    boolean drawChild = super.drawChild(canvas, view, j);
                    float f = limitPreviewView.a;
                    boolean z3 = false;
                    if (f != 0.0f && f <= 1.0f && z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (f == 1.0f && !z2) {
                        z3 = true;
                    }
                    if ((z || z3) && limitPreviewView.e()) {
                        canvas.saveLayer(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (Paint) this.b, 31);
                        q76 q76Var = limitPreviewView.f0;
                        canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((ip0) ((ah0) q76Var).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
                        canvas.restore();
                        invalidate();
                        return drawChild;
                    }
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        switch (this.a) {
            case 4:
                RectF rectF = (RectF) this.b;
                int M = ol.M(13.0f);
                bo8 bo8Var = (bo8) this.d;
                Drawable drawable = bo8Var.j1;
                int i2 = (bo8Var.u1 - bo8Var.r0) - M;
                if (bo8Var.z0 == 1) {
                    i2 = (int) (bo8Var.h1.getTranslationY() + i2);
                }
                int M2 = ol.M(20.0f) + i2;
                int M3 = ol.M(15.0f) + getMeasuredHeight();
                int i3 = bo8Var.r0;
                int i4 = M3 + i3;
                if (i3 + i2 < a.getCurrentActionBarHeight()) {
                    float M4 = ol.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i2) - bo8Var.r0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i2 -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i4 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i5 = ol.m;
                int i6 = M2 + i5;
                drawable.setBounds(0, i2 + i5, getMeasuredWidth(), i4);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    xtb.s0.setColor(xtb.w0(null, xtb.h5, false));
                    rectF.set(bo8Var.s0, bo8Var.r0 + i, getMeasuredWidth() - bo8Var.s0, ol.M(24.0f) + bo8Var.r0 + i);
                    canvas.drawRoundRect(rectF, ol.M(12.0f) * f, ol.M(12.0f) * f, xtb.s0);
                }
                if (f != 0.0f) {
                    int M5 = ol.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i6, (getMeasuredWidth() + M5) / 2, ol.M(4.0f) + i6);
                    int w0 = xtb.w0(null, xtb.zj, false);
                    int alpha = Color.alpha(w0);
                    xtb.s0.setColor(w0);
                    xtb.s0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), xtb.s0);
                }
                int w02 = xtb.w0(null, xtb.h5, false);
                xtb.s0.setColor(Color.argb((int) (bo8Var.l1.getAlpha() * 255.0f), Color.red(w02), Color.green(w02), Color.blue(w02)));
                canvas.drawRect(bo8Var.s0, 0.0f, getMeasuredWidth() - bo8Var.s0, ol.m, xtb.s0);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 4:
                bo8 bo8Var = (bo8) this.d;
                if (motionEvent.getAction() == 0 && bo8Var.u1 != 0) {
                    if (motionEvent.getY() < ol.M(12.0f) + bo8Var.u1 && bo8Var.l1.getAlpha() == 0.0f) {
                        bo8Var.dismiss();
                        return true;
                    }
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((bo8) this.d).B0();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int M;
        switch (this.a) {
            case 4:
                int size = View.MeasureSpec.getSize(i2);
                bo8 bo8Var = (bo8) this.d;
                nm nmVar = bo8Var.t1;
                xn8 xn8Var = bo8Var.i1;
                vn8 vn8Var = bo8Var.h1;
                if (!bo8Var.V) {
                    this.c = true;
                    int i4 = bo8Var.s0;
                    setPadding(i4, ol.m, i4, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) vn8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) bo8Var.k1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = ol.M(15.0f) + bo8Var.r0 + ol.m;
                int R = xn8Var.R();
                for (int i5 = 0; i5 < R; i5++) {
                    if (i5 == 0) {
                        nmVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (bo8Var.s0 << 1)), 1073741824), i2);
                        M = nmVar.getMeasuredHeight();
                    } else {
                        M = ((xn8Var.M(i5) - 1) * ol.M(50.0f)) + ol.M(32.0f);
                    }
                    M2 = M + M2;
                }
                if (M2 < paddingTop) {
                    i3 = paddingTop - M2;
                } else {
                    i3 = paddingTop - ((paddingTop / 5) * 3);
                }
                int M3 = ol.M(8.0f) + i3;
                if (vn8Var.getPaddingTop() != M3) {
                    this.c = true;
                    vn8Var.setPinnedSectionOffsetY(-M3);
                    vn8Var.setPadding(0, M3, 0, ol.n);
                    this.c = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 4:
                if (!((bo8) this.d).I && super.onTouchEvent(motionEvent)) {
                    return true;
                }
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 4:
                if (!this.c) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 2:
                super.setVisibility(i);
                if (i == 0 && !this.c) {
                    ((af0) this.b).setImageDrawable(new l79(2131624318, ol.M(130.0f), ol.M(130.0f)));
                    this.c = true;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public dl3(bo8 bo8Var, Context context) {
        super(context);
        this.d = bo8Var;
        this.c = false;
        this.b = new RectF();
    }

    public dl3(fn6 fn6Var, Activity activity, boolean z) {
        super(activity);
        this.d = fn6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    public dl3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    public dl3(p5a p5aVar, Context context, boolean z) {
        super(context);
        this.d = p5aVar;
        this.c = z;
    }

    public dl3(rl3 rl3Var, Activity activity, boolean z) {
        super(activity);
        this.d = rl3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
