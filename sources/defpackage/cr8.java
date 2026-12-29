package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class cr8 extends View {
    public final Drawable a;
    public final fo0 b;
    public final byte c;
    public dr8 d;

    public cr8(Context context, int i) {
        super(context);
        this.b = new fo0(380L, this, i63.h);
        this.c = i;
        Drawable e = h50.e(context, 2131232520);
        this.a = e;
        ane.x(this, e, yle.i7, null, PorterDuff.Mode.SRC_IN);
    }

    public final void a(dr8 dr8Var, boolean z) {
        boolean z2;
        dr8 dr8Var2;
        dr8 dr8Var3;
        if (dr8Var != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b.a(z2, z);
        if (isAttachedToWindow() && (dr8Var3 = this.d) != null) {
            dr8Var3.b();
        }
        this.d = dr8Var;
        if (isAttachedToWindow() && (dr8Var2 = this.d) != null) {
            dr8Var2.a(this);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dr8 dr8Var = this.d;
        if (dr8Var != null) {
            dr8Var.a(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dr8 dr8Var = this.d;
        if (dr8Var != null) {
            dr8Var.b();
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
            int M = nm.M(f3);
            canvas.save();
            canvas.translate((getWidth() - M) / 2, (getHeight() - M) / 2);
            canvas.scale(f, f, nm.M(f3) / 2.0f, nm.M(f3) / 2.0f);
            dr8 dr8Var = this.d;
            if (dr8Var != null) {
                dr8Var.c(canvas, nm.M(f3), nm.M(f3));
            }
            canvas.restore();
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int M = nm.M(24.0f);
        int i5 = (i - M) / 2;
        int i6 = (i2 - M) / 2;
        this.a.setBounds(i5, i6, i5 + M, M + i6);
    }
}
