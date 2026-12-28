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
public final class o1b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final c3b d;

    public o1b(c3b c3bVar, Context context) {
        super(context);
        this.d = c3bVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        c3b c3bVar = this.d;
        return (c3bVar.c3.a(3) * c3bVar.A2.getMeasuredHeight()) + (c3bVar.c3.a(2) * c3bVar.y2.getMeasuredHeight()) + (c3bVar.c3.a(1) * c3bVar.p2.getMeasuredHeight()) + (c3bVar.c3.a(0) * c3bVar.a2.getMeasuredHeight()) + c3bVar.Z1.getRealHeight() + 0.0f;
    }

    public final float b() {
        e2b e2bVar;
        float max = Math.max(0.0f, getHeight() - a());
        c3b c3bVar = this.d;
        kf9 kf9Var = c3bVar.m1;
        int childCount = kf9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = kf9Var.getChildAt(childCount);
            kf9Var.getClass();
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                if (U == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (U == 1) {
                    max = childAt.getY();
                    break;
                } else if (U == 0) {
                    max = childAt.getY() - c3bVar.Z1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (c3bVar.c3.a(4) * c3bVar.J()) + max;
        Float f = c3bVar.b3;
        if (f != null && (e2bVar = c3bVar.c3) != null && e2bVar.c < 1.0f) {
            return nm.V1(f.floatValue(), a, c3bVar.c3.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        c3b c3bVar = this.d;
        m1b m1bVar = c3bVar.Y1;
        m1bVar.setTranslationY(b - m1bVar.getHeight());
        float l = Utilities.l(nm.B1(b - m1bVar.getHeight(), 0.0f, nm.M(32.0f)));
        m1bVar.setAlpha(c3bVar.c3.a(0) * l);
        m1bVar.setScaleX(nm.V1(0.5f, 1.0f, l));
        m1bVar.setScaleY(nm.V1(0.5f, 1.0f, l));
        y2b y2bVar = c3bVar.Z1;
        y2bVar.setTranslationY(b);
        c3bVar.a2.setTranslationY(y2bVar.getRealHeight() + b);
        c3bVar.p2.setTranslationY(y2bVar.getRealHeight() + b);
        c3bVar.y2.setTranslationY(y2bVar.getRealHeight() + b);
        c3bVar.A2.setTranslationY(y2bVar.getRealHeight() + b);
        FrameLayout frameLayout = c3bVar.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - nm.n);
        }
        nm.W3(c3bVar.l2, c3bVar.m1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        c3b c3bVar = this.d;
        a01 a01Var = c3bVar.n1;
        FrameLayout frameLayout = c3bVar.i2;
        c3bVar.N0(canvas, this);
        canvas.save();
        float b = b();
        y2b y2bVar = c3bVar.Z1;
        if (y2bVar != null && y2bVar.S) {
            f = 20.0f;
        } else {
            f = 12.0f;
        }
        float M = nm.M(f);
        RectF rectF = this.a;
        rectF.set(c3bVar.v0, b, getWidth() - c3bVar.v0, getHeight() + M);
        int u0 = aje.u0(aje.b5, c3bVar.K0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(c3bVar.v0, getHeight() - getPaddingBottom(), getWidth() - c3bVar.v0, getHeight(), paint);
            paint.setAlpha(255);
        }
        c();
        canvas.restore();
        if (a01Var != null && a01Var.getVisibility() == 0 && a01Var.getAlpha() > 0.0f) {
            if (a01Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(a01Var.getX(), a01Var.getY(), a01Var.getMeasuredWidth() + a01Var.getX(), a01Var.getMeasuredHeight() + a01Var.getY(), (int) (a01Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(a01Var.getX(), a01Var.getY(), a01Var.getX() + a01Var.getMeasuredWidth(), a01Var.getY() + a01Var.getMeasuredHeight());
            }
            canvas.translate(a01Var.getX(), a01Var.getY());
            a01Var.draw(canvas);
            canvas.restore();
        }
        c3bVar.M0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            c3b c3bVar = this.d;
            if (c3bVar.b.isAttachedToWindow()) {
                c3bVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        c3b c3bVar = this.d;
        if (view == c3bVar.n1) {
            return false;
        }
        if (view != c3bVar.Y1) {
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
        c3b c3bVar = this.d;
        FrameLayout frameLayout = c3bVar.k2;
        vc vcVar = c3bVar.S2;
        if (vcVar != null) {
            int finalHeight = c3bVar.Z1.getFinalHeight();
            int o1 = c3bVar.o1();
            if (c3bVar.c3.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            vcVar.K(finalHeight, o1 + i5);
        }
        c3bVar.O1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        c3b c3bVar = this.d;
        FrameLayout frameLayout = c3bVar.k2;
        int J = c3bVar.J();
        int i4 = 0;
        setPadding(0, 0, 0, J);
        y2b y2bVar = c3bVar.Z1;
        y2bVar.Q.setPadding(0, 0, 0, J);
        int size = View.MeasureSpec.getSize(i2);
        c3bVar.p1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof ym5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(nm.M(100.0f), 1073741824));
            } else if (childAt == c3bVar.m1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - J, 1073741824));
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
        vc vcVar = c3bVar.S2;
        if (vcVar != null) {
            int finalHeight = y2bVar.getFinalHeight();
            int o1 = c3bVar.o1();
            if (c3bVar.c3.d(1) && frameLayout.getVisibility() == 0) {
                i4 = frameLayout.getMeasuredHeight();
            }
            vcVar.K(finalHeight, o1 + i4);
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - nm.n);
        }
    }
}
