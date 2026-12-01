package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class crb extends FrameLayout {
    public final ImageView a;
    public final era b;
    public final atb c;
    public boolean d;

    public crb(Context context, atb atbVar) {
        super(context);
        this.c = atbVar;
        era eraVar = new era(context);
        this.b = eraVar;
        cub.W(eraVar, etb.j5, atbVar);
        eraVar.setTextSize(16);
        eraVar.setGravity(19);
        addView(eraVar, vxe.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        cub.s(imageView, etb.C6, atbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, vxe.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = etb.h5;
        int i2 = wsb.a;
        int w0 = etb.w0(null, i, false);
        setBackground(wsb.d(w0, wsb.b(w0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            atb atbVar = this.c;
            if (atbVar != null) {
                paint = atbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = etb.j0;
            }
            canvas.drawLine(gl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
