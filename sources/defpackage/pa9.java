package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class pa9 extends FrameLayout implements ptb {
    public final af0 a;
    public final wv b;
    public final Paint c;
    public TLRPC.Chat d;
    public final oc0 e;

    public pa9(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new oc0((stb) null);
        af0 af0Var = new af0(getContext());
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(30.0f));
        wv wvVar = new wv(context);
        Paint paint2 = new Paint(1);
        wvVar.b = paint2;
        wvVar.c = wvVar.getContext().getDrawable(2131231939);
        int i = xtb.h5;
        paint2.setColor(xtb.w0(null, i, false));
        this.b = wvVar;
        wvVar.setAlpha(0.0f);
        addView(af0Var, tye.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(wvVar, tye.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(xtb.w0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - ol.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        this.c.setColor(xtb.w0(null, xtb.h5, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
