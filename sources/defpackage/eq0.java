package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class eq0 extends View {
    public final byte a = 0;
    public final ql2 b;

    public eq0(Activity activity) {
        super(activity);
        this.b = new ql2(cm.M(30.0f), cm.M(3.0f), j6c.v0(null, j6c.g5, false));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        ql2 ql2Var = this.b;
        switch (b) {
            case 0:
                ql2Var.setBounds(0, 0, getWidth(), getHeight());
                ql2Var.b(j6c.v0(null, j6c.g5, false));
                ql2Var.setAlpha(255);
                ql2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                return;
            default:
                int M = cm.M(1.0f);
                ql2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                ql2Var.draw(canvas);
                invalidate();
                return;
        }
    }

    public eq0(Context context) {
        super(context);
        this.b = new ql2(cm.M(36.0f), cm.M(2.0f), -13522392);
    }
}
