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
public final class qp3 extends FrameLayout {
    public final byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public qp3(Context context) {
        super(context);
        LinearLayout j = hd9.j(context, 1);
        addView(j, eff.e(-2, -2, 17));
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        j.addView(yg0Var, eff.r(130, 130, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(uo6.M0(2131748461, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        j.addView(textView, eff.t(-2, -2, 1, 0, 8, 0, 0));
        d81 d81Var = new d81(null, context, true);
        this.d = d81Var;
        d81Var.i(uo6.M0(2131748460, null), false, true);
        j.addView(d81Var, eff.t((int) ((d81Var.d.e() + cn.M(24.0f)) / cn.p), 38, 1, 0, 18, 0, 0));
        d81Var.setOnClickListener(new q30((byte) 1));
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
                    paint.setStrokeWidth(cn.M(1.33f));
                    paint.setColor(((eq3) obj).getThemedColor(d7c.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, cn.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(cn.M(1.33f));
                    paint2.setColor(((pw6) obj).getThemedColor(d7c.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, cn.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                oha ohaVar = (oha) obj;
                if (!this.c && ohaVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, cn.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (ohaVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, cn.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                        wg6 wg6Var = limitPreviewView.i0;
                        canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((jr0) ((wg0) wg6Var).b).D0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = cn.M(13.0f);
                xy8 xy8Var = (xy8) this.d;
                Drawable drawable = xy8Var.m1;
                int i2 = (xy8Var.x1 - xy8Var.u0) - M;
                if (xy8Var.C0 == 1) {
                    i2 = (int) (xy8Var.k1.getTranslationY() + i2);
                }
                int M2 = cn.M(20.0f) + i2;
                int M3 = cn.M(15.0f) + getMeasuredHeight();
                int i3 = xy8Var.u0;
                int i4 = M3 + i3;
                if (i3 + i2 < a.getCurrentActionBarHeight()) {
                    float M4 = cn.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i2) - xy8Var.u0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i2 -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i4 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i5 = cn.m;
                int i6 = M2 + i5;
                drawable.setBounds(0, i2 + i5, getMeasuredWidth(), i4);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    d7c.q0.setColor(d7c.v0(null, d7c.b5, false));
                    rectF.set(xy8Var.v0, xy8Var.u0 + i, getMeasuredWidth() - xy8Var.v0, cn.M(24.0f) + xy8Var.u0 + i);
                    canvas.drawRoundRect(rectF, cn.M(12.0f) * f, cn.M(12.0f) * f, d7c.q0);
                }
                if (f != 0.0f) {
                    int M5 = cn.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i6, (getMeasuredWidth() + M5) / 2, cn.M(4.0f) + i6);
                    int v0 = d7c.v0(null, d7c.rj, false);
                    int alpha = Color.alpha(v0);
                    d7c.q0.setColor(v0);
                    d7c.q0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), d7c.q0);
                }
                int v02 = d7c.v0(null, d7c.b5, false);
                d7c.q0.setColor(Color.argb((int) (xy8Var.o1.getAlpha() * 255.0f), Color.red(v02), Color.green(v02), Color.blue(v02)));
                canvas.drawRect(xy8Var.v0, 0.0f, getMeasuredWidth() - xy8Var.v0, cn.m, d7c.q0);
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
                xy8 xy8Var = (xy8) this.d;
                if (motionEvent.getAction() == 0 && xy8Var.x1 != 0) {
                    if (motionEvent.getY() < cn.M(12.0f) + xy8Var.x1 && xy8Var.o1.getAlpha() == 0.0f) {
                        xy8Var.dismiss();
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
                ((xy8) this.d).C0();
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
                xy8 xy8Var = (xy8) this.d;
                bo boVar = xy8Var.w1;
                sy8 sy8Var = xy8Var.l1;
                qy8 qy8Var = xy8Var.k1;
                if (!xy8Var.Y) {
                    this.c = true;
                    int i4 = xy8Var.v0;
                    setPadding(i4, cn.m, i4, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) qy8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) xy8Var.n1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = cn.M(15.0f) + xy8Var.u0 + cn.m;
                int R = sy8Var.R();
                for (int i5 = 0; i5 < R; i5++) {
                    if (i5 == 0) {
                        boVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (xy8Var.v0 << 1)), 1073741824), i2);
                        M = boVar.getMeasuredHeight();
                    } else {
                        M = ((sy8Var.M(i5) - 1) * cn.M(50.0f)) + cn.M(32.0f);
                    }
                    M2 = M + M2;
                }
                if (M2 < paddingTop) {
                    i3 = paddingTop - M2;
                } else {
                    i3 = paddingTop - ((paddingTop / 5) * 3);
                }
                int M3 = cn.M(8.0f) + i3;
                if (qy8Var.getPaddingTop() != M3) {
                    this.c = true;
                    qy8Var.setPinnedSectionOffsetY(-M3);
                    qy8Var.setPadding(0, M3, 0, cn.n);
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
                if (!((xy8) this.d).L && super.onTouchEvent(motionEvent)) {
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
                    ((yg0) this.b).setImageDrawable(new vi9(2131624333, cn.M(130.0f), cn.M(130.0f)));
                    this.c = true;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public qp3(xy8 xy8Var, Context context) {
        super(context);
        this.d = xy8Var;
        this.c = false;
        this.b = new RectF();
    }

    public qp3(pw6 pw6Var, Activity activity, boolean z) {
        super(activity);
        this.d = pw6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    public qp3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    public qp3(oha ohaVar, Context context, boolean z) {
        super(context);
        this.d = ohaVar;
        this.c = z;
    }

    public qp3(eq3 eq3Var, Activity activity, boolean z) {
        super(activity);
        this.d = eq3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
