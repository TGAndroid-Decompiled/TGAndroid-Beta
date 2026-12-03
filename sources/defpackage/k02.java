package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public class k02 extends o79 {
    public final um E;
    public final h02 F;
    public i02 r;
    public j02 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    public k02(Context context, int i) {
        super(context);
        this.E = new um(this, 0L, 320L, k63.h);
        this.F = new h02(this, (byte) 0);
        this.w = i;
    }

    public i02 getCurrentState() {
        return this.r;
    }

    public final void j(defpackage.i02 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k02.j(i02, boolean):void");
    }

    @Override
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.E.d(this.x);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        if (d < 1.0f) {
            if (d > 0.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - d) * 255.0f), 31);
            } else {
                canvas2 = canvas;
                canvas2.save();
            }
            float z = en4.z(1.0f, d, 0.6f, 0.4f);
            canvas2.scale(z, z, width, height);
            super.onDraw(canvas);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (d > 0.0f) {
            Drawable drawable = this.y;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(2131232124).mutate();
                this.y = drawable;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
            int intrinsicHeight = this.y.getIntrinsicHeight() / 2;
            int i = (int) width;
            int i2 = (int) height;
            this.y.setBounds(i - intrinsicWidth, i2 - intrinsicHeight, i + intrinsicWidth, i2 + intrinsicHeight);
            this.y.setColorFilter(getColorFilter());
            this.y.setAlpha((int) (255.0f * d));
            canvas2.save();
            float f = (d * 0.6f) + 0.4f;
            canvas2.scale(f, f, width, height);
            this.y.draw(canvas2);
            canvas2.restore();
        }
    }

    public k02(Context context) {
        this(context, 32);
    }
}
