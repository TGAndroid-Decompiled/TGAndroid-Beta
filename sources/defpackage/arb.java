package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class arb extends FrameLayout {
    public final ImageView a;
    public final dra b;
    public final ysb c;
    public boolean d;

    public arb(Context context, ysb ysbVar) {
        super(context);
        this.c = ysbVar;
        dra draVar = new dra(context);
        this.b = draVar;
        aub.W(draVar, ctb.j5, ysbVar);
        draVar.setTextSize(16);
        draVar.setGravity(19);
        addView(draVar, uxe.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        aub.s(imageView, ctb.C6, ysbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, uxe.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = ctb.h5;
        int i2 = usb.a;
        int w0 = ctb.w0(null, i, false);
        setBackground(usb.d(w0, usb.b(w0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            ysb ysbVar = this.c;
            if (ysbVar != null) {
                paint = ysbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = ctb.j0;
            }
            canvas.drawLine(gl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
