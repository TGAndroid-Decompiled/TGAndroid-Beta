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
public final class jya extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final wza d;

    public jya(wza wzaVar, Context context) {
        super(context);
        this.d = wzaVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        wza wzaVar = this.d;
        return (wzaVar.S2.a(3) * wzaVar.u2.getMeasuredHeight()) + (wzaVar.S2.a(2) * wzaVar.s2.getMeasuredHeight()) + (wzaVar.S2.a(1) * wzaVar.j2.getMeasuredHeight()) + (wzaVar.S2.a(0) * wzaVar.X1.getMeasuredHeight()) + wzaVar.W1.getRealHeight() + 0.0f;
    }

    public final float b() {
        yya yyaVar;
        float max = Math.max(0.0f, getHeight() - a());
        wza wzaVar = this.d;
        tb9 tb9Var = wzaVar.j1;
        int childCount = tb9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = tb9Var.getChildAt(childCount);
            tb9Var.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                if (S == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (S == 1) {
                    max = childAt.getY();
                    break;
                } else if (S == 0) {
                    max = childAt.getY() - wzaVar.W1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (wzaVar.S2.a(4) * wzaVar.K()) + max;
        Float f = wzaVar.R2;
        if (f != null && (yyaVar = wzaVar.S2) != null && yyaVar.c < 1.0f) {
            return gl.S1(f.floatValue(), a, wzaVar.S2.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        wza wzaVar = this.d;
        hya hyaVar = wzaVar.V1;
        hyaVar.setTranslationY(b - hyaVar.getHeight());
        float l = Utilities.l(gl.y1(b - hyaVar.getHeight(), 0.0f, gl.M(32.0f)));
        hyaVar.setAlpha(wzaVar.S2.a(0) * l);
        hyaVar.setScaleX(gl.S1(0.5f, 1.0f, l));
        hyaVar.setScaleY(gl.S1(0.5f, 1.0f, l));
        sza szaVar = wzaVar.W1;
        szaVar.setTranslationY(b);
        wzaVar.X1.setTranslationY(szaVar.getRealHeight() + b);
        wzaVar.j2.setTranslationY(szaVar.getRealHeight() + b);
        wzaVar.s2.setTranslationY(szaVar.getRealHeight() + b);
        wzaVar.u2.setTranslationY(szaVar.getRealHeight() + b);
        FrameLayout frameLayout = wzaVar.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - gl.n);
        }
        gl.S3(wzaVar.f2, wzaVar.j1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wza wzaVar = this.d;
        vy0 vy0Var = wzaVar.k1;
        FrameLayout frameLayout = wzaVar.c2;
        wzaVar.M0(canvas, this);
        canvas.save();
        float b = b();
        float M = gl.M(12.0f);
        RectF rectF = this.a;
        rectF.set(wzaVar.s0, b, getWidth() - wzaVar.s0, getHeight() + M);
        int v0 = ctb.v0(ctb.h5, wzaVar.H0);
        Paint paint = this.b;
        paint.setColor(v0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(wzaVar.s0, getHeight() - getPaddingBottom(), getWidth() - wzaVar.s0, getHeight(), paint);
            paint.setAlpha(255);
        }
        c();
        canvas.restore();
        if (vy0Var != null && vy0Var.getVisibility() == 0 && vy0Var.getAlpha() > 0.0f) {
            if (vy0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(vy0Var.getX(), vy0Var.getY(), vy0Var.getMeasuredWidth() + vy0Var.getX(), vy0Var.getMeasuredHeight() + vy0Var.getY(), (int) (vy0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(vy0Var.getX(), vy0Var.getY(), vy0Var.getX() + vy0Var.getMeasuredWidth(), vy0Var.getY() + vy0Var.getMeasuredHeight());
            }
            canvas.translate(vy0Var.getX(), vy0Var.getY());
            vy0Var.draw(canvas);
            canvas.restore();
        }
        wzaVar.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            wza wzaVar = this.d;
            if (wzaVar.b.isAttachedToWindow()) {
                wzaVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wza wzaVar = this.d;
        if (view == wzaVar.k1) {
            return false;
        }
        if (view != wzaVar.V1) {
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
        wza wzaVar = this.d;
        FrameLayout frameLayout = wzaVar.e2;
        zx0 zx0Var = wzaVar.K2;
        if (zx0Var != null) {
            int finalHeight = wzaVar.W1.getFinalHeight();
            int k1 = wzaVar.k1();
            if (wzaVar.S2.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            zx0Var.H(finalHeight, k1 + i5);
        }
        wzaVar.J1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        wza wzaVar = this.d;
        FrameLayout frameLayout = wzaVar.e2;
        int K = wzaVar.K();
        int i4 = 0;
        setPadding(0, 0, 0, K);
        sza szaVar = wzaVar.W1;
        szaVar.N.setPadding(0, 0, 0, K);
        int size = View.MeasureSpec.getSize(i2);
        wzaVar.m1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof lj5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(gl.M(100.0f), 1073741824));
            } else if (childAt == wzaVar.j1) {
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
        zx0 zx0Var = wzaVar.K2;
        if (zx0Var != null) {
            int finalHeight = szaVar.getFinalHeight();
            int k1 = wzaVar.k1();
            if (wzaVar.S2.d(1) && frameLayout.getVisibility() == 0) {
                i4 = frameLayout.getMeasuredHeight();
            }
            zx0Var.H(finalHeight, k1 + i4);
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.E;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - gl.n);
        }
    }
}
