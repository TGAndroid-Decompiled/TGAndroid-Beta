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
public final class ml3 extends FrameLayout {
    public final byte a = 0;
    public Object b;
    public boolean c;
    public final Object d;

    public ml3(Context context) {
        super(context);
        LinearLayout j = gp9.j(context, 1);
        addView(j, b1f.e(-2, -2, 17));
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        j.addView(lf0Var, b1f.r(130, 130, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(jh6.M0(2131748549, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        j.addView(textView, b1f.t(-2, -2, 1, 0, 8, 0, 0));
        l61 l61Var = new l61(null, context, true);
        this.d = l61Var;
        l61Var.i(jh6.M0(2131748548, null), false, true);
        j.addView(l61Var, b1f.t((int) ((l61Var.d.e() + am.M(24.0f)) / am.p), 38, 1, 0, 18, 0, 0));
        l61Var.setOnClickListener(new f20((byte) 1));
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
                    paint.setStrokeWidth(am.M(1.33f));
                    paint.setColor(((am3) obj).getThemedColor(jwb.Di));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, am.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(am.M(1.33f));
                    paint2.setColor(((bp6) obj).getThemedColor(jwb.Di));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, am.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                v7a v7aVar = (v7a) obj;
                if (!this.c && v7aVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, am.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (v7aVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, am.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                        k96 k96Var = limitPreviewView.f0;
                        canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((up0) ((mh0) k96Var).b).w0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = am.M(13.0f);
                mq8 mq8Var = (mq8) this.d;
                Drawable drawable = mq8Var.j1;
                int i2 = (mq8Var.u1 - mq8Var.r0) - M;
                if (mq8Var.z0 == 1) {
                    i2 = (int) (mq8Var.h1.getTranslationY() + i2);
                }
                int M2 = am.M(20.0f) + i2;
                int M3 = am.M(15.0f) + getMeasuredHeight();
                int i3 = mq8Var.r0;
                int i4 = M3 + i3;
                if (i3 + i2 < a.getCurrentActionBarHeight()) {
                    float M4 = am.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i2) - mq8Var.r0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i2 -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i4 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i5 = am.m;
                int i6 = M2 + i5;
                drawable.setBounds(0, i2 + i5, getMeasuredWidth(), i4);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    jwb.s0.setColor(jwb.x0(null, jwb.h5, false));
                    rectF.set(mq8Var.s0, mq8Var.r0 + i, getMeasuredWidth() - mq8Var.s0, am.M(24.0f) + mq8Var.r0 + i);
                    canvas.drawRoundRect(rectF, am.M(12.0f) * f, am.M(12.0f) * f, jwb.s0);
                }
                if (f != 0.0f) {
                    int M5 = am.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i6, (getMeasuredWidth() + M5) / 2, am.M(4.0f) + i6);
                    int x0 = jwb.x0(null, jwb.xj, false);
                    int alpha = Color.alpha(x0);
                    jwb.s0.setColor(x0);
                    jwb.s0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, am.M(2.0f), am.M(2.0f), jwb.s0);
                }
                int x02 = jwb.x0(null, jwb.h5, false);
                jwb.s0.setColor(Color.argb((int) (mq8Var.l1.getAlpha() * 255.0f), Color.red(x02), Color.green(x02), Color.blue(x02)));
                canvas.drawRect(mq8Var.s0, 0.0f, getMeasuredWidth() - mq8Var.s0, am.m, jwb.s0);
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
                mq8 mq8Var = (mq8) this.d;
                if (motionEvent.getAction() == 0 && mq8Var.u1 != 0) {
                    if (motionEvent.getY() < am.M(12.0f) + mq8Var.u1 && mq8Var.l1.getAlpha() == 0.0f) {
                        mq8Var.dismiss();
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
                ((mq8) this.d).B0();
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
                mq8 mq8Var = (mq8) this.d;
                zm zmVar = mq8Var.t1;
                iq8 iq8Var = mq8Var.i1;
                gq8 gq8Var = mq8Var.h1;
                if (!mq8Var.V) {
                    this.c = true;
                    int i4 = mq8Var.s0;
                    setPadding(i4, am.m, i4, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) gq8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) mq8Var.k1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = am.M(15.0f) + mq8Var.r0 + am.m;
                int R = iq8Var.R();
                for (int i5 = 0; i5 < R; i5++) {
                    if (i5 == 0) {
                        zmVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (mq8Var.s0 << 1)), 1073741824), i2);
                        M = zmVar.getMeasuredHeight();
                    } else {
                        M = ((iq8Var.M(i5) - 1) * am.M(50.0f)) + am.M(32.0f);
                    }
                    M2 = M + M2;
                }
                if (M2 < paddingTop) {
                    i3 = paddingTop - M2;
                } else {
                    i3 = paddingTop - ((paddingTop / 5) * 3);
                }
                int M3 = am.M(8.0f) + i3;
                if (gq8Var.getPaddingTop() != M3) {
                    this.c = true;
                    gq8Var.setPinnedSectionOffsetY(-M3);
                    gq8Var.setPadding(0, M3, 0, am.n);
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
                if (!((mq8) this.d).I && super.onTouchEvent(motionEvent)) {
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
                    ((lf0) this.b).setImageDrawable(new z99(2131624319, am.M(130.0f), am.M(130.0f)));
                    this.c = true;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public ml3(mq8 mq8Var, Context context) {
        super(context);
        this.d = mq8Var;
        this.c = false;
        this.b = new RectF();
    }

    public ml3(bp6 bp6Var, Activity activity, boolean z) {
        super(activity);
        this.d = bp6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    public ml3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    public ml3(v7a v7aVar, Context context, boolean z) {
        super(context);
        this.d = v7aVar;
        this.c = z;
    }

    public ml3(am3 am3Var, Activity activity, boolean z) {
        super(activity);
        this.d = am3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
