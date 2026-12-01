package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class th2 extends hn {
    public final byte s;
    public Object w;

    public th2(FrameLayout frameLayout, Context context, byte b) {
        super(context, false, false, false);
        this.s = b;
        this.w = frameLayout;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.s) {
            case 4:
                int measuredWidth = (int) ((getMeasuredWidth() - getDrawable().c()) - gl.M(20.0f));
                Drawable drawable = (Drawable) this.w;
                drawable.setBounds(measuredWidth, vo8.D(17.0f, getMeasuredHeight(), 2), gl.M(17.0f) + measuredWidth, (gl.M(17.0f) + getMeasuredHeight()) / 2);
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
                gn8 gn8Var = (gn8) this.w;
                in8 in8Var = gn8Var.d;
                if (gn8Var == in8Var.h1.getPinnedHeader()) {
                    in8Var.h1.invalidate();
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
        int p1;
        switch (this.s) {
            case 0:
                super.onDraw(canvas);
                ((vh2) this.w).f();
                return;
            case 1:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.w;
                if (shapeDrawable != null && shapeDrawable.getPaint().getColor() != (p1 = zsb.p1(0.15f, zsb.w0(null, zsb.L6, false)))) {
                    shapeDrawable.getPaint().setColor(p1);
                }
                shapeDrawable.setBounds(0, 0, (int) (getDrawable().c() + getPaddingLeft() + getPaddingRight()), getMeasuredHeight());
                shapeDrawable.draw(canvas);
                super.onDraw(canvas);
                return;
            case 5:
                canvas.save();
                canvas.translate(gl.M(15.0f), 0.0f);
                super.onDraw(canvas);
                canvas.translate(((getMeasuredWidth() - d()) / 2.0f) - gl.M(30.0f), gl.M(11.0f));
                ((kfc) this.w).b.draw(canvas);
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
                sb6 sb6Var = (sb6) this.w;
                TextView textView = sb6Var.f;
                TextView textView2 = sb6Var.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = gl.q.x - gl.M(20.0f);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ((size - textView2.getPaint().measureText(textView2.getText().toString())) - textView.getPaint().measureText(textView.getText().toString())), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(24.0f), 1073741824));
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
                in8 in8Var = ((gn8) this.w).d;
                pm pmVar = in8.H1;
                return in8Var.b.post(runnable);
            default:
                return super.post(runnable);
        }
    }

    @Override
    public final boolean postDelayed(Runnable runnable, long j) {
        switch (this.s) {
            case 3:
                in8 in8Var = ((gn8) this.w).d;
                pm pmVar = in8.H1;
                return in8Var.b.postDelayed(runnable, j);
            default:
                return super.postDelayed(runnable, j);
        }
    }

    public th2(Context context, boolean z, boolean z2, boolean z3) {
        super(context, z, z2, z3);
        this.s = (byte) 1;
    }

    public th2(kfc kfcVar, Context context) {
        super(context, true, true, true);
        this.s = (byte) 5;
        this.w = kfcVar;
    }

    public th2(sb6 sb6Var, Context context) {
        super(context, false, true, true);
        this.s = (byte) 2;
        this.w = sb6Var;
    }

    public th2(x3b x3bVar, Context context, Drawable drawable) {
        super(context, false, false, false);
        this.s = (byte) 4;
        this.w = drawable;
    }
}
