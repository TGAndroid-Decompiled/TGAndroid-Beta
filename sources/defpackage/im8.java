package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class im8 extends View {
    public final Drawable a;
    public final zn0 b;
    public final byte c;
    public jm8 d;

    public im8(Context context, int i) {
        super(context);
        this.b = new zn0(380L, this, t43.h);
        this.c = i;
        Drawable e = c50.e(context, 2131232520);
        this.a = e;
        bwe.x(this, e, ave.i7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(jm8 jm8Var, boolean z) {
        boolean z2;
        jm8 jm8Var2;
        jm8 jm8Var3;
        if (jm8Var != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.a(z2, z);
        if (isAttachedToWindow() && (jm8Var3 = this.d) != null) {
            jm8Var3.b();
        }
        this.d = jm8Var;
        if (isAttachedToWindow() && (jm8Var2 = this.d) != null) {
            jm8Var2.a(this);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jm8 jm8Var = this.d;
        if (jm8Var != null) {
            jm8Var.a(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jm8 jm8Var = this.d;
        if (jm8Var != null) {
            jm8Var.b();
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
            int M = pm.M(f3);
            canvas.save();
            canvas.translate((getWidth() - M) / 2, (getHeight() - M) / 2);
            canvas.scale(f, f, pm.M(f3) / 2.0f, pm.M(f3) / 2.0f);
            jm8 jm8Var = this.d;
            if (jm8Var != null) {
                jm8Var.c(canvas, pm.M(f3), pm.M(f3));
            }
            canvas.restore();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = pm.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
