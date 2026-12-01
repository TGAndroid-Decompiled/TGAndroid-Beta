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
public final class kk3 extends FrameLayout {
    public final byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public kk3(Context context) {
        super(context);
        LinearLayout i = nm9.i(context, 1);
        addView(i, vxe.e(-2, -2, 17));
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        i.addView(ne0Var, vxe.r(130, 130, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(ue6.M0(2131748568, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        i.addView(textView, vxe.t(-2, -2, 1, 0, 8, 0, 0));
        o51 o51Var = new o51(null, context, true);
        this.d = o51Var;
        o51Var.i(ue6.M0(2131748567, null), false, true);
        i.addView(o51Var, vxe.t((int) ((o51Var.d.e() + gl.M(24.0f)) / gl.p), 38, 1, 0, 18, 0, 0));
        o51Var.setOnClickListener(new i10((byte) 1));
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
                    paint.setStrokeWidth(gl.M(1.33f));
                    paint.setColor(((yk3) obj).getThemedColor(etb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, gl.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(gl.M(1.33f));
                    paint2.setColor(((lm6) obj).getThemedColor(etb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, gl.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                z4a z4aVar = (z4a) obj;
                if (!this.c && z4aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, gl.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (z4aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, gl.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                        v66 v66Var = limitPreviewView.f0;
                        canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((wo0) ((ng0) v66Var).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = gl.M(13.0f);
                mn8 mn8Var = (mn8) this.d;
                Drawable drawable = mn8Var.j1;
                int i2 = (mn8Var.u1 - mn8Var.r0) - M;
                if (mn8Var.z0 == 1) {
                    i2 = (int) (mn8Var.h1.getTranslationY() + i2);
                }
                int M2 = gl.M(20.0f) + i2;
                int M3 = gl.M(15.0f) + getMeasuredHeight();
                int i3 = mn8Var.r0;
                int i4 = M3 + i3;
                if (i3 + i2 < a.getCurrentActionBarHeight()) {
                    float M4 = gl.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i2) - mn8Var.r0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i2 -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i4 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i5 = gl.m;
                int i6 = M2 + i5;
                drawable.setBounds(0, i2 + i5, getMeasuredWidth(), i4);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    etb.s0.setColor(etb.w0(null, etb.h5, false));
                    rectF.set(mn8Var.s0, mn8Var.r0 + i, getMeasuredWidth() - mn8Var.s0, gl.M(24.0f) + mn8Var.r0 + i);
                    canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, etb.s0);
                }
                if (f != 0.0f) {
                    int M5 = gl.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i6, (getMeasuredWidth() + M5) / 2, gl.M(4.0f) + i6);
                    int w0 = etb.w0(null, etb.zj, false);
                    int alpha = Color.alpha(w0);
                    etb.s0.setColor(w0);
                    etb.s0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), etb.s0);
                }
                int w02 = etb.w0(null, etb.h5, false);
                etb.s0.setColor(Color.argb((int) (mn8Var.l1.getAlpha() * 255.0f), Color.red(w02), Color.green(w02), Color.blue(w02)));
                canvas.drawRect(mn8Var.s0, 0.0f, getMeasuredWidth() - mn8Var.s0, gl.m, etb.s0);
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
                mn8 mn8Var = (mn8) this.d;
                if (motionEvent.getAction() == 0 && mn8Var.u1 != 0) {
                    if (motionEvent.getY() < gl.M(12.0f) + mn8Var.u1 && mn8Var.l1.getAlpha() == 0.0f) {
                        mn8Var.dismiss();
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
                ((mn8) this.d).B0();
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
                mn8 mn8Var = (mn8) this.d;
                fm fmVar = mn8Var.t1;
                in8 in8Var = mn8Var.i1;
                gn8 gn8Var = mn8Var.h1;
                if (!mn8Var.V) {
                    this.c = true;
                    int i4 = mn8Var.s0;
                    setPadding(i4, gl.m, i4, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) gn8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) mn8Var.k1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = gl.M(15.0f) + mn8Var.r0 + gl.m;
                int R = in8Var.R();
                for (int i5 = 0; i5 < R; i5++) {
                    if (i5 == 0) {
                        fmVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (mn8Var.s0 << 1)), 1073741824), i2);
                        M = fmVar.getMeasuredHeight();
                    } else {
                        M = ((in8Var.M(i5) - 1) * gl.M(50.0f)) + gl.M(32.0f);
                    }
                    M2 = M + M2;
                }
                if (M2 < paddingTop) {
                    i3 = paddingTop - M2;
                } else {
                    i3 = paddingTop - ((paddingTop / 5) * 3);
                }
                int M3 = gl.M(8.0f) + i3;
                if (gn8Var.getPaddingTop() != M3) {
                    this.c = true;
                    gn8Var.setPinnedSectionOffsetY(-M3);
                    gn8Var.setPadding(0, M3, 0, gl.n);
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
                if (!((mn8) this.d).I && super.onTouchEvent(motionEvent)) {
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
                    ((ne0) this.b).setImageDrawable(new t69(2131624318, gl.M(130.0f), gl.M(130.0f)));
                    this.c = true;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public kk3(mn8 mn8Var, Context context) {
        super(context);
        this.d = mn8Var;
        this.c = false;
        this.b = new RectF();
    }

    public kk3(lm6 lm6Var, Activity activity, boolean z) {
        super(activity);
        this.d = lm6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    public kk3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    public kk3(z4a z4aVar, Context context, boolean z) {
        super(context);
        this.d = z4aVar;
        this.c = z;
    }

    public kk3(yk3 yk3Var, Activity activity, boolean z) {
        super(activity);
        this.d = yk3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
