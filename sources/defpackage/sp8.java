package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class sp8 extends View {
    public final Drawable a;
    public final on0 b;
    public final byte c;
    public tp8 d;

    public sp8(Context context, int i) {
        super(context);
        this.b = new on0(380L, this, f73.h);
        this.c = i;
        Drawable e = o40.e(context, 2131232515);
        this.a = e;
        ezb.x(this, e, cyb.i7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(tp8 tp8Var, boolean z) {
        boolean z2;
        tp8 tp8Var2;
        tp8 tp8Var3;
        if (tp8Var != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.a(z2, z);
        if (isAttachedToWindow() && (tp8Var3 = this.d) != null) {
            tp8Var3.b();
        }
        this.d = tp8Var;
        if (isAttachedToWindow() && (tp8Var2 = this.d) != null) {
            tp8Var2.a(this);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tp8 tp8Var = this.d;
        if (tp8Var != null) {
            tp8Var.a(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tp8 tp8Var = this.d;
        if (tp8Var != null) {
            tp8Var.b();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f = this.b.e;
        if (f < 1.0f) {
            canvas.save();
            float f2 = 1.0f - f;
            canvas.scale(f2, f2, width, height);
            this.a.draw(canvas);
            canvas.restore();
        }
        if (f > 0.0f) {
            float f3 = this.c;
            int M = bm.M(f3);
            canvas.save();
            canvas.translate((getWidth() - M) / 2, (getHeight() - M) / 2);
            canvas.scale(f, f, bm.M(f3) / 2.0f, bm.M(f3) / 2.0f);
            tp8 tp8Var = this.d;
            if (tp8Var != null) {
                tp8Var.c(canvas, bm.M(f3), bm.M(f3));
            }
            canvas.restore();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = bm.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
