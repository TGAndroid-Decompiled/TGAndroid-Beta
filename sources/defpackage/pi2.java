package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class pi2 extends io {
    public final byte s;
    public Object w;

    public pi2(FrameLayout frameLayout, Context context, byte b) {
        super(context, false, false, false);
        this.s = b;
        this.w = frameLayout;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.s) {
            case 4:
                int measuredWidth = (int) ((getMeasuredWidth() - getDrawable().c()) - am.M(20.0f));
                Drawable drawable = (Drawable) this.w;
                drawable.setBounds(measuredWidth, zr8.E(17.0f, getMeasuredHeight(), 2), am.M(17.0f) + measuredWidth, (am.M(17.0f) + getMeasuredHeight()) / 2);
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
                kq8 kq8Var = (kq8) this.w;
                mq8 mq8Var = kq8Var.d;
                if (kq8Var == mq8Var.h1.getPinnedHeader()) {
                    mq8Var.h1.invalidate();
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
        int r1;
        switch (this.s) {
            case 0:
                super.onDraw(canvas);
                ((ri2) this.w).f();
                return;
            case 1:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.w;
                if (shapeDrawable != null && shapeDrawable.getPaint().getColor() != (r1 = jwb.r1(0.15f, jwb.x0(null, jwb.L6, false)))) {
                    shapeDrawable.getPaint().setColor(r1);
                }
                shapeDrawable.setBounds(0, 0, (int) (getDrawable().c() + getPaddingLeft() + getPaddingRight()), getMeasuredHeight());
                shapeDrawable.draw(canvas);
                super.onDraw(canvas);
                return;
            case 5:
                canvas.save();
                canvas.translate(am.M(15.0f), 0.0f);
                super.onDraw(canvas);
                canvas.translate(((getMeasuredWidth() - d()) / 2.0f) - am.M(30.0f), am.M(11.0f));
                ((qic) this.w).b.draw(canvas);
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
                ge6 ge6Var = (ge6) this.w;
                TextView textView = ge6Var.f;
                TextView textView2 = ge6Var.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = am.q.x - am.M(20.0f);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ((size - textView2.getPaint().measureText(textView2.getText().toString())) - textView.getPaint().measureText(textView.getText().toString())), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(24.0f), 1073741824));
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
                mq8 mq8Var = ((kq8) this.w).d;
                on onVar = mq8.H1;
                return mq8Var.b.post(runnable);
            default:
                return super.post(runnable);
        }
    }

    @Override
    public final boolean postDelayed(Runnable runnable, long j) {
        switch (this.s) {
            case 3:
                mq8 mq8Var = ((kq8) this.w).d;
                on onVar = mq8.H1;
                return mq8Var.b.postDelayed(runnable, j);
            default:
                return super.postDelayed(runnable, j);
        }
    }

    public pi2(Context context, boolean z, boolean z2, boolean z3) {
        super(context, z, z2, z3);
        this.s = (byte) 1;
    }

    public pi2(qic qicVar, Context context) {
        super(context, true, true, true);
        this.s = (byte) 5;
        this.w = qicVar;
    }

    public pi2(ge6 ge6Var, Context context) {
        super(context, false, true, true);
        this.s = (byte) 2;
        this.w = ge6Var;
    }

    public pi2(h7b h7bVar, Context context, Drawable drawable) {
        super(context, false, false, false);
        this.s = (byte) 4;
        this.w = drawable;
    }
}
