package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class dwb extends FrameLayout {
    public final ImageView a;
    public final wva b;
    public final ayb c;
    public boolean d;

    public dwb(Context context, ayb aybVar) {
        super(context);
        this.c = aybVar;
        wva wvaVar = new wva(context);
        this.b = wvaVar;
        gzb.W(wvaVar, eyb.d5, aybVar);
        wvaVar.setTextSize(16);
        wvaVar.setGravity(19);
        addView(wvaVar, j3f.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        gzb.s(imageView, eyb.w6, aybVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, j3f.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = eyb.b5;
        int i2 = wxb.a;
        int v0 = eyb.v0(null, i, false);
        setBackground(wxb.d(v0, wxb.b(v0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            ayb aybVar = this.c;
            if (aybVar != null) {
                paint = aybVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = eyb.h0;
            }
            canvas.drawLine(bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
