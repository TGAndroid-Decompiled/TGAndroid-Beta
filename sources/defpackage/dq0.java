package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class dq0 extends View {
    public final byte a = 0;
    public final xj2 b;

    public dq0(Activity activity) {
        super(activity);
        this.b = new xj2(nm.M(30.0f), nm.M(3.0f), aje.v0(null, aje.g5, false));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        xj2 xj2Var = this.b;
        switch (b) {
            case 0:
                xj2Var.setBounds(0, 0, getWidth(), getHeight());
                xj2Var.b(aje.v0(null, aje.g5, false));
                xj2Var.setAlpha(255);
                xj2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                return;
            default:
                int M = nm.M(1.0f);
                xj2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                xj2Var.draw(canvas);
                invalidate();
                return;
        }
    }

    public dq0(Context context) {
        super(context);
        this.b = new xj2(nm.M(36.0f), nm.M(2.0f), -13522392);
    }
}
