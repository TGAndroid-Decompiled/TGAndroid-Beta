package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class i6c extends FrameLayout {
    public final ImageView a;
    public final p5b b;
    public final h8c c;
    public boolean d;

    public i6c(Context context, h8c h8cVar) {
        super(context);
        this.c = h8cVar;
        p5b p5bVar = new p5b(context);
        this.b = p5bVar;
        n9c.W(p5bVar, l8c.d5, h8cVar);
        p5bVar.setTextSize(16);
        p5bVar.setGravity(19);
        addView(p5bVar, mgf.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        n9c.s(imageView, l8c.w6, h8cVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, mgf.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = l8c.b5;
        int i2 = d8c.a;
        int v0 = l8c.v0(null, i, false);
        setBackground(d8c.d(v0, d8c.b(v0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            h8c h8cVar = this.c;
            if (h8cVar != null) {
                paint = h8cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = l8c.h0;
            }
            canvas.drawLine(cn.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
