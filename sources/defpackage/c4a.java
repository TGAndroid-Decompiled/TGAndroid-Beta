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
public final class c4a extends FrameLayout {
    public final byte a;
    public Object b;
    public Object c;

    public c4a(kxe kxeVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                this.c = kxeVar;
                super(context);
                this.b = new int[2];
                return;
            default:
                this.c = kxeVar;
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
                if (view == ((q5a) this.c).l0 && cm5.b && cm5.f) {
                    for (int i = 0; i < ((q5a) this.c).l0.getChildCount(); i++) {
                        View childAt = ((q5a) this.c).l0.getChildAt(i);
                        if (childAt instanceof z4a) {
                            z4a z4aVar = (z4a) childAt;
                            if (z4aVar.getAnimatedScale() == 1.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            } else if (z4aVar.getAnimatedScale() > 0.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                ((Rect) this.b).set((int) (rect.centerX() - (z4aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (z4aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((z4aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((z4aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                canvas.scale(z4aVar.getAnimatedScale(), z4aVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            }
                        } else if ((childAt instanceof TextView) || (childAt instanceof u4a) || (childAt instanceof t4a) || (childAt instanceof v4a)) {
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
                wzf wzfVar = (wzf) this.c;
                if (view == wzfVar.D0 && wzfVar.J) {
                    int save = canvas.save();
                    canvas.concat(wzfVar.M);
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
                m7 m7Var = ((kxe) this.c).y0;
                if (m7Var != null) {
                    m7Var.invalidate();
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
                getViewTreeObserver().addOnPreDrawListener((gc) this.b);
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
                getViewTreeObserver().removeOnPreDrawListener((gc) this.b);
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
                int intrinsicHeight = ave.c3.getIntrinsicHeight();
                ave.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                ave.c3.draw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(((kxe) this.c).getThemedColor(ave.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 3:
                int[] iArr = (int[]) this.b;
                kxe kxeVar = (kxe) this.c;
                if (!pm.D) {
                    getLocationInWindow(iArr);
                    float translationY = kxeVar.x0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        kxeVar.x0.setTranslationY(-i);
                        kxeVar.y0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < kxeVar.U) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                canvas.save();
                cuf cufVar = ((duf) this.c).b;
                canvas.scale(cufVar.getScaleX(), cufVar.getScaleY(), cufVar.getPivotX() + cufVar.getLeft(), cufVar.getPivotY() + cufVar.getTop());
                Drawable drawable = (Drawable) this.b;
                drawable.setBounds(cufVar.getLeft() - pm.M(2.0f), cufVar.getTop() - pm.M(2.0f), pm.M(2.0f) + cufVar.getRight(), pm.M(2.0f) + cufVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public c4a(duf dufVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 4;
        this.c = dufVar;
        this.b = drawable;
    }

    public c4a(wzf wzfVar, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = wzfVar;
        this.b = new gc(this, (byte) 13);
    }

    public c4a(q5a q5aVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.c = q5aVar;
        this.b = new Rect();
    }

    public c4a(Context context) {
        super(context);
        this.a = (byte) 1;
    }
}
