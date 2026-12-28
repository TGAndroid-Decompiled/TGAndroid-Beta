package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class li2 extends vo {
    public final byte s;
    public Object w;

    public li2(FrameLayout frameLayout, Context context, byte b) {
        super(context, false, false, false);
        this.s = b;
        this.w = frameLayout;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.s) {
            case 4:
                int measuredWidth = (int) ((getMeasuredWidth() - getDrawable().c()) - nm.M(20.0f));
                Drawable drawable = (Drawable) this.w;
                drawable.setBounds(measuredWidth, vs8.E(17.0f, getMeasuredHeight(), 2), nm.M(17.0f) + measuredWidth, (nm.M(17.0f) + getMeasuredHeight()) / 2);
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
                gr8 gr8Var = (gr8) this.w;
                ir8 ir8Var = gr8Var.d;
                if (gr8Var == ir8Var.k1.getPinnedHeader()) {
                    ir8Var.k1.invalidate();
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
                ((ni2) this.w).f();
                return;
            case 1:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.w;
                if (shapeDrawable != null && shapeDrawable.getPaint().getColor() != (q1 = aje.q1(0.15f, aje.v0(null, aje.F6, false)))) {
                    shapeDrawable.getPaint().setColor(q1);
                }
                shapeDrawable.setBounds(0, 0, (int) (getDrawable().c() + getPaddingLeft() + getPaddingRight()), getMeasuredHeight());
                shapeDrawable.draw(canvas);
                super.onDraw(canvas);
                return;
            case 5:
                canvas.save();
                canvas.translate(nm.M(15.0f), 0.0f);
                super.onDraw(canvas);
                canvas.translate(((getMeasuredWidth() - d()) / 2.0f) - nm.M(30.0f), nm.M(11.0f));
                ((p5f) this.w).b.draw(canvas);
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
                if6 if6Var = (if6) this.w;
                TextView textView = if6Var.f;
                TextView textView2 = if6Var.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = nm.q.x - nm.M(20.0f);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ((size - vs8.e(textView2, textView2.getPaint())) - vs8.e(textView, textView.getPaint())), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), 1073741824));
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
                ir8 ir8Var = ((gr8) this.w).d;
                bo boVar = ir8.K1;
                return ir8Var.b.post(runnable);
            default:
                return super.post(runnable);
        }
    }

    @Override
    public final boolean postDelayed(Runnable runnable, long j) {
        switch (this.s) {
            case 3:
                ir8 ir8Var = ((gr8) this.w).d;
                bo boVar = ir8.K1;
                return ir8Var.b.postDelayed(runnable, j);
            default:
                return super.postDelayed(runnable, j);
        }
    }

    public li2(Context context, boolean z, boolean z2, boolean z3) {
        super(context, z, z2, z3);
        this.s = (byte) 1;
    }

    public li2(p5f p5fVar, Context context) {
        super(context, true, true, true);
        this.s = (byte) 5;
        this.w = p5fVar;
    }

    public li2(if6 if6Var, Context context) {
        super(context, false, true, true);
        this.s = (byte) 2;
        this.w = if6Var;
    }

    public li2(g7b g7bVar, Context context, Drawable drawable) {
        super(context, false, false, false);
        this.s = (byte) 4;
        this.w = drawable;
    }
}
