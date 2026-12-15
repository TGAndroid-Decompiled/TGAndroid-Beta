package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class vp8 extends View {
    public final Drawable a;
    public final on0 b;
    public final byte c;
    public wp8 d;

    public vp8(Context context, int i) {
        super(context);
        this.b = new on0(380L, this, f73.h);
        this.c = i;
        Drawable e = o40.e(context, 2131232515);
        this.a = e;
        izb.x(this, e, gyb.i7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(wp8 wp8Var, boolean z) {
        boolean z2;
        wp8 wp8Var2;
        wp8 wp8Var3;
        if (wp8Var != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.a(z2, z);
        if (isAttachedToWindow() && (wp8Var3 = this.d) != null) {
            wp8Var3.b();
        }
        this.d = wp8Var;
        if (isAttachedToWindow() && (wp8Var2 = this.d) != null) {
            wp8Var2.a(this);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        wp8 wp8Var = this.d;
        if (wp8Var != null) {
            wp8Var.a(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wp8 wp8Var = this.d;
        if (wp8Var != null) {
            wp8Var.b();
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
            wp8 wp8Var = this.d;
            if (wp8Var != null) {
                wp8Var.c(canvas, bm.M(f3), bm.M(f3));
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
