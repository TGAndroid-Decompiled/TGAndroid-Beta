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
public final class p1b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final d3b d;

    public p1b(d3b d3bVar, Context context) {
        super(context);
        this.d = d3bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        d3b d3bVar = this.d;
        return (d3bVar.W2.a(3) * d3bVar.x2.getMeasuredHeight()) + (d3bVar.W2.a(2) * d3bVar.v2.getMeasuredHeight()) + (d3bVar.W2.a(1) * d3bVar.m2.getMeasuredHeight()) + (d3bVar.W2.a(0) * d3bVar.X1.getMeasuredHeight()) + d3bVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        e2b e2bVar;
        float max = Math.max(0.0f, getHeight() - a());
        d3b d3bVar = this.d;
        ye9 ye9Var = d3bVar.j1;
        int childCount = ye9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = ye9Var.getChildAt(childCount);
            ye9Var.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                if (S == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (S == 1) {
                    max = childAt.getY();
                    break;
                } else if (S == 0) {
                    max = childAt.getY() - d3bVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (d3bVar.W2.a(4) * d3bVar.K()) + max;
        Float f = d3bVar.V2;
        if (f != null && (e2bVar = d3bVar.W2) != null && e2bVar.c < 1.0f) {
            return am.U1(f.floatValue(), a, d3bVar.W2.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        d3b d3bVar = this.d;
        n1b n1bVar = d3bVar.V1;
        n1bVar.setTranslationY(b - n1bVar.getHeight());
        float l = Utilities.l(am.A1(b - n1bVar.getHeight(), 0.0f, am.M(32.0f)));
        n1bVar.setAlpha(d3bVar.W2.a(0) * l);
        n1bVar.setScaleX(am.U1(0.5f, 1.0f, l));
        n1bVar.setScaleY(am.U1(0.5f, 1.0f, l));
        z2b z2bVar = d3bVar.W1;
        z2bVar.setTranslationY(b);
        d3bVar.X1.setTranslationY(z2bVar.getRealHeight() + b);
        d3bVar.m2.setTranslationY(z2bVar.getRealHeight() + b);
        d3bVar.v2.setTranslationY(z2bVar.getRealHeight() + b);
        d3bVar.x2.setTranslationY(z2bVar.getRealHeight() + b);
        FrameLayout frameLayout = d3bVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - am.n);
        }
        am.U3(d3bVar.i2, d3bVar.j1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        d3b d3bVar = this.d;
        sz0 sz0Var = d3bVar.k1;
        FrameLayout frameLayout = d3bVar.f2;
        d3bVar.M0(canvas, this);
        canvas.save();
        float b = b();
        z2b z2bVar = d3bVar.W1;
        if (z2bVar != null && z2bVar.P) {
            f = 20.0f;
        } else {
            f = 12.0f;
        }
        float M = am.M(f);
        RectF rectF = this.a;
        rectF.set(d3bVar.s0, b, getWidth() - d3bVar.s0, getHeight() + M);
        int w0 = jwb.w0(jwb.h5, d3bVar.H0);
        Paint paint = this.b;
        paint.setColor(w0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(d3bVar.s0, getHeight() - getPaddingBottom(), getWidth() - d3bVar.s0, getHeight(), paint);
            paint.setAlpha(255);
        }
        c();
        canvas.restore();
        if (sz0Var != null && sz0Var.getVisibility() == 0 && sz0Var.getAlpha() > 0.0f) {
            if (sz0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(sz0Var.getX(), sz0Var.getY(), sz0Var.getMeasuredWidth() + sz0Var.getX(), sz0Var.getMeasuredHeight() + sz0Var.getY(), (int) (sz0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(sz0Var.getX(), sz0Var.getY(), sz0Var.getX() + sz0Var.getMeasuredWidth(), sz0Var.getY() + sz0Var.getMeasuredHeight());
            }
            canvas.translate(sz0Var.getX(), sz0Var.getY());
            sz0Var.draw(canvas);
            canvas.restore();
        }
        d3bVar.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            d3b d3bVar = this.d;
            if (d3bVar.b.isAttachedToWindow()) {
                d3bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d3b d3bVar = this.d;
        if (view == d3bVar.k1) {
            return false;
        }
        if (view != d3bVar.V1) {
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
        d3b d3bVar = this.d;
        FrameLayout frameLayout = d3bVar.h2;
        wy0 wy0Var = d3bVar.O2;
        if (wy0Var != null) {
            int finalHeight = d3bVar.W1.getFinalHeight();
            int l1 = d3bVar.l1();
            if (d3bVar.W2.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            wy0Var.H(finalHeight, l1 + i5);
        }
        d3bVar.L1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        d3b d3bVar = this.d;
        FrameLayout frameLayout = d3bVar.h2;
        int K = d3bVar.K();
        int i4 = 0;
        setPadding(0, 0, 0, K);
        z2b z2bVar = d3bVar.W1;
        z2bVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        d3bVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof xl5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(am.M(100.0f), 1073741824));
            } else if (childAt == d3bVar.j1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - K, 1073741824));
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
        wy0 wy0Var = d3bVar.O2;
        if (wy0Var != null) {
            int finalHeight = z2bVar.getFinalHeight();
            int l1 = d3bVar.l1();
            if (d3bVar.W2.d(1) && frameLayout.getVisibility() == 0) {
                i4 = frameLayout.getMeasuredHeight();
            }
            wy0Var.H(finalHeight, l1 + i4);
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - am.n);
        }
    }
}
