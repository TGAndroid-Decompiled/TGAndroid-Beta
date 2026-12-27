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
public final class lp3 extends FrameLayout {
    public final byte a = 2;
    public Object b;
    public boolean c;
    public final Object d;

    public lp3(Context context) {
        super(context);
        LinearLayout j = de9.j(context, 1);
        addView(j, tzg.e(-2, -2, 17));
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        j.addView(vg0Var, tzg.r(130, 130, 1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setText(qo6.M0(2131748461, null));
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        j.addView(textView, tzg.t(-2, -2, 1, 0, 8, 0, 0));
        z71 z71Var = new z71(null, context, true);
        this.d = z71Var;
        z71Var.i(qo6.M0(2131748460, null), false, true);
        j.addView(z71Var, tzg.t((int) ((z71Var.d.e() + an.M(24.0f)) / an.p), 38, 1, 0, 18, 0, 0));
        z71Var.setOnClickListener(new o30((byte) 1));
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
                    paint.setStrokeWidth(an.M(1.33f));
                    paint.setColor(((zp3) obj).getThemedColor(ord.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, an.M(16.0f), paint);
                }
                super.dispatchDraw(canvas);
                return;
            case 3:
                Paint paint2 = (Paint) this.b;
                if (this.c) {
                    paint2.setStyle(Paint.Style.STROKE);
                    paint2.setStrokeWidth(an.M(1.33f));
                    paint2.setColor(((lw6) obj).getThemedColor(ord.xi));
                    canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, an.M(16.0f), paint2);
                }
                super.dispatchDraw(canvas);
                return;
            case 5:
                hia hiaVar = (hia) obj;
                if (!this.c && hiaVar.r > 0.0f) {
                    if (((Paint) this.b) == null) {
                        Paint paint3 = new Paint();
                        this.b = paint3;
                        paint3.setShader(new LinearGradient(0.0f, 0.0f, an.M(18.0f), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                        ((Paint) this.b).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                    super.dispatchDraw(canvas);
                    ((Paint) this.b).setAlpha((int) (hiaVar.r * 255.0f));
                    canvas.drawRect(0.0f, 0.0f, an.M(18.0f), getMeasuredHeight(), (Paint) this.b);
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
                        rg6 rg6Var = limitPreviewView.i0;
                        canvas.drawRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), ((fr0) ((tg0) rg6Var).b).D0(getX() + ((ViewGroup) getParent()).getX(), getY() + ((ViewGroup) getParent()).getY()));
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
                int M = an.M(13.0f);
                sz8 sz8Var = (sz8) this.d;
                Drawable drawable = sz8Var.m1;
                int i2 = (sz8Var.x1 - sz8Var.u0) - M;
                if (sz8Var.C0 == 1) {
                    i2 = (int) (sz8Var.k1.getTranslationY() + i2);
                }
                int M2 = an.M(20.0f) + i2;
                int M3 = an.M(15.0f) + getMeasuredHeight();
                int i3 = sz8Var.u0;
                int i4 = M3 + i3;
                if (i3 + i2 < a.getCurrentActionBarHeight()) {
                    float M4 = an.M(4.0f) + M;
                    float min = Math.min(1.0f, ((a.getCurrentActionBarHeight() - i2) - sz8Var.u0) / M4);
                    int currentActionBarHeight = (int) ((a.getCurrentActionBarHeight() - M4) * min);
                    i2 -= currentActionBarHeight;
                    M2 -= currentActionBarHeight;
                    i4 += currentActionBarHeight;
                    f = 1.0f - min;
                } else {
                    f = 1.0f;
                }
                int i5 = an.m;
                int i6 = M2 + i5;
                drawable.setBounds(0, i2 + i5, getMeasuredWidth(), i4);
                drawable.draw(canvas);
                if (f != 1.0f) {
                    ord.q0.setColor(ord.v0(null, ord.b5, false));
                    rectF.set(sz8Var.v0, sz8Var.u0 + i, getMeasuredWidth() - sz8Var.v0, an.M(24.0f) + sz8Var.u0 + i);
                    canvas.drawRoundRect(rectF, an.M(12.0f) * f, an.M(12.0f) * f, ord.q0);
                }
                if (f != 0.0f) {
                    int M5 = an.M(36.0f);
                    rectF.set((getMeasuredWidth() - M5) / 2, i6, (getMeasuredWidth() + M5) / 2, an.M(4.0f) + i6);
                    int v0 = ord.v0(null, ord.rj, false);
                    int alpha = Color.alpha(v0);
                    ord.q0.setColor(v0);
                    ord.q0.setAlpha((int) (alpha * 1.0f * f));
                    canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), ord.q0);
                }
                int v02 = ord.v0(null, ord.b5, false);
                ord.q0.setColor(Color.argb((int) (sz8Var.o1.getAlpha() * 255.0f), Color.red(v02), Color.green(v02), Color.blue(v02)));
                canvas.drawRect(sz8Var.v0, 0.0f, getMeasuredWidth() - sz8Var.v0, an.m, ord.q0);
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
                sz8 sz8Var = (sz8) this.d;
                if (motionEvent.getAction() == 0 && sz8Var.x1 != 0) {
                    if (motionEvent.getY() < an.M(12.0f) + sz8Var.x1 && sz8Var.o1.getAlpha() == 0.0f) {
                        sz8Var.dismiss();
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
                ((sz8) this.d).C0();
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
                sz8 sz8Var = (sz8) this.d;
                zn znVar = sz8Var.w1;
                nz8 nz8Var = sz8Var.l1;
                lz8 lz8Var = sz8Var.k1;
                if (!sz8Var.Y) {
                    this.c = true;
                    int i4 = sz8Var.v0;
                    setPadding(i4, an.m, i4, 0);
                    this.c = false;
                }
                int paddingTop = size - getPaddingTop();
                ((FrameLayout.LayoutParams) lz8Var.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                ((FrameLayout.LayoutParams) sz8Var.n1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
                int M2 = an.M(15.0f) + sz8Var.u0 + an.m;
                int R = nz8Var.R();
                for (int i5 = 0; i5 < R; i5++) {
                    if (i5 == 0) {
                        znVar.measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i - (sz8Var.v0 << 1)), 1073741824), i2);
                        M = znVar.getMeasuredHeight();
                    } else {
                        M = ((nz8Var.M(i5) - 1) * an.M(50.0f)) + an.M(32.0f);
                    }
                    M2 = M + M2;
                }
                if (M2 < paddingTop) {
                    i3 = paddingTop - M2;
                } else {
                    i3 = paddingTop - ((paddingTop / 5) * 3);
                }
                int M3 = an.M(8.0f) + i3;
                if (lz8Var.getPaddingTop() != M3) {
                    this.c = true;
                    lz8Var.setPinnedSectionOffsetY(-M3);
                    lz8Var.setPadding(0, M3, 0, an.n);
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
                if (!((sz8) this.d).L && super.onTouchEvent(motionEvent)) {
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
                    ((vg0) this.b).setImageDrawable(new qj9(2131624333, an.M(130.0f), an.M(130.0f)));
                    this.c = true;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public lp3(sz8 sz8Var, Context context) {
        super(context);
        this.d = sz8Var;
        this.c = false;
        this.b = new RectF();
    }

    public lp3(lw6 lw6Var, Activity activity, boolean z) {
        super(activity);
        this.d = lw6Var;
        this.c = z;
        this.b = new Paint(1);
    }

    public lp3(LimitPreviewView limitPreviewView, Context context, boolean z) {
        super(context);
        this.d = limitPreviewView;
        Paint paint = new Paint();
        this.b = paint;
        setLayerType(2, null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c = z;
    }

    public lp3(hia hiaVar, Context context, boolean z) {
        super(context);
        this.d = hiaVar;
        this.c = z;
    }

    public lp3(zp3 zp3Var, Activity activity, boolean z) {
        super(activity);
        this.d = zp3Var;
        this.c = z;
        this.b = new Paint(1);
    }
}
