package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
public class m22 extends yi9 {
    public final io H;
    public final j22 I;
    public k22 r;
    public l22 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    public m22(Context context, int i) {
        super(context);
        this.H = new io(this, 0L, 320L, k93.h);
        this.I = new j22(this, (byte) 0);
        this.w = i;
    }

    public k22 getCurrentState() {
        return this.r;
    }

    public final void j(defpackage.k22 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m22.j(k22, boolean):void");
    }

    @Override
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.H.e(this.x);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        if (e < 1.0f) {
            if (e > 0.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - e) * 255.0f), 31);
            } else {
                canvas2 = canvas;
                canvas2.save();
            }
            float z = pl4.z(1.0f, e, 0.6f, 0.4f);
            canvas2.scale(z, z, width, height);
            super.onDraw(canvas);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (e > 0.0f) {
            Drawable drawable = this.y;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(2131232131).mutate();
                this.y = drawable;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
            int intrinsicHeight = this.y.getIntrinsicHeight() / 2;
            int i = (int) width;
            int i2 = (int) height;
            this.y.setBounds(i - intrinsicWidth, i2 - intrinsicHeight, i + intrinsicWidth, i2 + intrinsicHeight);
            this.y.setColorFilter(getColorFilter());
            this.y.setAlpha((int) (255.0f * e));
            canvas2.save();
            float f = (e * 0.6f) + 0.4f;
            canvas2.scale(f, f, width, height);
            this.y.draw(canvas2);
            canvas2.restore();
        }
    }

    public m22(Context context) {
        this(context, 32);
    }
}
