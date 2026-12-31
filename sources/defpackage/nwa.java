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
public final class nwa extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final zxa d;

    public nwa(zxa zxaVar, Context context) {
        super(context);
        this.d = zxaVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        zxa zxaVar = this.d;
        return (zxaVar.c3.a(3) * zxaVar.A2.getMeasuredHeight()) + (zxaVar.c3.a(2) * zxaVar.y2.getMeasuredHeight()) + (zxaVar.c3.a(1) * zxaVar.p2.getMeasuredHeight()) + (zxaVar.c3.a(0) * zxaVar.a2.getMeasuredHeight()) + zxaVar.Z1.getRealHeight() + 0.0f;
    }

    public final float b() {
        cxa cxaVar;
        float max = Math.max(0.0f, getHeight() - a());
        zxa zxaVar = this.d;
        rb9 rb9Var = zxaVar.m1;
        int childCount = rb9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = rb9Var.getChildAt(childCount);
            rb9Var.getClass();
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                if (U == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (U == 1) {
                    max = childAt.getY();
                    break;
                } else if (U == 0) {
                    max = childAt.getY() - zxaVar.Z1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (zxaVar.c3.a(4) * zxaVar.I()) + max;
        Float f = zxaVar.b3;
        if (f != null && (cxaVar = zxaVar.c3) != null && cxaVar.c < 1.0f) {
            return pm.V1(f.floatValue(), a, zxaVar.c3.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        zxa zxaVar = this.d;
        lwa lwaVar = zxaVar.Y1;
        lwaVar.setTranslationY(b - lwaVar.getHeight());
        float l = Utilities.l(pm.B1(b - lwaVar.getHeight(), 0.0f, pm.M(32.0f)));
        lwaVar.setAlpha(zxaVar.c3.a(0) * l);
        lwaVar.setScaleX(pm.V1(0.5f, 1.0f, l));
        lwaVar.setScaleY(pm.V1(0.5f, 1.0f, l));
        vxa vxaVar = zxaVar.Z1;
        vxaVar.setTranslationY(b);
        zxaVar.a2.setTranslationY(vxaVar.getRealHeight() + b);
        zxaVar.p2.setTranslationY(vxaVar.getRealHeight() + b);
        zxaVar.y2.setTranslationY(vxaVar.getRealHeight() + b);
        zxaVar.A2.setTranslationY(vxaVar.getRealHeight() + b);
        FrameLayout frameLayout = zxaVar.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - pm.n);
        }
        pm.W3(zxaVar.l2, zxaVar.m1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        zxa zxaVar = this.d;
        pz0 pz0Var = zxaVar.n1;
        FrameLayout frameLayout = zxaVar.i2;
        zxaVar.N0(canvas, this);
        canvas.save();
        float b = b();
        vxa vxaVar = zxaVar.Z1;
        if (vxaVar != null && vxaVar.S) {
            f = 20.0f;
        } else {
            f = 12.0f;
        }
        float M = pm.M(f);
        RectF rectF = this.a;
        rectF.set(zxaVar.v0, b, getWidth() - zxaVar.v0, getHeight() + M);
        int u0 = ave.u0(ave.b5, zxaVar.K0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(zxaVar.v0, getHeight() - getPaddingBottom(), getWidth() - zxaVar.v0, getHeight(), paint);
            paint.setAlpha(255);
        }
        c();
        canvas.restore();
        if (pz0Var != null && pz0Var.getVisibility() == 0 && pz0Var.getAlpha() > 0.0f) {
            if (pz0Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(pz0Var.getX(), pz0Var.getY(), pz0Var.getMeasuredWidth() + pz0Var.getX(), pz0Var.getMeasuredHeight() + pz0Var.getY(), (int) (pz0Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(pz0Var.getX(), pz0Var.getY(), pz0Var.getX() + pz0Var.getMeasuredWidth(), pz0Var.getY() + pz0Var.getMeasuredHeight());
            }
            canvas.translate(pz0Var.getX(), pz0Var.getY());
            pz0Var.draw(canvas);
            canvas.restore();
        }
        zxaVar.M0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            zxa zxaVar = this.d;
            if (zxaVar.b.isAttachedToWindow()) {
                zxaVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zxa zxaVar = this.d;
        if (view == zxaVar.n1) {
            return false;
        }
        if (view != zxaVar.Y1) {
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
        zxa zxaVar = this.d;
        FrameLayout frameLayout = zxaVar.k2;
        xc xcVar = zxaVar.S2;
        if (xcVar != null) {
            int finalHeight = zxaVar.Z1.getFinalHeight();
            int p1 = zxaVar.p1();
            if (zxaVar.c3.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            xcVar.R(finalHeight, p1 + i5);
        }
        zxaVar.P1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        zxa zxaVar = this.d;
        FrameLayout frameLayout = zxaVar.k2;
        int I = zxaVar.I();
        int i4 = 0;
        setPadding(0, 0, 0, I);
        vxa vxaVar = zxaVar.Z1;
        vxaVar.Q.setPadding(0, 0, 0, I);
        int size = View.MeasureSpec.getSize(i2);
        zxaVar.p1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof wj5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(pm.M(100.0f), 1073741824));
            } else if (childAt == zxaVar.m1) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(size - I, 1073741824));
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
        xc xcVar = zxaVar.S2;
        if (xcVar != null) {
            int finalHeight = vxaVar.getFinalHeight();
            int p1 = zxaVar.p1();
            if (zxaVar.c3.d(1) && frameLayout.getVisibility() == 0) {
                i4 = frameLayout.getMeasuredHeight();
            }
            xcVar.R(finalHeight, p1 + i4);
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - pm.n);
        }
    }
}
