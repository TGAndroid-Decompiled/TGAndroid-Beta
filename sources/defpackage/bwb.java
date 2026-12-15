package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class bwb extends FrameLayout {
    public final ImageView a;
    public final vva b;
    public final yxb c;
    public boolean d;

    public bwb(Context context, yxb yxbVar) {
        super(context);
        this.c = yxbVar;
        vva vvaVar = new vva(context);
        this.b = vvaVar;
        ezb.W(vvaVar, cyb.d5, yxbVar);
        vvaVar.setTextSize(16);
        vvaVar.setGravity(19);
        addView(vvaVar, h3f.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        ezb.s(imageView, cyb.w6, yxbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, h3f.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = cyb.b5;
        int i2 = uxb.a;
        int v0 = cyb.v0(null, i, false);
        setBackground(uxb.d(v0, uxb.b(v0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            yxb yxbVar = this.c;
            if (yxbVar != null) {
                paint = yxbVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = cyb.h0;
            }
            canvas.drawLine(bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
