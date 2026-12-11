package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class gub extends FrameLayout {
    public final ImageView a;
    public final kua b;
    public final ewb c;
    public boolean d;

    public gub(Context context, ewb ewbVar) {
        super(context);
        this.c = ewbVar;
        kua kuaVar = new kua(context);
        this.b = kuaVar;
        hxb.W(kuaVar, jwb.j5, ewbVar);
        kuaVar.setTextSize(16);
        kuaVar.setGravity(19);
        addView(kuaVar, b1f.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        hxb.s(imageView, jwb.C6, ewbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, b1f.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = jwb.h5;
        int i2 = awb.a;
        int x0 = jwb.x0(null, i, false);
        setBackground(awb.d(x0, awb.b(x0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            ewb ewbVar = this.c;
            if (ewbVar != null) {
                paint = ewbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = jwb.j0;
            }
            canvas.drawLine(am.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
