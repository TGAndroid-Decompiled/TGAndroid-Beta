package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class b5c extends FrameLayout {
    public final ImageView a;
    public final q4b b;
    public final z6c c;
    public boolean d;

    public b5c(Context context, z6c z6cVar) {
        super(context);
        this.c = z6cVar;
        q4b q4bVar = new q4b(context);
        this.b = q4bVar;
        f8c.W(q4bVar, d7c.d5, z6cVar);
        q4bVar.setTextSize(16);
        q4bVar.setGravity(19);
        addView(q4bVar, eff.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        f8c.s(imageView, d7c.w6, z6cVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, eff.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = d7c.b5;
        int i2 = v6c.a;
        int v0 = d7c.v0(null, i, false);
        setBackground(v6c.d(v0, v6c.b(v0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            z6c z6cVar = this.c;
            if (z6cVar != null) {
                paint = z6cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = d7c.h0;
            }
            canvas.drawLine(cn.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
