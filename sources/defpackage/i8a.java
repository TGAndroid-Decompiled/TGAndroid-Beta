package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class i8a extends FrameLayout {
    public final byte a;
    public Object b;
    public Object c;

    public i8a(ple pleVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                this.c = pleVar;
                super(context);
                this.b = new int[2];
                return;
            default:
                this.c = pleVar;
                this.b = new Paint();
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 5:
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Rect rect;
        switch (this.a) {
            case 0:
                if (view == ((v9a) this.c).l0 && ep5.b && ep5.f) {
                    for (int i = 0; i < ((v9a) this.c).l0.getChildCount(); i++) {
                        View childAt = ((v9a) this.c).l0.getChildAt(i);
                        if (childAt instanceof f9a) {
                            f9a f9aVar = (f9a) childAt;
                            if (f9aVar.getAnimatedScale() == 1.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            } else if (f9aVar.getAnimatedScale() > 0.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                ((Rect) this.b).set((int) (rect.centerX() - (f9aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (f9aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((f9aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((f9aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                canvas.scale(f9aVar.getAnimatedScale(), f9aVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            }
                        } else if ((childAt instanceof TextView) || (childAt instanceof a9a) || (childAt instanceof z8a) || (childAt instanceof b9a)) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        }
                    }
                    return false;
                }
                return super.drawChild(canvas, view, j);
            case 5:
                cof cofVar = (cof) this.c;
                if (view == cofVar.D0 && cofVar.J) {
                    int save = canvas.save();
                    canvas.concat(cofVar.M);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restoreToCount(save);
                    return drawChild;
                }
                return super.drawChild(canvas, view, j);
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 3:
                super.invalidate();
                k7 k7Var = ((ple) this.c).y0;
                if (k7Var != null) {
                    k7Var.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 5:
                super.onAttachedToWindow();
                getViewTreeObserver().addOnPreDrawListener((ec) this.b);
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
                getViewTreeObserver().removeOnPreDrawListener((ec) this.b);
                super.onDetachedFromWindow();
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                int intrinsicHeight = aje.c3.getIntrinsicHeight();
                aje.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                aje.c3.draw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(((ple) this.c).getThemedColor(aje.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 3:
                int[] iArr = (int[]) this.b;
                ple pleVar = (ple) this.c;
                if (!nm.D) {
                    getLocationInWindow(iArr);
                    float translationY = pleVar.x0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        pleVar.x0.setTranslationY(-i);
                        pleVar.y0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < pleVar.U) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                canvas.save();
                dif difVar = ((eif) this.c).b;
                canvas.scale(difVar.getScaleX(), difVar.getScaleY(), difVar.getPivotX() + difVar.getLeft(), difVar.getPivotY() + difVar.getTop());
                Drawable drawable = (Drawable) this.b;
                drawable.setBounds(difVar.getLeft() - nm.M(2.0f), difVar.getTop() - nm.M(2.0f), nm.M(2.0f) + difVar.getRight(), nm.M(2.0f) + difVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public i8a(eif eifVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 4;
        this.c = eifVar;
        this.b = drawable;
    }

    public i8a(cof cofVar, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = cofVar;
        this.b = new ec(this, (byte) 12);
    }

    public i8a(v9a v9aVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.c = v9aVar;
        this.b = new Rect();
    }

    public i8a(Context context) {
        super(context);
        this.a = (byte) 1;
    }
}
