package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class g4c extends FrameLayout {
    public final ImageView a;
    public final t3b b;
    public final f6c c;
    public boolean d;

    public g4c(Context context, f6c f6cVar) {
        super(context);
        this.c = f6cVar;
        t3b t3bVar = new t3b(context);
        this.b = t3bVar;
        m7c.W(t3bVar, j6c.d5, f6cVar);
        t3bVar.setTextSize(16);
        t3bVar.setGravity(19);
        addView(t3bVar, zdf.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        m7c.s(imageView, j6c.w6, f6cVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, zdf.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = j6c.b5;
        int i2 = b6c.a;
        int v0 = j6c.v0(null, i, false);
        setBackground(b6c.d(v0, b6c.b(v0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            f6c f6cVar = this.c;
            if (f6cVar != null) {
                paint = f6cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = j6c.h0;
            }
            canvas.drawLine(cm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
