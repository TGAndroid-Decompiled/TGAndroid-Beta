package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class mw8 extends View {
    public final Drawable a;
    public final fo0 b;
    public final byte c;
    public nw8 d;

    public mw8(Context context, int i) {
        super(context);
        this.b = new fo0(380L, this, i83.h);
        this.c = i;
        Drawable e = y40.e(context, 2131232519);
        this.a = e;
        m7c.x(this, e, j6c.i7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(nw8 nw8Var, boolean z) {
        boolean z2;
        nw8 nw8Var2;
        nw8 nw8Var3;
        if (nw8Var != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.a(z2, z);
        if (isAttachedToWindow() && (nw8Var3 = this.d) != null) {
            nw8Var3.b();
        }
        this.d = nw8Var;
        if (isAttachedToWindow() && (nw8Var2 = this.d) != null) {
            nw8Var2.a(this);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw8 nw8Var = this.d;
        if (nw8Var != null) {
            nw8Var.a(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw8 nw8Var = this.d;
        if (nw8Var != null) {
            nw8Var.b();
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
            int M = cm.M(f3);
            canvas.save();
            canvas.translate((getWidth() - M) / 2, (getHeight() - M) / 2);
            canvas.scale(f, f, cm.M(f3) / 2.0f, cm.M(f3) / 2.0f);
            nw8 nw8Var = this.d;
            if (nw8Var != null) {
                nw8Var.c(canvas, cm.M(f3), cm.M(f3));
            }
            canvas.restore();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = cm.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
