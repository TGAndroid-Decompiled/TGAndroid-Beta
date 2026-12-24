package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.SessionsActivity;
public final class a01 extends TextView {
    public final byte a;
    public Object b;

    public a01(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                this.b = new l03(this, (byte) 2);
                return;
            default:
                return;
        }
    }

    public final void a(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final void b(int i) {
        FragmentContextView fragmentContextView = (FragmentContextView) this.b;
        if (fragmentContextView.Q != i) {
            qy4 qy4Var = fragmentContextView.d;
            qy4Var.setPadding(qy4Var.getPaddingLeft(), fragmentContextView.d.getPaddingTop(), (fragmentContextView.d.getPaddingRight() - fragmentContextView.Q) + i, fragmentContextView.d.getPaddingBottom());
            fragmentContextView.Q = i;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.draw(canvas);
                int M = cn.M(1.0f);
                RectF rectF = cn.P;
                float f = M;
                rectF.set(f, f, getWidth() - M, getHeight() - M);
                ((FragmentContextView) this.b).R.a(cn.M(16.0f), canvas, rectF, this);
                return;
            case 6:
                super.draw(canvas);
                vta vtaVar = (vta) this.b;
                jh1 jh1Var = vtaVar.c;
                if (jh1Var.g <= 1.0f) {
                    SessionsActivity sessionsActivity = vtaVar.f;
                    if (sessionsActivity.Z && sessionsActivity.a0) {
                        RectF rectF2 = cn.P;
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                        jh1Var.f = getMeasuredWidth();
                        jh1Var.a(cn.M(8.0f), canvas, rectF2, null);
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 5:
                super.onAttachedToWindow();
                j38.e().b((l03) this.b, 269);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 5:
                super.onDetachedFromWindow();
                j38.e().n((l03) this.b, 269);
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                jh1 jh1Var = (jh1) this.b;
                if (jh1Var == null) {
                    jh1Var = new jh1();
                    this.b = jh1Var;
                    jh1Var.k = false;
                    jh1Var.m = 2.0f;
                }
                jh1Var.f = getMeasuredWidth();
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((jh1) this.b).a(cn.M(22.0f), canvas, rectF, null);
                invalidate();
                return;
            case 7:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(getCurrentTextColor());
                RectF rectF2 = cn.P;
                rectF2.set(cn.M(1.0f), cn.M(1.0f), getMeasuredWidth() - cn.M(1.0f), getMeasuredHeight() - cn.M(1.0f));
                canvas.drawRoundRect(rectF2, cn.M(4.0f), cn.M(4.0f), paint);
                return;
            case 10:
                ved vedVar = (ved) this.b;
                float f = vedVar.l0.f(false, vedVar.j0);
                TextPaint paint2 = getPaint();
                Objects.requireNonNull(paint2);
                vedVar.c(f, new if1(paint2, (byte) 3), new a9d(this, canvas, (byte) 14));
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                if (z) {
                    ((r7d) this.b).y();
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                i01 i01Var = (i01) this.b;
                if (i01Var.T) {
                    int measuredHeight = getMeasuredHeight();
                    ViewGroup viewGroup = i01Var.Q;
                    if (viewGroup != null) {
                        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).topMargin = measuredHeight;
                        return;
                    } else if (i01Var.b != null) {
                        for (int i3 = 1; i3 < i01Var.b.getChildCount(); i3++) {
                            View childAt = i01Var.b.getChildAt(i3);
                            if (childAt instanceof c01) {
                                ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin = measuredHeight;
                                measuredHeight = cn.M(48.0f) + measuredHeight;
                            }
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 3:
                super.onMeasure(i, i2);
                b(getMeasuredWidth());
                return;
            case 8:
                super.onMeasure(i, i2);
                if (xo6.a0) {
                    ((soc) this.b).b.setPivotX(getMeasuredWidth());
                    return;
                }
                return;
            case 11:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round(getMeasuredHeight() * ((thd) this.b).b0));
                return;
            case 12:
                super.onMeasure(i, i2);
                ((ild) this.b).c.setPivotY(getMeasuredHeight() / 2.0f);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onSizeChanged(i, i2, i3, i4);
                ((FragmentContextView) this.b).R.f = getWidth();
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 4:
                if (Math.abs(((ym5) this.b).R.getAlpha() - 1.0f) > 0.001f) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        switch (this.a) {
            case 2:
                super.setText(charSequence, bufferType);
                ((a52) this.b).E(true);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                super.setVisibility(i);
                if (i != 0) {
                    b(0);
                    ((FragmentContextView) this.b).Q = 0;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public a01(Activity activity, Paint paint) {
        super(activity);
        this.a = (byte) 7;
        this.b = paint;
    }

    public a01(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
