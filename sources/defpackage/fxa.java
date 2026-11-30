package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class fxa extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final sya d;

    public fxa(sya syaVar, Context context) {
        super(context);
        this.d = syaVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        sya syaVar = this.d;
        return (syaVar.W2.a(3) * syaVar.y2.getMeasuredHeight()) + (syaVar.W2.a(2) * syaVar.w2.getMeasuredHeight()) + (syaVar.W2.a(1) * syaVar.n2.getMeasuredHeight()) + (syaVar.W2.a(0) * syaVar.b2.getMeasuredHeight()) + syaVar.a2.getRealHeight() + 0.0f;
    }

    public final float b() {
        uxa uxaVar;
        float max = Math.max(0.0f, getHeight() - a());
        sya syaVar = this.d;
        ra9 ra9Var = syaVar.n1;
        int childCount = ra9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = ra9Var.getChildAt(childCount);
            ra9Var.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                if (S == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (S == 1) {
                    max = childAt.getY();
                    break;
                } else if (S == 0) {
                    max = childAt.getY() - syaVar.a2.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (syaVar.W2.a(4) * syaVar.O()) + max;
        Float f = syaVar.V2;
        if (f != null && (uxaVar = syaVar.W2) != null && uxaVar.c < 1.0f) {
            return hl.S1(f.floatValue(), a, syaVar.W2.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        sya syaVar = this.d;
        dxa dxaVar = syaVar.Z1;
        dxaVar.setTranslationY(b - dxaVar.getHeight());
        float l = Utilities.l(hl.y1(b - dxaVar.getHeight(), 0.0f, hl.M(32.0f)));
        dxaVar.setAlpha(syaVar.W2.a(0) * l);
        dxaVar.setScaleX(hl.S1(0.5f, 1.0f, l));
        dxaVar.setScaleY(hl.S1(0.5f, 1.0f, l));
        oya oyaVar = syaVar.a2;
        oyaVar.setTranslationY(b);
        syaVar.b2.setTranslationY(oyaVar.getRealHeight() + b);
        syaVar.n2.setTranslationY(oyaVar.getRealHeight() + b);
        syaVar.w2.setTranslationY(oyaVar.getRealHeight() + b);
        syaVar.y2.setTranslationY(oyaVar.getRealHeight() + b);
        FrameLayout frameLayout = syaVar.F;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - hl.n);
        }
        hl.S3(syaVar.j2, syaVar.n1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        sya syaVar = this.d;
        ky0 ky0Var = syaVar.o1;
        FrameLayout frameLayout = syaVar.g2;
        syaVar.S0(canvas, this);
        canvas.save();
        float b = b();
        float M = hl.M(12.0f);
        RectF rectF = this.a;
        rectF.set(syaVar.u0, b, getWidth() - syaVar.u0, getHeight() + M);
        int v0 = xrb.v0(xrb.h5, syaVar.J0);
        Paint paint = this.b;
        paint.setColor(v0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(syaVar.u0, getHeight() - getPaddingBottom(), getWidth() - syaVar.u0, getHeight(), paint);
            paint.setAlpha(255);
        }
        c();
        canvas.restore();
        if (ky0Var != null && ky0Var.getVisibility() == 0 && ky0Var.getAlpha() > 0.0f) {
            if (ky0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(ky0Var.getX(), ky0Var.getY(), ky0Var.getMeasuredWidth() + ky0Var.getX(), ky0Var.getMeasuredHeight() + ky0Var.getY(), (int) (ky0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(ky0Var.getX(), ky0Var.getY(), ky0Var.getX() + ky0Var.getMeasuredWidth(), ky0Var.getY() + ky0Var.getMeasuredHeight());
            }
            canvas.translate(ky0Var.getX(), ky0Var.getY());
            ky0Var.draw(canvas);
            canvas.restore();
        }
        syaVar.R0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            sya syaVar = this.d;
            if (syaVar.b.isAttachedToWindow()) {
                syaVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        sya syaVar = this.d;
        if (view == syaVar.o1) {
            return false;
        }
        if (view != syaVar.Z1) {
            canvas.save();
            canvas.clipPath(this.c);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        sya syaVar = this.d;
        FrameLayout frameLayout = syaVar.i2;
        ox0 ox0Var = syaVar.O2;
        if (ox0Var != null) {
            int finalHeight = syaVar.a2.getFinalHeight();
            int q1 = syaVar.q1();
            if (syaVar.W2.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            ox0Var.H(finalHeight, q1 + i5);
        }
        syaVar.P1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        sya syaVar = this.d;
        FrameLayout frameLayout = syaVar.i2;
        int O = syaVar.O();
        int i4 = 0;
        setPadding(0, 0, 0, O);
        oya oyaVar = syaVar.a2;
        oyaVar.N.setPadding(0, 0, 0, O);
        int size = View.MeasureSpec.getSize(i2);
        syaVar.q1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof ni5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(hl.M(100.0f), 1073741824));
            } else if (childAt == syaVar.n1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - O, 1073741824));
            } else {
                if (childAt.getLayoutParams() != null && childAt.getLayoutParams().height == -1) {
                    i3 = size;
                } else {
                    i3 = 9999;
                }
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE));
            }
        }
        setMeasuredDimension(size2, size);
        ox0 ox0Var = syaVar.O2;
        if (ox0Var != null) {
            int finalHeight = oyaVar.getFinalHeight();
            int q1 = syaVar.q1();
            if (syaVar.W2.d(1) && frameLayout.getVisibility() == 0) {
                i4 = frameLayout.getMeasuredHeight();
            }
            ox0Var.H(finalHeight, q1 + i4);
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.F;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - hl.n);
        }
    }
}
