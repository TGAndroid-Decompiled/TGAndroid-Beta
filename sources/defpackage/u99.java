package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class u99 extends FrameLayout implements ssb {
    public final ne0 a;
    public final jv b;
    public final Paint c;
    public TLRPC.Chat d;
    public final bc0 e;

    public u99(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.e = new bc0((vsb) null);
        ne0 ne0Var = new ne0(getContext());
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(30.0f));
        jv jvVar = new jv(context);
        Paint paint2 = new Paint(1);
        jvVar.b = paint2;
        jvVar.c = jvVar.getContext().getDrawable(2131231939);
        int i = zsb.h5;
        paint2.setColor(zsb.w0(null, i, false));
        this.b = jvVar;
        jvVar.setAlpha(0.0f);
        addView(ne0Var, rxe.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(jvVar, rxe.d(28, 28.0f, 85, 0.0f, 0.0f, 0.0f, 3.0f));
        paint.setColor(zsb.w0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - gl.M(2.0f), this.c);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        this.c.setColor(zsb.w0(null, zsb.h5, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
