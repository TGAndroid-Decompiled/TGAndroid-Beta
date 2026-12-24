package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class mp0 extends View {
    public final byte a = 0;
    public final nk2 b;

    public mp0(Activity activity) {
        super(activity);
        this.b = new nk2(bm.M(30.0f), bm.M(3.0f), p0c.v0(null, p0c.g5, false));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        nk2 nk2Var = this.b;
        switch (b) {
            case 0:
                nk2Var.setBounds(0, 0, getWidth(), getHeight());
                nk2Var.b(p0c.v0(null, p0c.g5, false));
                nk2Var.setAlpha(255);
                nk2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                return;
            default:
                int M = bm.M(1.0f);
                nk2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                nk2Var.draw(canvas);
                invalidate();
                return;
        }
    }

    public mp0(Context context) {
        super(context);
        this.b = new nk2(bm.M(36.0f), bm.M(2.0f), -13522392);
    }
}
