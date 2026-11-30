package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class aj8 extends View {
    public final Drawable a;
    public final fm0 b;
    public final byte c;
    public bj8 d;

    public aj8(Context context, int i) {
        super(context);
        this.b = new fm0(380L, this, t43.h);
        this.c = i;
        Drawable e = b00.e(context, 2131232508);
        this.a = e;
        nrb.x(this, e, pqb.o7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(bj8 bj8Var, boolean z) {
        boolean z2;
        bj8 bj8Var2;
        bj8 bj8Var3;
        if (bj8Var != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.a(z2, z);
        if (isAttachedToWindow() && (bj8Var3 = this.d) != null) {
            bj8Var3.b();
        }
        this.d = bj8Var;
        if (isAttachedToWindow() && (bj8Var2 = this.d) != null) {
            bj8Var2.a(this);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bj8 bj8Var = this.d;
        if (bj8Var != null) {
            bj8Var.a(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bj8 bj8Var = this.d;
        if (bj8Var != null) {
            bj8Var.b();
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
            int M = gl.M(f3);
            canvas.save();
            canvas.translate((getWidth() - M) / 2, (getHeight() - M) / 2);
            canvas.scale(f, f, gl.M(f3) / 2.0f, gl.M(f3) / 2.0f);
            bj8 bj8Var = this.d;
            if (bj8Var != null) {
                bj8Var.c(canvas, gl.M(f3), gl.M(f3));
            }
            canvas.restore();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = gl.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
