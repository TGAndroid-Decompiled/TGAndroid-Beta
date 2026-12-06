package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ptb extends FrameLayout {
    public final ImageView a;
    public final tta b;
    public final nvb c;
    public boolean d;

    public ptb(Context context, nvb nvbVar) {
        super(context);
        this.c = nvbVar;
        tta ttaVar = new tta(context);
        this.b = ttaVar;
        qwb.W(ttaVar, svb.j5, nvbVar);
        ttaVar.setTextSize(16);
        ttaVar.setGravity(19);
        addView(ttaVar, n0f.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        qwb.s(imageView, svb.C6, nvbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, n0f.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = svb.h5;
        int i2 = jvb.a;
        int x0 = svb.x0(null, i, false);
        setBackground(jvb.d(x0, jvb.b(x0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            nvb nvbVar = this.c;
            if (nvbVar != null) {
                paint = nvbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = svb.j0;
            }
            canvas.drawLine(ul.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
