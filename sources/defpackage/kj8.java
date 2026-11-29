package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class kj8 extends View {
    public final Drawable a;
    public final fn0 b;
    public final byte c;
    public lj8 d;

    public kj8(Context context, int i) {
        super(context);
        this.b = new fn0(380L, this, r53.h);
        this.c = i;
        Drawable e = b10.e(context, 2131232506);
        this.a = e;
        asb.x(this, e, brb.o7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(lj8 lj8Var, boolean z) {
        boolean z2;
        lj8 lj8Var2;
        lj8 lj8Var3;
        if (lj8Var != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.a(z2, z);
        if (isAttachedToWindow() && (lj8Var3 = this.d) != null) {
            lj8Var3.b();
        }
        this.d = lj8Var;
        if (isAttachedToWindow() && (lj8Var2 = this.d) != null) {
            lj8Var2.a(this);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lj8 lj8Var = this.d;
        if (lj8Var != null) {
            lj8Var.a(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lj8 lj8Var = this.d;
        if (lj8Var != null) {
            lj8Var.b();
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
            int L = hm.L(f3);
            canvas.save();
            canvas.translate((getWidth() - L) / 2, (getHeight() - L) / 2);
            canvas.scale(f, f, hm.L(f3) / 2.0f, hm.L(f3) / 2.0f);
            lj8 lj8Var = this.d;
            if (lj8Var != null) {
                lj8Var.c(canvas, hm.L(f3), hm.L(f3));
            }
            canvas.restore();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int L = hm.L(24.0f);
        int i5 = (i - L) / 2;
        int i6 = (i2 - L) / 2;
        this.a.setBounds(i5, i6, i5 + L, L + i6);
    }
}
