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
public final class lm3 extends FrameLayout {
    public final byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public lm3(Context context) {
        super(context);
        LinearLayout j = g59.j(context, 1);
        addView(j, nqh.e(-2, -2, 17));
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        j.addView(cg0Var, nqh.r(130, 130, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(ki6.M0(2131748461, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        j.addView(textView, nqh.t(-2, -2, 1, 0, 8, 0, 0));
        v61 v61Var = new v61(null, context, true);
        this.d = v61Var;
        v61Var.i(ki6.M0(2131748460, null), false, true);
        j.addView(v61Var, nqh.t((int) ((v61Var.d.e() + nm.M(24.0f)) / nm.p), 38, 1, 0, 18, 0, 0));
        v61Var.setOnClickListener(new z20((byte) 1));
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
                    paint.setStrokeWidth(nm.M(1.33f));
                    paint.setColor(((zm3) obj).getThemedColor(aje.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, nm.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(nm.M(1.33f));
                    paint2.setColor(((dq6) obj).getThemedColor(aje.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, nm.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                n8a n8aVar = (n8a) obj;
                if (!this.c && n8aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, nm.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (n8aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, nm.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                        pa6 pa6Var = limitPreviewView.i0;
                        canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((hq0) ((ag0) pa6Var).b).D0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = nm.M(13.0f);
                ir8 ir8Var = (ir8) this.d;
                Drawable drawable = ir8Var.m1;
                int i2 = (ir8Var.x1 - ir8Var.u0) - M;
                if (ir8Var.C0 == 1) {
                    i2 = (int) (ir8Var.k1.getTranslationY() + i2);
                }
                int M2 = nm.M(20.0f) + i2;
                int M3 = nm.M(15.0f) + getMeasuredHeight();
                int i3 = ir8Var.u0;
                int i4 = M3 + i3;
                if (i3 + i2 < a.getCurrentActionBarHeight()) {
                    float M4 = nm.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i2) - ir8Var.u0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i2 -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i4 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i5 = nm.m;
                int i6 = M2 + i5;
                drawable.setBounds(0, i2 + i5, getMeasuredWidth(), i4);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    aje.q0.setColor(aje.v0(null, aje.b5, false));
                    rectF.set(ir8Var.v0, ir8Var.u0 + i, getMeasuredWidth() - ir8Var.v0, nm.M(24.0f) + ir8Var.u0 + i);
                    canvas.drawRoundRect(rectF, nm.M(12.0f) * f, nm.M(12.0f) * f, aje.q0);
                }
                if (f != 0.0f) {
                    int M5 = nm.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i6, (getMeasuredWidth() + M5) / 2, nm.M(4.0f) + i6);
                    int v0 = aje.v0(null, aje.rj, false);
                    int alpha = Color.alpha(v0);
                    aje.q0.setColor(v0);
                    aje.q0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), aje.q0);
                }
                int v02 = aje.v0(null, aje.b5, false);
                aje.q0.setColor(Color.argb((int) (ir8Var.o1.getAlpha() * 255.0f), Color.red(v02), Color.green(v02), Color.blue(v02)));
                canvas.drawRect(ir8Var.v0, 0.0f, getMeasuredWidth() - ir8Var.v0, nm.m, aje.q0);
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
                ir8 ir8Var = (ir8) this.d;
                if (motionEvent.getAction() == 0 && ir8Var.x1 != 0) {
                    if (motionEvent.getY() < nm.M(12.0f) + ir8Var.x1 && ir8Var.o1.getAlpha() == 0.0f) {
                        ir8Var.dismiss();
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
                ((ir8) this.d).C0();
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
                ir8 ir8Var = (ir8) this.d;
                mn mnVar = ir8Var.w1;
                dr8 dr8Var = ir8Var.l1;
                br8 br8Var = ir8Var.k1;
                if (!ir8Var.Y) {
                    this.c = true;
                    int i4 = ir8Var.v0;
                    setPadding(i4, nm.m, i4, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) br8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) ir8Var.n1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = nm.M(15.0f) + ir8Var.u0 + nm.m;
                int R = dr8Var.R();
                for (int i5 = 0; i5 < R; i5++) {
                    if (i5 == 0) {
                        mnVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (ir8Var.v0 << 1)), 1073741824), i2);
                        M = mnVar.getMeasuredHeight();
                    } else {
                        M = ((dr8Var.M(i5) - 1) * nm.M(50.0f)) + nm.M(32.0f);
                    }
                    M2 = M + M2;
                }
                if (M2 < paddingTop) {
                    i3 = paddingTop - M2;
                } else {
                    i3 = paddingTop - ((paddingTop / 5) * 3);
                }
                int M3 = nm.M(8.0f) + i3;
                if (br8Var.getPaddingTop() != M3) {
                    this.c = true;
                    br8Var.setPinnedSectionOffsetY(-M3);
                    br8Var.setPadding(0, M3, 0, nm.n);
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
                if (!((ir8) this.d).L && super.onTouchEvent(motionEvent)) {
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
                    ((cg0) this.b).setImageDrawable(new pa9(2131624333, nm.M(130.0f), nm.M(130.0f)));
                    this.c = true;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public lm3(ir8 ir8Var, Context context) {
        super(context);
        this.d = ir8Var;
        this.c = false;
        this.b = new RectF();
    }

    public lm3(dq6 dq6Var, Activity activity, boolean z) {
        super(activity);
        this.d = dq6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    public lm3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    public lm3(n8a n8aVar, Context context, boolean z) {
        super(context);
        this.d = n8aVar;
        this.c = z;
    }

    public lm3(zm3 zm3Var, Activity activity, boolean z) {
        super(activity);
        this.d = zm3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
