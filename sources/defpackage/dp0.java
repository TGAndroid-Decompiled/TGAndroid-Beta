package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class dp0 extends View {
    public final byte a = 0;
    public final tj2 b;

    public dp0(Activity activity) {
        super(activity);
        this.b = new tj2(pl.M(30.0f), pl.M(3.0f), wtb.w0(null, wtb.m5, false));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        tj2 tj2Var = this.b;
        switch (b) {
            case 0:
                tj2Var.setBounds(0, 0, getWidth(), getHeight());
                tj2Var.b(wtb.w0(null, wtb.m5, false));
                tj2Var.setAlpha(255);
                tj2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                return;
            default:
                int M = pl.M(1.0f);
                tj2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                tj2Var.draw(canvas);
                invalidate();
                return;
        }
    }

    public dp0(Context context) {
        super(context);
        this.b = new tj2(pl.M(36.0f), pl.M(2.0f), -13522392);
    }
}
