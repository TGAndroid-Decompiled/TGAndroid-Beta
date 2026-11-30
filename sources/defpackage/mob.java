package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class mob extends FrameLayout {
    public final ImageView a;
    public final qoa b;
    public final kqb c;
    public boolean d;

    public mob(Context context, kqb kqbVar) {
        super(context);
        this.c = kqbVar;
        qoa qoaVar = new qoa(context);
        this.b = qoaVar;
        nrb.W(qoaVar, pqb.j5, kqbVar);
        qoaVar.setTextSize(16);
        qoaVar.setGravity(19);
        addView(qoaVar, que.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        nrb.s(imageView, pqb.C6, kqbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, que.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = pqb.h5;
        int i2 = gqb.a;
        int w0 = pqb.w0(null, i, false);
        setBackground(gqb.d(w0, gqb.b(w0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            kqb kqbVar = this.c;
            if (kqbVar != null) {
                paint = kqbVar.d("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = pqb.j0;
            }
            canvas.drawLine(gl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
