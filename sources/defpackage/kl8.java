package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class kl8 extends View {
    public final Drawable a;
    public final qm0 b;
    public final byte c;
    public ll8 d;

    public kl8(Context context, int i) {
        super(context);
        this.b = new qm0(380L, this, q53.h);
        this.c = i;
        Drawable e = m00.e(context, 2131232508);
        this.a = e;
        xtb.x(this, e, zsb.o7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(ll8 ll8Var, boolean z) {
        boolean z2;
        ll8 ll8Var2;
        ll8 ll8Var3;
        if (ll8Var != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.a(z2, z);
        if (isAttachedToWindow() && (ll8Var3 = this.d) != null) {
            ll8Var3.b();
        }
        this.d = ll8Var;
        if (isAttachedToWindow() && (ll8Var2 = this.d) != null) {
            ll8Var2.a(this);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ll8 ll8Var = this.d;
        if (ll8Var != null) {
            ll8Var.a(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ll8 ll8Var = this.d;
        if (ll8Var != null) {
            ll8Var.b();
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
            ll8 ll8Var = this.d;
            if (ll8Var != null) {
                ll8Var.c(canvas, gl.M(f3), gl.M(f3));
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
