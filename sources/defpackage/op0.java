package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class op0 extends View {
    public final byte a = 0;
    public final bk2 b;

    public op0(Activity activity) {
        super(activity);
        this.b = new bk2(am.M(30.0f), am.M(3.0f), jwb.x0(null, jwb.m5, false));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        bk2 bk2Var = this.b;
        switch (b) {
            case 0:
                bk2Var.setBounds(0, 0, getWidth(), getHeight());
                bk2Var.b(jwb.x0(null, jwb.m5, false));
                bk2Var.setAlpha(255);
                bk2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                return;
            default:
                int M = am.M(1.0f);
                bk2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                bk2Var.draw(canvas);
                invalidate();
                return;
        }
    }

    public op0(Context context) {
        super(context);
        this.b = new bk2(am.M(36.0f), am.M(2.0f), -13522392);
    }
}
