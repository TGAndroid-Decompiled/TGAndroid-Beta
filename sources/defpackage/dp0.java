package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class dp0 extends View {
    public final byte a = 0;
    public final sj2 b;

    public dp0(Activity activity) {
        super(activity);
        this.b = new sj2(pl.M(30.0f), pl.M(3.0f), lvb.w0(null, lvb.m5, false));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        sj2 sj2Var = this.b;
        switch (b) {
            case 0:
                sj2Var.setBounds(0, 0, getWidth(), getHeight());
                sj2Var.b(lvb.w0(null, lvb.m5, false));
                sj2Var.setAlpha(255);
                sj2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                return;
            default:
                int M = pl.M(1.0f);
                sj2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                sj2Var.draw(canvas);
                invalidate();
                return;
        }
    }

    public dp0(Context context) {
        super(context);
        this.b = new sj2(pl.M(36.0f), pl.M(2.0f), -13522392);
    }
}
