package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ah2 extends in {
    public final byte s;
    public Object w;

    public ah2(FrameLayout frameLayout, Context context, byte b) {
        super(context, false, false, false);
        this.s = b;
        this.w = frameLayout;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.s) {
            case 4:
                int measuredWidth = (int) ((getMeasuredWidth() - getDrawable().c()) - hl.M(20.0f));
                Drawable drawable = (Drawable) this.w;
                drawable.setBounds(measuredWidth, tn8.D(17.0f, getMeasuredHeight(), 2), hl.M(17.0f) + measuredWidth, (hl.M(17.0f) + getMeasuredHeight()) / 2);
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
                em8 em8Var = (em8) this.w;
                gm8 gm8Var = em8Var.d;
                if (em8Var == gm8Var.l1.getPinnedHeader()) {
                    gm8Var.l1.invalidate();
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
                ((ch2) this.w).f();
                return;
            case 1:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.w;
                if (shapeDrawable != null && shapeDrawable.getPaint().getColor() != (p1 = xrb.p1(0.15f, xrb.w0(null, xrb.L6, false)))) {
                    shapeDrawable.getPaint().setColor(p1);
                }
                shapeDrawable.setBounds(0, 0, (int) (getDrawable().c() + getPaddingLeft() + getPaddingRight()), getMeasuredHeight());
                shapeDrawable.draw(canvas);
                super.onDraw(canvas);
                return;
            case 5:
                canvas.save();
                canvas.translate(hl.M(15.0f), 0.0f);
                super.onDraw(canvas);
                canvas.translate(((getMeasuredWidth() - d()) / 2.0f) - hl.M(30.0f), hl.M(11.0f));
                ((iec) this.w).b.draw(canvas);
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
                ua6 ua6Var = (ua6) this.w;
                TextView textView = ua6Var.f;
                TextView textView2 = ua6Var.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = hl.q.x - hl.M(20.0f);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ((size - textView2.getPaint().measureText(textView2.getText().toString())) - textView.getPaint().measureText(textView.getText().toString())), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(24.0f), 1073741824));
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
                gm8 gm8Var = ((em8) this.w).d;
                qm qmVar = gm8.L1;
                return gm8Var.b.post(runnable);
            default:
                return super.post(runnable);
        }
    }

    @Override
    public final boolean postDelayed(Runnable runnable, long j) {
        switch (this.s) {
            case 3:
                gm8 gm8Var = ((em8) this.w).d;
                qm qmVar = gm8.L1;
                return gm8Var.b.postDelayed(runnable, j);
            default:
                return super.postDelayed(runnable, j);
        }
    }

    public ah2(Context context, boolean z, boolean z2, boolean z3) {
        super(context, z, z2, z3);
        this.s = (byte) 1;
    }

    public ah2(iec iecVar, Context context) {
        super(context, true, true, true);
        this.s = (byte) 5;
        this.w = iecVar;
    }

    public ah2(ua6 ua6Var, Context context) {
        super(context, false, true, true);
        this.s = (byte) 2;
        this.w = ua6Var;
    }

    public ah2(w2b w2bVar, Context context, Drawable drawable) {
        super(context, false, false, false);
        this.s = (byte) 4;
        this.w = drawable;
    }
}
