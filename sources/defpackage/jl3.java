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
public final class jl3 extends FrameLayout {
    public final byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public jl3(Context context) {
        super(context);
        LinearLayout j = to9.j(context, 1);
        addView(j, n0f.e(-2, -2, 17));
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        j.addView(gf0Var, n0f.r(130, 130, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(fg6.M0(2131748566, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        j.addView(textView, n0f.t(-2, -2, 1, 0, 8, 0, 0));
        g61 g61Var = new g61(null, context, true);
        this.d = g61Var;
        g61Var.i(fg6.M0(2131748565, null), false, true);
        j.addView(g61Var, n0f.t((int) ((g61Var.d.e() + ul.M(24.0f)) / ul.p), 38, 1, 0, 18, 0, 0));
        g61Var.setOnClickListener(new b20((byte) 1));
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
                    paint.setStrokeWidth(ul.M(1.33f));
                    paint.setColor(((xl3) obj).getThemedColor(svb.Di));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ul.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(ul.M(1.33f));
                    paint2.setColor(((wn6) obj).getThemedColor(svb.Di));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ul.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                i7a i7aVar = (i7a) obj;
                if (!this.c && i7aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, ul.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (i7aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, ul.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                        f86 f86Var = limitPreviewView.f0;
                        canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((op0) ((wh0) f86Var).b).v0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = ul.M(13.0f);
                rp8 rp8Var = (rp8) this.d;
                Drawable drawable = rp8Var.j1;
                int i2 = (rp8Var.u1 - rp8Var.r0) - M;
                if (rp8Var.z0 == 1) {
                    i2 = (int) (rp8Var.h1.getTranslationY() + i2);
                }
                int M2 = ul.M(20.0f) + i2;
                int M3 = ul.M(15.0f) + getMeasuredHeight();
                int i3 = rp8Var.r0;
                int i4 = M3 + i3;
                if (i3 + i2 < a.getCurrentActionBarHeight()) {
                    float M4 = ul.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i2) - rp8Var.r0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i2 -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i4 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i5 = ul.m;
                int i6 = M2 + i5;
                drawable.setBounds(0, i2 + i5, getMeasuredWidth(), i4);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    svb.s0.setColor(svb.x0(null, svb.h5, false));
                    rectF.set(rp8Var.s0, rp8Var.r0 + i, getMeasuredWidth() - rp8Var.s0, ul.M(24.0f) + rp8Var.r0 + i);
                    canvas.drawRoundRect(rectF, ul.M(12.0f) * f, ul.M(12.0f) * f, svb.s0);
                }
                if (f != 0.0f) {
                    int M5 = ul.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i6, (getMeasuredWidth() + M5) / 2, ul.M(4.0f) + i6);
                    int x0 = svb.x0(null, svb.xj, false);
                    int alpha = Color.alpha(x0);
                    svb.s0.setColor(x0);
                    svb.s0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, ul.M(2.0f), ul.M(2.0f), svb.s0);
                }
                int x02 = svb.x0(null, svb.h5, false);
                svb.s0.setColor(Color.argb((int) (rp8Var.l1.getAlpha() * 255.0f), Color.red(x02), Color.green(x02), Color.blue(x02)));
                canvas.drawRect(rp8Var.s0, 0.0f, getMeasuredWidth() - rp8Var.s0, ul.m, svb.s0);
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
                rp8 rp8Var = (rp8) this.d;
                if (motionEvent.getAction() == 0 && rp8Var.u1 != 0) {
                    if (motionEvent.getY() < ul.M(12.0f) + rp8Var.u1 && rp8Var.l1.getAlpha() == 0.0f) {
                        rp8Var.dismiss();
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
                ((rp8) this.d).B0();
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
                rp8 rp8Var = (rp8) this.d;
                tm tmVar = rp8Var.t1;
                np8 np8Var = rp8Var.i1;
                lp8 lp8Var = rp8Var.h1;
                if (!rp8Var.V) {
                    this.c = true;
                    int i4 = rp8Var.s0;
                    setPadding(i4, ul.m, i4, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) lp8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) rp8Var.k1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = ul.M(15.0f) + rp8Var.r0 + ul.m;
                int R = np8Var.R();
                for (int i5 = 0; i5 < R; i5++) {
                    if (i5 == 0) {
                        tmVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (rp8Var.s0 << 1)), 1073741824), i2);
                        M = tmVar.getMeasuredHeight();
                    } else {
                        M = ((np8Var.M(i5) - 1) * ul.M(50.0f)) + ul.M(32.0f);
                    }
                    M2 = M + M2;
                }
                if (M2 < paddingTop) {
                    i3 = paddingTop - M2;
                } else {
                    i3 = paddingTop - ((paddingTop / 5) * 3);
                }
                int M3 = ul.M(8.0f) + i3;
                if (lp8Var.getPaddingTop() != M3) {
                    this.c = true;
                    lp8Var.setPinnedSectionOffsetY(-M3);
                    lp8Var.setPadding(0, M3, 0, ul.n);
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
                if (!((rp8) this.d).I && super.onTouchEvent(motionEvent)) {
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
                    ((gf0) this.b).setImageDrawable(new d99(2131624319, ul.M(130.0f), ul.M(130.0f)));
                    this.c = true;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public jl3(rp8 rp8Var, Context context) {
        super(context);
        this.d = rp8Var;
        this.c = false;
        this.b = new RectF();
    }

    public jl3(wn6 wn6Var, Activity activity, boolean z) {
        super(activity);
        this.d = wn6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    public jl3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    public jl3(i7a i7aVar, Context context, boolean z) {
        super(context);
        this.d = i7aVar;
        this.c = z;
    }

    public jl3(xl3 xl3Var, Activity activity, boolean z) {
        super(activity);
        this.d = xl3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
