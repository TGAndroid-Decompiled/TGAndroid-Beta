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
public final class abb extends FrameLayout {
    public final RectF a;
    public final Paint b;
    private final Path c;
    public final pcb d;

    public abb(pcb pcbVar, Context context) {
        super(context);
        this.d = pcbVar;
        this.a = new RectF();
        this.b = new Paint(1);
        this.c = new Path();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final float a() {
        pcb pcbVar = this.d;
        return (pcbVar.a3.a(3) * pcbVar.A2.getMeasuredHeight()) + (pcbVar.a3.a(2) * pcbVar.y2.getMeasuredHeight()) + (pcbVar.a3.a(1) * pcbVar.p2.getMeasuredHeight()) + (pcbVar.a3.a(0) * pcbVar.a2.getMeasuredHeight()) + pcbVar.Z1.getRealHeight() + 0.0f;
    }

    public final float b() {
        rbb rbbVar;
        float max = Math.max(0.0f, getHeight() - a());
        pcb pcbVar = this.d;
        bn9 bn9Var = pcbVar.m1;
        int childCount = bn9Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = bn9Var.getChildAt(childCount);
            bn9Var.getClass();
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                if (U == 2) {
                    max = childAt.getHeight() + childAt.getTranslationY() + childAt.getTop();
                    break;
                } else if (U == 1) {
                    max = childAt.getY();
                    break;
                } else if (U == 0) {
                    max = childAt.getY() - pcbVar.Z1.getRealHeight();
                    break;
                }
            }
            childCount--;
        }
        float a = (pcbVar.a3.a(4) * pcbVar.I()) + max;
        Float f = pcbVar.Z2;
        if (f != null && (rbbVar = pcbVar.a3) != null && rbbVar.c < 1.0f) {
            return cm.U1(f.floatValue(), a, pcbVar.a3.c);
        }
        return a;
    }

    public final void c() {
        float b = b();
        pcb pcbVar = this.d;
        yab yabVar = pcbVar.Y1;
        yabVar.setTranslationY(b - yabVar.getHeight());
        float l = Utilities.l(cm.A1(b - yabVar.getHeight(), 0.0f, cm.M(32.0f)));
        yabVar.setAlpha(pcbVar.a3.a(0) * l);
        yabVar.setScaleX(cm.U1(0.5f, 1.0f, l));
        yabVar.setScaleY(cm.U1(0.5f, 1.0f, l));
        lcb lcbVar = pcbVar.Z1;
        lcbVar.setTranslationY(b);
        pcbVar.a2.setTranslationY(lcbVar.getRealHeight() + b);
        pcbVar.p2.setTranslationY(lcbVar.getRealHeight() + b);
        pcbVar.y2.setTranslationY(lcbVar.getRealHeight() + b);
        pcbVar.A2.setTranslationY(lcbVar.getRealHeight() + b);
        FrameLayout frameLayout = pcbVar.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - cm.n);
        }
        cm.U3(pcbVar.l2, pcbVar.m1.canScrollVertically(1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        pcb pcbVar = this.d;
        g01 g01Var = pcbVar.n1;
        FrameLayout frameLayout = pcbVar.i2;
        pcbVar.M0(canvas, this);
        canvas.save();
        float b = b();
        lcb lcbVar = pcbVar.Z1;
        if (lcbVar != null && lcbVar.S) {
            f = 20.0f;
        } else {
            f = 12.0f;
        }
        float M = cm.M(f);
        RectF rectF = this.a;
        rectF.set(pcbVar.v0, b, getWidth() - pcbVar.v0, getHeight() + M);
        int u0 = j6c.u0(j6c.b5, pcbVar.K0);
        Paint paint = this.b;
        paint.setColor(u0);
        this.c.rewind();
        this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.drawPath(this.c, paint);
        super.dispatchDraw(canvas);
        if (getPaddingBottom() > 0 && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
            paint.setAlpha((int) (frameLayout.getAlpha() * 255.0f));
            canvas.drawRect(pcbVar.v0, getHeight() - getPaddingBottom(), getWidth() - pcbVar.v0, getHeight(), paint);
            paint.setAlpha(255);
        }
        c();
        canvas.restore();
        if (g01Var != null && g01Var.getVisibility() == 0 && g01Var.getAlpha() > 0.0f) {
            if (g01Var.getAlpha() < 1.0f) {
                canvas.saveLayerAlpha(g01Var.getX(), g01Var.getY(), g01Var.getMeasuredWidth() + g01Var.getX(), g01Var.getMeasuredHeight() + g01Var.getY(), (int) (g01Var.getAlpha() * 255.0f), 31);
            } else {
                canvas.save();
                canvas.clipRect(g01Var.getX(), g01Var.getY(), g01Var.getX() + g01Var.getMeasuredWidth(), g01Var.getY() + g01Var.getMeasuredHeight());
            }
            canvas.translate(g01Var.getX(), g01Var.getY());
            g01Var.draw(canvas);
            canvas.restore();
        }
        pcbVar.L0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < b()) {
            pcb pcbVar = this.d;
            if (pcbVar.b.isAttachedToWindow()) {
                pcbVar.dismiss();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pcb pcbVar = this.d;
        if (view == pcbVar.n1) {
            return false;
        }
        if (view != pcbVar.Y1) {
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
        pcb pcbVar = this.d;
        FrameLayout frameLayout = pcbVar.k2;
        kz0 kz0Var = pcbVar.S2;
        if (kz0Var != null) {
            int finalHeight = pcbVar.Z1.getFinalHeight();
            int m1 = pcbVar.m1();
            if (pcbVar.a3.d(1) && frameLayout.getVisibility() == 0) {
                i5 = frameLayout.getMeasuredHeight();
            } else {
                i5 = 0;
            }
            kz0Var.H(finalHeight, m1 + i5);
        }
        pcbVar.M1();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        pcb pcbVar = this.d;
        FrameLayout frameLayout = pcbVar.k2;
        int I = pcbVar.I();
        int i4 = 0;
        setPadding(0, 0, 0, I);
        lcb lcbVar = pcbVar.Z1;
        lcbVar.Q.setPadding(0, 0, 0, I);
        int size = View.MeasureSpec.getSize(i2);
        pcbVar.p1 = size;
        int size2 = View.MeasureSpec.getSize(i);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt instanceof pr5) {
                childAt.measure(i, View.MeasureSpec.makeMeasureSpec(cm.M(100.0f), 1073741824));
            } else if (childAt == pcbVar.m1) {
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
        kz0 kz0Var = pcbVar.S2;
        if (kz0Var != null) {
            int finalHeight = lcbVar.getFinalHeight();
            int m1 = pcbVar.m1();
            if (pcbVar.a3.d(1) && frameLayout.getVisibility() == 0) {
                i4 = frameLayout.getMeasuredHeight();
            }
            kz0Var.H(finalHeight, m1 + i4);
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        FrameLayout frameLayout = this.d.H;
        if (frameLayout != null) {
            frameLayout.setTranslationY((getTranslationY() - a()) - cm.n);
        }
    }
}
