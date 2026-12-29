package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class dq0 extends View {
    public final byte a = 0;
    public final yj2 b;

    public dq0(Activity activity) {
        super(activity);
        this.b = new yj2(nm.M(30.0f), nm.M(3.0f), yle.v0(null, yle.g5, false));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        yj2 yj2Var = this.b;
        switch (b) {
            case 0:
                yj2Var.setBounds(0, 0, getWidth(), getHeight());
                yj2Var.b(yle.v0(null, yle.g5, false));
                yj2Var.setAlpha(255);
                yj2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                return;
            default:
                int M = nm.M(1.0f);
                yj2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                yj2Var.draw(canvas);
                invalidate();
                return;
        }
    }

    public dq0(Context context) {
        super(context);
        this.b = new yj2(nm.M(36.0f), nm.M(2.0f), -13522392);
    }
}
