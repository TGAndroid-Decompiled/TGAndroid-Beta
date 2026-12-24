package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class er0 extends View {
    public final byte a = 0;
    public final tm2 b;

    public er0(Activity activity) {
        super(activity);
        this.b = new tm2(cn.M(30.0f), cn.M(3.0f), l8c.v0(null, l8c.g5, false));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        tm2 tm2Var = this.b;
        switch (b) {
            case 0:
                tm2Var.setBounds(0, 0, getWidth(), getHeight());
                tm2Var.b(l8c.v0(null, l8c.g5, false));
                tm2Var.setAlpha(255);
                tm2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                return;
            default:
                int M = cn.M(1.0f);
                tm2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                tm2Var.draw(canvas);
                invalidate();
                return;
        }
    }

    public er0(Context context) {
        super(context);
        this.b = new tm2(cn.M(36.0f), cn.M(2.0f), -13522392);
    }
}
