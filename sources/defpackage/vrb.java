package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class vrb extends FrameLayout {
    public final ImageView a;
    public final ura b;
    public final stb c;
    public boolean d;

    public vrb(Context context, stb stbVar) {
        super(context);
        this.c = stbVar;
        ura uraVar = new ura(context);
        this.b = uraVar;
        vub.W(uraVar, xtb.j5, stbVar);
        uraVar.setTextSize(16);
        uraVar.setGravity(19);
        addView(uraVar, tye.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        vub.s(imageView, xtb.C6, stbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, tye.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = xtb.h5;
        int i2 = otb.a;
        int w0 = xtb.w0(null, i, false);
        setBackground(otb.d(w0, otb.b(w0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            stb stbVar = this.c;
            if (stbVar != null) {
                paint = stbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = xtb.j0;
            }
            canvas.drawLine(ol.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
