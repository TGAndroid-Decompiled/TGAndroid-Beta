package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class fwb extends FrameLayout {
    public final ImageView a;
    public final yva b;
    public final cyb c;
    public boolean d;

    public fwb(Context context, cyb cybVar) {
        super(context);
        this.c = cybVar;
        yva yvaVar = new yva(context);
        this.b = yvaVar;
        izb.W(yvaVar, gyb.d5, cybVar);
        yvaVar.setTextSize(16);
        yvaVar.setGravity(19);
        addView(yvaVar, l3f.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        izb.s(imageView, gyb.w6, cybVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, l3f.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = gyb.b5;
        int i2 = yxb.a;
        int v0 = gyb.v0(null, i, false);
        setBackground(yxb.d(v0, yxb.b(v0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            cyb cybVar = this.c;
            if (cybVar != null) {
                paint = cybVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = gyb.h0;
            }
            canvas.drawLine(bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
