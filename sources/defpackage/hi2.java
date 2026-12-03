package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class hi2 extends vn {
    public final byte s;
    public Object w;

    public hi2(FrameLayout frameLayout, Context context, byte b) {
        super(context, false, false, false);
        this.s = b;
        this.w = frameLayout;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.s) {
            case 4:
                int measuredWidth = (int) ((getMeasuredWidth() - getDrawable().c()) - pl.M(20.0f));
                Drawable drawable = (Drawable) this.w;
                drawable.setBounds(measuredWidth, op8.D(17.0f, getMeasuredHeight(), 2), pl.M(17.0f) + measuredWidth, (pl.M(17.0f) + getMeasuredHeight()) / 2);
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
                zn8 zn8Var = (zn8) this.w;
                bo8 bo8Var = zn8Var.d;
                if (zn8Var == bo8Var.h1.getPinnedHeader()) {
                    bo8Var.h1.invalidate();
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
                ((ji2) this.w).f();
                return;
            case 1:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.w;
                if (shapeDrawable != null && shapeDrawable.getPaint().getColor() != (p1 = wtb.p1(0.15f, wtb.w0(null, wtb.L6, false)))) {
                    shapeDrawable.getPaint().setColor(p1);
                }
                shapeDrawable.setBounds(0, 0, (int) (getDrawable().c() + getPaddingLeft() + getPaddingRight()), getMeasuredHeight());
                shapeDrawable.draw(canvas);
                super.onDraw(canvas);
                return;
            case 5:
                canvas.save();
                canvas.translate(pl.M(15.0f), 0.0f);
                super.onDraw(canvas);
                canvas.translate(((getMeasuredWidth() - d()) / 2.0f) - pl.M(30.0f), pl.M(11.0f));
                ((kgc) this.w).b.draw(canvas);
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
                nc6 nc6Var = (nc6) this.w;
                TextView textView = nc6Var.f;
                TextView textView2 = nc6Var.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = pl.q.x - pl.M(20.0f);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ((size - textView2.getPaint().measureText(textView2.getText().toString())) - textView.getPaint().measureText(textView.getText().toString())), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(24.0f), 1073741824));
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
                bo8 bo8Var = ((zn8) this.w).d;
                dn dnVar = bo8.H1;
                return bo8Var.b.post(runnable);
            default:
                return super.post(runnable);
        }
    }

    @Override
    public final boolean postDelayed(Runnable runnable, long j) {
        switch (this.s) {
            case 3:
                bo8 bo8Var = ((zn8) this.w).d;
                dn dnVar = bo8.H1;
                return bo8Var.b.postDelayed(runnable, j);
            default:
                return super.postDelayed(runnable, j);
        }
    }

    public hi2(Context context, boolean z, boolean z2, boolean z3) {
        super(context, z, z2, z3);
        this.s = (byte) 1;
    }

    public hi2(kgc kgcVar, Context context) {
        super(context, true, true, true);
        this.s = (byte) 5;
        this.w = kgcVar;
    }

    public hi2(nc6 nc6Var, Context context) {
        super(context, false, true, true);
        this.s = (byte) 2;
        this.w = nc6Var;
    }

    public hi2(u4b u4bVar, Context context, Drawable drawable) {
        super(context, false, false, false);
        this.s = (byte) 4;
        this.w = drawable;
    }
}
