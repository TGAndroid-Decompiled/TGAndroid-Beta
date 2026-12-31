package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class vp0 extends View {
    public final byte a = 0;
    public final mi2 b;

    public vp0(Activity activity) {
        super(activity);
        this.b = new mi2(pm.M(30.0f), pm.M(3.0f), ave.v0(null, ave.g5, false));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        mi2 mi2Var = this.b;
        switch (b) {
            case 0:
                mi2Var.setBounds(0, 0, getWidth(), getHeight());
                mi2Var.b(ave.v0(null, ave.g5, false));
                mi2Var.setAlpha(255);
                mi2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                return;
            default:
                int M = pm.M(1.0f);
                mi2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                mi2Var.draw(canvas);
                invalidate();
                return;
        }
    }

    public vp0(Context context) {
        super(context);
        this.b = new mi2(pm.M(36.0f), pm.M(2.0f), -13522392);
    }
}
