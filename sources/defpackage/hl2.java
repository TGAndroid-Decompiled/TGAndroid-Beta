package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class hl2 extends kp {
    public final byte s;
    public Object w;

    public hl2(FrameLayout frameLayout, Context context, byte b) {
        super(context, false, false, false);
        this.s = b;
        this.w = frameLayout;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.s) {
            case 4:
                int measuredWidth = (int) ((getMeasuredWidth() - getDrawable().c()) - cn.M(20.0f));
                Drawable drawable = (Drawable) this.w;
                drawable.setBounds(measuredWidth, j19.E(17.0f, getMeasuredHeight(), 2), cn.M(17.0f) + measuredWidth, (cn.M(17.0f) + getMeasuredHeight()) / 2);
                drawable.draw(canvas);
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void invalidate() {
        switch (this.s) {
            case 3:
                super.invalidate();
                uz8 uz8Var = (uz8) this.w;
                wz8 wz8Var = uz8Var.d;
                if (uz8Var == wz8Var.k1.getPinnedHeader()) {
                    wz8Var.k1.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int q1;
        switch (this.s) {
            case 0:
                super.onDraw(canvas);
                ((jl2) this.w).f();
                return;
            case 1:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.w;
                if (shapeDrawable != null && shapeDrawable.getPaint().getColor() != (q1 = l8c.q1(0.15f, l8c.v0(null, l8c.F6, false)))) {
                    shapeDrawable.getPaint().setColor(q1);
                }
                shapeDrawable.setBounds(0, 0, (int) (getDrawable().c() + getPaddingLeft() + getPaddingRight()), getMeasuredHeight());
                shapeDrawable.draw(canvas);
                super.onDraw(canvas);
                return;
            case 5:
                canvas.save();
                canvas.translate(cn.M(15.0f), 0.0f);
                super.onDraw(canvas);
                canvas.translate(((getMeasuredWidth() - d()) / 2.0f) - cn.M(30.0f), cn.M(11.0f));
                ((uvc) this.w).b.draw(canvas);
                canvas.restore();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.s) {
            case 2:
                ul6 ul6Var = (ul6) this.w;
                TextView textView = ul6Var.f;
                TextView textView2 = ul6Var.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = cn.q.x - cn.M(20.0f);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ((size - j19.e(textView2, textView2.getPaint())) - j19.e(textView, textView.getPaint())), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean post(Runnable runnable) {
        switch (this.s) {
            case 3:
                wz8 wz8Var = ((uz8) this.w).d;
                ro roVar = wz8.K1;
                return wz8Var.b.post(runnable);
            default:
                return super.post(runnable);
        }
    }

    @Override
    public final boolean postDelayed(Runnable runnable, long j) {
        switch (this.s) {
            case 3:
                wz8 wz8Var = ((uz8) this.w).d;
                ro roVar = wz8.K1;
                return wz8Var.b.postDelayed(runnable, j);
            default:
                return super.postDelayed(runnable, j);
        }
    }

    public hl2(Context context, boolean z, boolean z2, boolean z3) {
        super(context, z, z2, z3);
        this.s = (byte) 1;
    }

    public hl2(uvc uvcVar, Context context) {
        super(context, true, true, true);
        this.s = (byte) 5;
        this.w = uvcVar;
    }

    public hl2(ul6 ul6Var, Context context) {
        super(context, false, true, true);
        this.s = (byte) 2;
        this.w = ul6Var;
    }

    public hl2(rib ribVar, Context context, Drawable drawable) {
        super(context, false, false, false);
        this.s = (byte) 4;
        this.w = drawable;
    }
}
