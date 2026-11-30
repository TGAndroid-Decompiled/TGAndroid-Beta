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
public final class rj3 extends FrameLayout {
    public final byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public rj3(Context context) {
        super(context);
        LinearLayout i = jl9.i(context, 1);
        addView(i, rwe.e(-2, -2, 17));
        de0 de0Var = new de0(context);
        this.b = de0Var;
        i.addView(de0Var, rwe.r(130, 130, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(xd6.M0(2131748568, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        i.addView(textView, rwe.t(-2, -2, 1, 0, 8, 0, 0));
        d51 d51Var = new d51(null, context, true);
        this.d = d51Var;
        d51Var.i(xd6.M0(2131748567, null), false, true);
        i.addView(d51Var, rwe.t((int) ((d51Var.d.e() + hl.M(24.0f)) / hl.p), 38, 1, 0, 18, 0, 0));
        d51Var.setOnClickListener(new x00((byte) 1));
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
                    paint.setStrokeWidth(hl.M(1.33f));
                    paint.setColor(((gk3) obj).getThemedColor(xrb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, hl.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(hl.M(1.33f));
                    paint2.setColor(((ol6) obj).getThemedColor(xrb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, hl.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                w3a w3aVar = (w3a) obj;
                if (!this.c && w3aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, hl.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (w3aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, hl.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                        y56 y56Var = limitPreviewView.f0;
                        canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((lo0) ((tg0) y56Var).b).u0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = hl.M(13.0f);
                gm8 gm8Var = (gm8) this.d;
                Drawable drawable = gm8Var.n1;
                int i2 = (gm8Var.y1 - gm8Var.t0) - M;
                if (gm8Var.B0 == 1) {
                    i2 = (int) (gm8Var.l1.getTranslationY() + i2);
                }
                int M2 = hl.M(20.0f) + i2;
                int M3 = hl.M(15.0f) + getMeasuredHeight();
                int i3 = gm8Var.t0;
                int i4 = M3 + i3;
                if (i3 + i2 < a.getCurrentActionBarHeight()) {
                    float M4 = hl.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i2) - gm8Var.t0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i2 -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i4 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i5 = hl.m;
                int i6 = M2 + i5;
                drawable.setBounds(0, i2 + i5, getMeasuredWidth(), i4);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    xrb.s0.setColor(xrb.w0(null, xrb.h5, false));
                    rectF.set(gm8Var.u0, gm8Var.t0 + i, getMeasuredWidth() - gm8Var.u0, hl.M(24.0f) + gm8Var.t0 + i);
                    canvas.drawRoundRect(rectF, hl.M(12.0f) * f, hl.M(12.0f) * f, xrb.s0);
                }
                if (f != 0.0f) {
                    int M5 = hl.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i6, (getMeasuredWidth() + M5) / 2, hl.M(4.0f) + i6);
                    int w0 = xrb.w0(null, xrb.zj, false);
                    int alpha = Color.alpha(w0);
                    xrb.s0.setColor(w0);
                    xrb.s0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), xrb.s0);
                }
                int w02 = xrb.w0(null, xrb.h5, false);
                xrb.s0.setColor(Color.argb((int) (gm8Var.p1.getAlpha() * 255.0f), Color.red(w02), Color.green(w02), Color.blue(w02)));
                canvas.drawRect(gm8Var.u0, 0.0f, getMeasuredWidth() - gm8Var.u0, hl.m, xrb.s0);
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
                gm8 gm8Var = (gm8) this.d;
                if (motionEvent.getAction() == 0 && gm8Var.y1 != 0) {
                    if (motionEvent.getY() < hl.M(12.0f) + gm8Var.y1 && gm8Var.p1.getAlpha() == 0.0f) {
                        gm8Var.dismiss();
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
                ((gm8) this.d).H0();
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
                gm8 gm8Var = (gm8) this.d;
                gm gmVar = gm8Var.x1;
                cm8 cm8Var = gm8Var.m1;
                am8 am8Var = gm8Var.l1;
                if (!gm8Var.W) {
                    this.c = true;
                    int i4 = gm8Var.u0;
                    setPadding(i4, hl.m, i4, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) am8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) gm8Var.o1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = hl.M(15.0f) + gm8Var.t0 + hl.m;
                int R = cm8Var.R();
                for (int i5 = 0; i5 < R; i5++) {
                    if (i5 == 0) {
                        gmVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (gm8Var.u0 << 1)), 1073741824), i2);
                        M = gmVar.getMeasuredHeight();
                    } else {
                        M = ((cm8Var.M(i5) - 1) * hl.M(50.0f)) + hl.M(32.0f);
                    }
                    M2 = M + M2;
                }
                if (M2 < paddingTop) {
                    i3 = paddingTop - M2;
                } else {
                    i3 = paddingTop - ((paddingTop / 5) * 3);
                }
                int M3 = hl.M(8.0f) + i3;
                if (am8Var.getPaddingTop() != M3) {
                    this.c = true;
                    am8Var.setPinnedSectionOffsetY(-M3);
                    am8Var.setPadding(0, M3, 0, hl.n);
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
                if (!((gm8) this.d).J && super.onTouchEvent(motionEvent)) {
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
                    ((de0) this.b).setImageDrawable(new p59(2131624318, hl.M(130.0f), hl.M(130.0f)));
                    this.c = true;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public rj3(gm8 gm8Var, Context context) {
        super(context);
        this.d = gm8Var;
        this.c = false;
        this.b = new RectF();
    }

    public rj3(ol6 ol6Var, Activity activity, boolean z) {
        super(activity);
        this.d = ol6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    public rj3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    public rj3(w3a w3aVar, Context context, boolean z) {
        super(context);
        this.d = w3aVar;
        this.c = z;
    }

    public rj3(gk3 gk3Var, Activity activity, boolean z) {
        super(activity);
        this.d = gk3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
