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
public final class h3b extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final v4b d;

    public h3b(v4b v4bVar, Context context) {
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
        return (v4bVar.c3.a(3) * v4bVar.A2.getMeasuredHeight()) + (v4bVar.c3.a(2) * v4bVar.y2.getMeasuredHeight()) + (v4bVar.c3.a(1) * v4bVar.p2.getMeasuredHeight()) + (v4bVar.c3.a(0) * v4bVar.a2.getMeasuredHeight()) + v4bVar.Z1.getRealHeight() + 0.0f;
    }

    public final float b() {
        x3b x3bVar;
        float max = Math.max(0.0f, getHeight() - a());
        v4b v4bVar = this.d;
        ch9 ch9Var = v4bVar.m1;
        int childCount = ch9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = ch9Var.getChildAt(childCount);
            ch9Var.getClass();
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                if (U == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (U == 1) {
                    max = childAt.getY();
                    break;
                } else if (U == 0) {
                    max = childAt.getY() - v4bVar.Z1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (v4bVar.c3.a(4) * v4bVar.J()) + max;
        Float f = v4bVar.b3;
        if (f != null && (x3bVar = v4bVar.c3) != null && x3bVar.c < 1.0f) {
            return nm.V1(f.floatValue(), a, v4bVar.c3.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        v4b v4bVar = this.d;
        f3b f3bVar = v4bVar.Y1;
        f3bVar.setTranslationY(b - f3bVar.getHeight());
        float l = Utilities.l(nm.B1(b - f3bVar.getHeight(), 0.0f, nm.M(32.0f)));
        f3bVar.setAlpha(v4bVar.c3.a(0) * l);
        f3bVar.setScaleX(nm.V1(0.5f, 1.0f, l));
        f3bVar.setScaleY(nm.V1(0.5f, 1.0f, l));
        r4b r4bVar = v4bVar.Z1;
        r4bVar.setTranslationY(b);
        v4bVar.a2.setTranslationY(r4bVar.getRealHeight() + b);
        v4bVar.p2.setTranslationY(r4bVar.getRealHeight() + b);
        v4bVar.y2.setTranslationY(r4bVar.getRealHeight() + b);
        v4bVar.A2.setTranslationY(r4bVar.getRealHeight() + b);
        FrameLayout frameLayout = v4bVar.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - nm.n);
        }
        nm.W3(v4bVar.l2, v4bVar.m1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        v4b v4bVar = this.d;
        a01 a01Var = v4bVar.n1;
        FrameLayout frameLayout = v4bVar.i2;
        v4bVar.N0(canvas, this);
        canvas.save();
        float b = b();
        r4b r4bVar = v4bVar.Z1;
        if (r4bVar != null && r4bVar.S) {
            f = 20.0f;
        } else {
            f = 12.0f;
        }
        float M = nm.M(f);
        RectF rectF = this.a;
        rectF.set(v4bVar.v0, b, getWidth() - v4bVar.v0, getHeight() + M);
        int u0 = yle.u0(yle.b5, v4bVar.K0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(v4bVar.v0, getHeight() - getPaddingBottom(), getWidth() - v4bVar.v0, getHeight(), paint);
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
        v4bVar.M0(canvas, this);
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
        if (view == v4bVar.n1) {
            return false;
        }
        if (view != v4bVar.Y1) {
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
        FrameLayout frameLayout = v4bVar.k2;
        vc vcVar = v4bVar.S2;
        if (vcVar != null) {
            int finalHeight = v4bVar.Z1.getFinalHeight();
            int o1 = v4bVar.o1();
            if (v4bVar.c3.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            vcVar.K(finalHeight, o1 + i5);
        }
        v4bVar.O1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        v4b v4bVar = this.d;
        FrameLayout frameLayout = v4bVar.k2;
        int J = v4bVar.J();
        int i4 = 0;
        setPadding(0, 0, 0, J);
        r4b r4bVar = v4bVar.Z1;
        r4bVar.Q.setPadding(0, 0, 0, J);
        int size = View.MeasureSpec.getSize(i2);
        v4bVar.p1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof an5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(nm.M(100.0f), 1073741824));
            } else if (childAt == v4bVar.m1) {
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
        vc vcVar = v4bVar.S2;
        if (vcVar != null) {
            int finalHeight = r4bVar.getFinalHeight();
            int o1 = v4bVar.o1();
            if (v4bVar.c3.d(1) && frameLayout.getVisibility() == 0) {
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
