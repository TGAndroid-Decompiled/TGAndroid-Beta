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
public final class g3b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final v4b d;

    public g3b(v4b v4bVar, Context context) {
        super(context);
        this.d = v4bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        v4b v4bVar = this.d;
        return (v4bVar.W2.a(3) * v4bVar.x2.getMeasuredHeight()) + (v4bVar.W2.a(2) * v4bVar.v2.getMeasuredHeight()) + (v4bVar.W2.a(1) * v4bVar.m2.getMeasuredHeight()) + (v4bVar.W2.a(0) * v4bVar.X1.getMeasuredHeight()) + v4bVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        w3b w3bVar;
        float max = Math.max(0.0f, getHeight() - a());
        v4b v4bVar = this.d;
        gg9 gg9Var = v4bVar.j1;
        int childCount = gg9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = gg9Var.getChildAt(childCount);
            gg9Var.getClass();
            int T = RecyclerView.T(childAt);
            if (T >= 0) {
                if (T == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (T == 1) {
                    max = childAt.getY();
                    break;
                } else if (T == 0) {
                    max = childAt.getY() - v4bVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (v4bVar.W2.a(4) * v4bVar.K()) + max;
        Float f = v4bVar.V2;
        if (f != null && (w3bVar = v4bVar.W2) != null && w3bVar.c < 1.0f) {
            return bm.U1(f.floatValue(), a, v4bVar.W2.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        v4b v4bVar = this.d;
        e3b e3bVar = v4bVar.V1;
        e3bVar.setTranslationY(b - e3bVar.getHeight());
        float l = Utilities.l(bm.A1(b - e3bVar.getHeight(), 0.0f, bm.M(32.0f)));
        e3bVar.setAlpha(v4bVar.W2.a(0) * l);
        e3bVar.setScaleX(bm.U1(0.5f, 1.0f, l));
        e3bVar.setScaleY(bm.U1(0.5f, 1.0f, l));
        r4b r4bVar = v4bVar.W1;
        r4bVar.setTranslationY(b);
        v4bVar.X1.setTranslationY(r4bVar.getRealHeight() + b);
        v4bVar.m2.setTranslationY(r4bVar.getRealHeight() + b);
        v4bVar.v2.setTranslationY(r4bVar.getRealHeight() + b);
        v4bVar.x2.setTranslationY(r4bVar.getRealHeight() + b);
        FrameLayout frameLayout = v4bVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - bm.n);
        }
        bm.U3(v4bVar.i2, v4bVar.j1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        v4b v4bVar = this.d;
        sz0 sz0Var = v4bVar.k1;
        FrameLayout frameLayout = v4bVar.f2;
        v4bVar.M0(canvas, this);
        canvas.save();
        float b = b();
        r4b r4bVar = v4bVar.W1;
        if (r4bVar != null && r4bVar.P) {
            f = 20.0f;
        } else {
            f = 12.0f;
        }
        float M = bm.M(f);
        RectF rectF = this.a;
        rectF.set(v4bVar.s0, b, getWidth() - v4bVar.s0, getHeight() + M);
        int u0 = gyb.u0(gyb.b5, v4bVar.H0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(v4bVar.s0, getHeight() - getPaddingBottom(), getWidth() - v4bVar.s0, getHeight(), paint);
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
        v4bVar.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            v4b v4bVar = this.d;
            if (v4bVar.b.isAttachedToWindow()) {
                v4bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        v4b v4bVar = this.d;
        if (view == v4bVar.k1) {
            return false;
        }
        if (view != v4bVar.V1) {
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
        v4b v4bVar = this.d;
        FrameLayout frameLayout = v4bVar.h2;
        wy0 wy0Var = v4bVar.O2;
        if (wy0Var != null) {
            int finalHeight = v4bVar.W1.getFinalHeight();
            int l1 = v4bVar.l1();
            if (v4bVar.W2.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            wy0Var.H(finalHeight, l1 + i5);
        }
        v4bVar.L1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        v4b v4bVar = this.d;
        FrameLayout frameLayout = v4bVar.h2;
        int K = v4bVar.K();
        int i4 = 0;
        setPadding(0, 0, 0, K);
        r4b r4bVar = v4bVar.W1;
        r4bVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        v4bVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof xm5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), 1073741824));
            } else if (childAt == v4bVar.j1) {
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
        wy0 wy0Var = v4bVar.O2;
        if (wy0Var != null) {
            int finalHeight = r4bVar.getFinalHeight();
            int l1 = v4bVar.l1();
            if (v4bVar.W2.d(1) && frameLayout.getVisibility() == 0) {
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
            frameLayout.setTranslationY((getTranslationY() - a()) - bm.n);
        }
    }
}
