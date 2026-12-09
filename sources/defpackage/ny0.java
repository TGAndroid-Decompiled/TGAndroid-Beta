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
public final class ny0 extends TextView {
    public final byte a;
    public Object b;

    public ny0(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                this.b = new ux2(this, (byte) 2);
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
        if (fragmentContextView.N != i) {
            ct4 ct4Var = fragmentContextView.d;
            ct4Var.setPadding(ct4Var.getPaddingLeft(), fragmentContextView.d.getPaddingTop(), (fragmentContextView.d.getPaddingRight() - fragmentContextView.N) + i, fragmentContextView.d.getPaddingBottom());
            fragmentContextView.N = i;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.draw(canvas);
                int M = bm.M(1.0f);
                RectF rectF = bm.P;
                float f = M;
                rectF.set(f, f, getWidth() - M, getHeight() - M);
                ((FragmentContextView) this.b).O.a(bm.M(16.0f), canvas, rectF, this);
                return;
            case 6:
                super.draw(canvas);
                yia yiaVar = (yia) this.b;
                qf1 qf1Var = yiaVar.c;
                if (qf1Var.g <= 1.0f) {
                    SessionsActivity sessionsActivity = yiaVar.f;
                    if (sessionsActivity.W && sessionsActivity.X) {
                        RectF rectF2 = bm.P;
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                        qf1Var.f = getMeasuredWidth();
                        qf1Var.a(bm.M(8.0f), canvas, rectF2, null);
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
                dv7.e().b((ux2) this.b, 265);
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
                dv7.e().n((ux2) this.b, 265);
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
                qf1 qf1Var = (qf1) this.b;
                if (qf1Var == null) {
                    qf1Var = new qf1();
                    this.b = qf1Var;
                    qf1Var.k = false;
                    qf1Var.m = 2.0f;
                }
                qf1Var.f = getMeasuredWidth();
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((qf1) this.b).a(bm.M(22.0f), canvas, rectF, null);
                invalidate();
                return;
            case 7:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(getCurrentTextColor());
                RectF rectF2 = bm.P;
                rectF2.set(bm.M(1.0f), bm.M(1.0f), getMeasuredWidth() - bm.M(1.0f), getMeasuredHeight() - bm.M(1.0f));
                canvas.drawRoundRect(rectF2, bm.M(4.0f), bm.M(4.0f), paint);
                return;
            case 10:
                b0d b0dVar = (b0d) this.b;
                float e = b0dVar.h0.e(false, b0dVar.f0);
                TextPaint paint2 = getPaint();
                Objects.requireNonNull(paint2);
                b0dVar.c(e, new od1(paint2, (byte) 2), new gwc(this, canvas, (byte) 11));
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
                    ((etc) this.b).y();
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
                vy0 vy0Var = (vy0) this.b;
                if (vy0Var.Q) {
                    int measuredHeight = getMeasuredHeight();
                    ViewGroup viewGroup = vy0Var.N;
                    if (viewGroup != null) {
                        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).topMargin = measuredHeight;
                        return;
                    } else if (vy0Var.b != null) {
                        for (int i3 = 1; i3 < vy0Var.b.getChildCount(); i3++) {
                            View childAt = vy0Var.b.getChildAt(i3);
                            if (childAt instanceof py0) {
                                ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin = measuredHeight;
                                measuredHeight = bm.M(48.0f) + measuredHeight;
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
                if (kh6.a0) {
                    ((acc) this.b).b.setPivotX(getMeasuredWidth());
                    return;
                }
                return;
            case 11:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round(getMeasuredHeight() * ((a3d) this.b).Y));
                return;
            case 12:
                super.onMeasure(i, i2);
                ((o6d) this.b).c.setPivotY(getMeasuredHeight() / 2.0f);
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
                ((FragmentContextView) this.b).O.f = getWidth();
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
                if (Math.abs(((yf5) this.b).O.getAlpha() - 1.0f) > 0.001f) {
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
                ((f32) this.b).F(true);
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
                    ((FragmentContextView) this.b).N = 0;
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }

    public ny0(Activity activity, Paint paint) {
        super(activity);
        this.a = (byte) 7;
        this.b = paint;
    }

    public ny0(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
