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
public final class daa extends FrameLayout {
    public final byte a;
    public Object b;
    public Object c;

    public daa(ooe ooeVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                this.c = ooeVar;
                super(context);
                this.b = new int[2];
                return;
            default:
                this.c = ooeVar;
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
                if (view == ((qba) this.c).l0 && gp5.b && gp5.f) {
                    for (int i = 0; i < ((qba) this.c).l0.getChildCount(); i++) {
                        View childAt = ((qba) this.c).l0.getChildAt(i);
                        if (childAt instanceof aba) {
                            aba abaVar = (aba) childAt;
                            if (abaVar.getAnimatedScale() == 1.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            } else if (abaVar.getAnimatedScale() > 0.0f) {
                                ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                                ((Rect) this.b).set((int) (rect.centerX() - (abaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (abaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((abaVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((abaVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                                canvas.save();
                                canvas.clipRect((Rect) this.b);
                                canvas.scale(abaVar.getAnimatedScale(), abaVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                                super.drawChild(canvas, view, j);
                                canvas.restore();
                            }
                        } else if ((childAt instanceof TextView) || (childAt instanceof vaa) || (childAt instanceof uaa) || (childAt instanceof waa)) {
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
                wrf wrfVar = (wrf) this.c;
                if (view == wrfVar.D0 && wrfVar.J) {
                    int save = canvas.save();
                    canvas.concat(wrfVar.M);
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
                k7 k7Var = ((ooe) this.c).y0;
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
                int intrinsicHeight = yle.c3.getIntrinsicHeight();
                yle.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                yle.c3.draw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(((ooe) this.c).getThemedColor(yle.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                return;
            case 3:
                int[] iArr = (int[]) this.b;
                ooe ooeVar = (ooe) this.c;
                if (!nm.D) {
                    getLocationInWindow(iArr);
                    float translationY = ooeVar.x0.getTranslationY();
                    int i = iArr[1];
                    if (translationY != i) {
                        ooeVar.x0.setTranslationY(-i);
                        ooeVar.y0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < ooeVar.U) {
                        invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                canvas.save();
                zlf zlfVar = ((amf) this.c).b;
                canvas.scale(zlfVar.getScaleX(), zlfVar.getScaleY(), zlfVar.getPivotX() + zlfVar.getLeft(), zlfVar.getPivotY() + zlfVar.getTop());
                Drawable drawable = (Drawable) this.b;
                drawable.setBounds(zlfVar.getLeft() - nm.M(2.0f), zlfVar.getTop() - nm.M(2.0f), nm.M(2.0f) + zlfVar.getRight(), nm.M(2.0f) + zlfVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    public daa(amf amfVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 4;
        this.c = amfVar;
        this.b = drawable;
    }

    public daa(wrf wrfVar, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = wrfVar;
        this.b = new ec(this, (byte) 13);
    }

    public daa(qba qbaVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.c = qbaVar;
        this.b = new Rect();
    }

    public daa(Context context) {
        super(context);
        this.a = (byte) 1;
    }
}
