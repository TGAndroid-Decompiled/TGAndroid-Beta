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
public final class dy0 extends TextView {
    public final byte a;
    public Object b;

    public dy0(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                this.b = new kx2(this, (byte) 2);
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
            us4 us4Var = fragmentContextView.d;
            us4Var.setPadding(us4Var.getPaddingLeft(), fragmentContextView.d.getPaddingTop(), (fragmentContextView.d.getPaddingRight() - fragmentContextView.N) + i, fragmentContextView.d.getPaddingBottom());
            fragmentContextView.N = i;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.draw(canvas);
                int M = pl.M(1.0f);
                RectF rectF = pl.P;
                float f = M;
                rectF.set(f, f, getWidth() - M, getHeight() - M);
                ((FragmentContextView) this.b).O.a(pl.M(16.0f), canvas, rectF, this);
                return;
            case 6:
                super.draw(canvas);
                sha shaVar = (sha) this.b;
                gf1 gf1Var = shaVar.c;
                if (gf1Var.g <= 1.0f) {
                    SessionsActivity sessionsActivity = shaVar.f;
                    if (sessionsActivity.W && sessionsActivity.X) {
                        RectF rectF2 = pl.P;
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                        gf1Var.f = getMeasuredWidth();
                        gf1Var.a(pl.M(8.0f), canvas, rectF2, null);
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
                rt7.e().b((kx2) this.b, 265);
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
                rt7.e().n((kx2) this.b, 265);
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
                gf1 gf1Var = (gf1) this.b;
                if (gf1Var == null) {
                    gf1Var = new gf1();
                    this.b = gf1Var;
                    gf1Var.k = false;
                    gf1Var.m = 2.0f;
                }
                gf1Var.f = getMeasuredWidth();
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((gf1) this.b).a(pl.M(22.0f), canvas, rectF, null);
                invalidate();
                return;
            case 7:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(getCurrentTextColor());
                RectF rectF2 = pl.P;
                rectF2.set(pl.M(1.0f), pl.M(1.0f), getMeasuredWidth() - pl.M(1.0f), getMeasuredHeight() - pl.M(1.0f));
                canvas.drawRoundRect(rectF2, pl.M(4.0f), pl.M(4.0f), paint);
                return;
            case 10:
                czc czcVar = (czc) this.b;
                float e = czcVar.h0.e(false, czcVar.f0);
                TextPaint paint2 = getPaint();
                Objects.requireNonNull(paint2);
                czcVar.c(e, new ed1(paint2, (byte) 2), new ixc(this, canvas, (byte) 1));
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
                    ((esc) this.b).y();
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
                ly0 ly0Var = (ly0) this.b;
                if (ly0Var.Q) {
                    int measuredHeight = getMeasuredHeight();
                    ViewGroup viewGroup = ly0Var.N;
                    if (viewGroup != null) {
                        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).topMargin = measuredHeight;
                        return;
                    } else if (ly0Var.b != null) {
                        for (int i3 = 1; i3 < ly0Var.b.getChildCount(); i3++) {
                            View childAt = ly0Var.b.getChildAt(i3);
                            if (childAt instanceof fy0) {
                                ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin = measuredHeight;
                                measuredHeight = pl.M(48.0f) + measuredHeight;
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
                if (ag6.a0) {
                    ((abc) this.b).b.setPivotX(getMeasuredWidth());
                    return;
                }
                return;
            case 11:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round(getMeasuredHeight() * ((x1d) this.b).Y));
                return;
            case 12:
                super.onMeasure(i, i2);
                ((o5d) this.b).c.setPivotY(getMeasuredHeight() / 2.0f);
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
                if (Math.abs(((ne5) this.b).O.getAlpha() - 1.0f) > 0.001f) {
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
                ((w22) this.b).E(true);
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

    public dy0(Activity activity, Paint paint) {
        super(activity);
        this.a = (byte) 7;
        this.b = paint;
    }

    public dy0(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
