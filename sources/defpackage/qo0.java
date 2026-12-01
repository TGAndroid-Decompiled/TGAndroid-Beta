package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class qo0 extends View {
    public final byte a = 0;
    public final fj2 b;

    public qo0(Activity activity) {
        super(activity);
        this.b = new fj2(gl.M(30.0f), gl.M(3.0f), etb.w0(null, etb.m5, false));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        fj2 fj2Var = this.b;
        switch (b) {
            case 0:
                fj2Var.setBounds(0, 0, getWidth(), getHeight());
                fj2Var.b(etb.w0(null, etb.m5, false));
                fj2Var.setAlpha(255);
                fj2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                return;
            default:
                int M = gl.M(1.0f);
                fj2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                fj2Var.draw(canvas);
                invalidate();
                return;
        }
    }

    public qo0(Context context) {
        super(context);
        this.b = new fj2(gl.M(36.0f), gl.M(2.0f), -13522392);
    }
}
