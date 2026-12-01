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
public final class qx0 extends TextView {
    public final byte a;
    public Object b;

    public qx0(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                this.b = new rw2(this, (byte) 2);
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
            sr4 sr4Var = fragmentContextView.d;
            sr4Var.setPadding(sr4Var.getPaddingLeft(), fragmentContextView.d.getPaddingTop(), (fragmentContextView.d.getPaddingRight() - fragmentContextView.N) + i, fragmentContextView.d.getPaddingBottom());
            fragmentContextView.N = i;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.draw(canvas);
                int M = gl.M(1.0f);
                RectF rectF = gl.P;
                float f = M;
                rectF.set(f, f, getWidth() - M, getHeight() - M);
                ((FragmentContextView) this.b).O.a(gl.M(16.0f), canvas, rectF, this);
                return;
            case 6:
                super.draw(canvas);
                vfa vfaVar = (vfa) this.b;
                te1 te1Var = vfaVar.c;
                if (te1Var.g <= 1.0f) {
                    SessionsActivity sessionsActivity = vfaVar.f;
                    if (sessionsActivity.W && sessionsActivity.X) {
                        RectF rectF2 = gl.P;
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                        te1Var.f = getMeasuredWidth();
                        te1Var.a(gl.M(8.0f), canvas, rectF2, null);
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
                nr7.e().b((rw2) this.b, 263);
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
                nr7.e().n((rw2) this.b, 263);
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
                te1 te1Var = (te1) this.b;
                if (te1Var == null) {
                    te1Var = new te1();
                    this.b = te1Var;
                    te1Var.k = false;
                    te1Var.m = 2.0f;
                }
                te1Var.f = getMeasuredWidth();
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((te1) this.b).a(gl.M(22.0f), canvas, rectF, null);
                invalidate();
                return;
            case 7:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(getCurrentTextColor());
                RectF rectF2 = gl.P;
                rectF2.set(gl.M(1.0f), gl.M(1.0f), getMeasuredWidth() - gl.M(1.0f), getMeasuredHeight() - gl.M(1.0f));
                canvas.drawRoundRect(rectF2, gl.M(4.0f), gl.M(4.0f), paint);
                return;
            case 10:
                owc owcVar = (owc) this.b;
                float e = owcVar.h0.e(false, owcVar.f0);
                TextPaint paint2 = getPaint();
                Objects.requireNonNull(paint2);
                owcVar.c(e, new rc1(paint2, (byte) 2), new roc(this, canvas, (byte) 19));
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
                    ((spc) this.b).y();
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
                yx0 yx0Var = (yx0) this.b;
                if (yx0Var.Q) {
                    int measuredHeight = getMeasuredHeight();
                    ViewGroup viewGroup = yx0Var.N;
                    if (viewGroup != null) {
                        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).topMargin = measuredHeight;
                        return;
                    } else if (yx0Var.b != null) {
                        for (int i3 = 1; i3 < yx0Var.b.getChildCount(); i3++) {
                            View childAt = yx0Var.b.getChildAt(i3);
                            if (childAt instanceof sx0) {
                                ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin = measuredHeight;
                                measuredHeight = gl.M(48.0f) + measuredHeight;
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
                if (ve6.a0) {
                    ((r8c) this.b).b.setPivotX(getMeasuredWidth());
                    return;
                }
                return;
            case 11:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round(getMeasuredHeight() * ((nzc) this.b).Y));
                return;
            case 12:
                super.onMeasure(i, i2);
                ((z2d) this.b).c.setPivotY(getMeasuredHeight() / 2.0f);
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
                if (Math.abs(((ld5) this.b).O.getAlpha() - 1.0f) > 0.001f) {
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
                ((j22) this.b).F(true);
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

    public qx0(Activity activity, Paint paint) {
        super(activity);
        this.a = (byte) 7;
        this.b = paint;
    }

    public qx0(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
