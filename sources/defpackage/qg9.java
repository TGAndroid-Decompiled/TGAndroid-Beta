package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class qg9 extends View {
    public final pn a;
    public final Drawable b;
    public float c;
    public boolean d;

    public qg9(fh9 fh9Var, Context context, int i, TLRPC.Document document) {
        super(context);
        int i2;
        if (document != null) {
            this.a = pn.l(fh9Var.a, 5, document);
            this.b = null;
            return;
        }
        this.a = null;
        if (i == 0) {
            i2 = 2131231070;
        } else {
            i2 = 2131232140;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        this.b = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1711276033, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pn pnVar = this.a;
        if (pnVar != null) {
            pnVar.b(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pn pnVar = this.a;
        if (pnVar != null) {
            pnVar.o(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        if (this.d) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.c;
        if (f2 != f) {
            if (Math.abs(f2 - f) >= 0.02f) {
                float f3 = this.c;
                f = kl4.z(f, f3, 0.35f, f3);
            }
            this.c = f;
            invalidate();
        }
        float interpolation = (1.0f - (d93.g.getInterpolation(this.c) * 0.15f)) * an.M(26.0f);
        float f4 = interpolation / 2.0f;
        int width = (int) ((getWidth() / 2.0f) - f4);
        int height = (int) ((getHeight() / 2.0f) - f4);
        Drawable drawable = this.a;
        if (drawable == null) {
            drawable = this.b;
        }
        if (drawable != null) {
            drawable.setBounds(width, height, (int) (width + interpolation), (int) (height + interpolation));
            sg9.b(canvas, drawable);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.d = true;
            invalidate();
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.d = false;
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
