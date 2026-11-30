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
public final class pj3 extends FrameLayout {
    public final byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public pj3(Context context) {
        super(context);
        LinearLayout j = ck9.j(context, 1);
        addView(j, que.e(-2, -2, 17));
        de0 de0Var = new de0(context);
        this.b = de0Var;
        j.addView(de0Var, que.r(130, 130, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(sc6.M0(2131748568, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        j.addView(textView, que.t(-2, -2, 1, 0, 8, 0, 0));
        d51 d51Var = new d51(null, context, true);
        this.d = d51Var;
        d51Var.i(sc6.M0(2131748567, null), false, true);
        j.addView(d51Var, que.t((int) ((d51Var.d.e() + gl.M(24.0f)) / gl.p), 38, 1, 0, 18, 0, 0));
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
                    paint.setStrokeWidth(gl.M(1.33f));
                    paint.setColor(((dk3) obj).getThemedColor(pqb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, gl.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(gl.M(1.33f));
                    paint2.setColor(((kk6) obj).getThemedColor(pqb.Fi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, gl.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                p2a p2aVar = (p2a) obj;
                if (!this.c && p2aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, gl.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (p2aVar.r * 255.0f));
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
                        v46 v46Var = limitPreviewView.f0;
                        canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((lo0) ((tg0) v46Var).b).t0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                wk8 wk8Var = (wk8) this.d;
                Drawable drawable = wk8Var.n1;
                int i2 = (wk8Var.y1 - wk8Var.t0) - M;
                if (wk8Var.B0 == 1) {
                    i2 = (int) (wk8Var.l1.getTranslationY() + i2);
                }
                int M2 = gl.M(20.0f) + i2;
                int M3 = gl.M(15.0f) + getMeasuredHeight();
                int i3 = wk8Var.t0;
                int i4 = M3 + i3;
                if (i3 + i2 < a.getCurrentActionBarHeight()) {
                    float M4 = gl.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i2) - wk8Var.t0) / M4);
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
                    pqb.s0.setColor(pqb.w0(null, pqb.h5, false));
                    rectF.set(wk8Var.u0, wk8Var.t0 + i, getMeasuredWidth() - wk8Var.u0, gl.M(24.0f) + wk8Var.t0 + i);
                    canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, pqb.s0);
                }
                if (f != 0.0f) {
                    int M5 = gl.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i6, (getMeasuredWidth() + M5) / 2, gl.M(4.0f) + i6);
                    int w0 = pqb.w0(null, pqb.zj, false);
                    int alpha = Color.alpha(w0);
                    pqb.s0.setColor(w0);
                    pqb.s0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), pqb.s0);
                }
                int w02 = pqb.w0(null, pqb.h5, false);
                pqb.s0.setColor(Color.argb((int) (wk8Var.p1.getAlpha() * 255.0f), Color.red(w02), Color.green(w02), Color.blue(w02)));
                canvas.drawRect(wk8Var.u0, 0.0f, getMeasuredWidth() - wk8Var.u0, gl.m, pqb.s0);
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
                wk8 wk8Var = (wk8) this.d;
                if (motionEvent.getAction() == 0 && wk8Var.y1 != 0) {
                    if (motionEvent.getY() < gl.M(12.0f) + wk8Var.y1 && wk8Var.p1.getAlpha() == 0.0f) {
                        wk8Var.dismiss();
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
                ((wk8) this.d).H0();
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
                wk8 wk8Var = (wk8) this.d;
                fm fmVar = wk8Var.x1;
                sk8 sk8Var = wk8Var.m1;
                qk8 qk8Var = wk8Var.l1;
                if (!wk8Var.W) {
                    this.c = true;
                    int i4 = wk8Var.u0;
                    setPadding(i4, gl.m, i4, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) qk8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) wk8Var.o1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = gl.M(15.0f) + wk8Var.t0 + gl.m;
                int R = sk8Var.R();
                for (int i5 = 0; i5 < R; i5++) {
                    if (i5 == 0) {
                        fmVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (wk8Var.u0 << 1)), 1073741824), i2);
                        M = fmVar.getMeasuredHeight();
                    } else {
                        M = ((sk8Var.M(i5) - 1) * gl.M(50.0f)) + gl.M(32.0f);
                    }
                    M2 = M + M2;
                }
                if (M2 < paddingTop) {
                    i3 = paddingTop - M2;
                } else {
                    i3 = paddingTop - ((paddingTop / 5) * 3);
                }
                int M3 = gl.M(8.0f) + i3;
                if (qk8Var.getPaddingTop() != M3) {
                    this.c = true;
                    qk8Var.setPinnedSectionOffsetY(-M3);
                    qk8Var.setPadding(0, M3, 0, gl.n);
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
                if (!((wk8) this.d).J && super.onTouchEvent(motionEvent)) {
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
                    ((de0) this.b).setImageDrawable(new j49(2131624318, gl.M(130.0f), gl.M(130.0f)));
                    this.c = true;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public pj3(wk8 wk8Var, Context context) {
        super(context);
        this.d = wk8Var;
        this.c = false;
        this.b = new RectF();
    }

    public pj3(kk6 kk6Var, Activity activity, boolean z) {
        super(activity);
        this.d = kk6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    public pj3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    public pj3(p2a p2aVar, Context context, boolean z) {
        super(context);
        this.d = p2aVar;
        this.c = z;
    }

    public pj3(dk3 dk3Var, Activity activity, boolean z) {
        super(activity);
        this.d = dk3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
