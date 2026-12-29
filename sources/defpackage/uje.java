package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class uje extends FrameLayout {
    public final ImageView a;
    public final bwa b;
    public final ule c;
    public boolean d;

    public uje(Context context, ule uleVar) {
        super(context);
        this.c = uleVar;
        bwa bwaVar = new bwa(context);
        this.b = bwaVar;
        ane.W(bwaVar, yle.d5, uleVar);
        bwaVar.setTextSize(16);
        bwaVar.setGravity(19);
        addView(bwaVar, euh.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        ane.s(imageView, yle.w6, uleVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, euh.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = yle.b5;
        int i2 = qle.a;
        int v0 = yle.v0(null, i, false);
        setBackground(qle.d(v0, qle.b(v0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            ule uleVar = this.c;
            if (uleVar != null) {
                paint = uleVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = yle.h0;
            }
            canvas.drawLine(nm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
