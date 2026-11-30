package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class fo0 extends View {
    public final byte a = 0;
    public final li2 b;

    public fo0(Activity activity) {
        super(activity);
        this.b = new li2(gl.M(30.0f), gl.M(3.0f), pqb.w0(null, pqb.m5, false));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        li2 li2Var = this.b;
        switch (b) {
            case 0:
                li2Var.setBounds(0, 0, getWidth(), getHeight());
                li2Var.b(pqb.w0(null, pqb.m5, false));
                li2Var.setAlpha(255);
                li2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                return;
            default:
                int M = gl.M(1.0f);
                li2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                li2Var.draw(canvas);
                invalidate();
                return;
        }
    }

    public fo0(Context context) {
        super(context);
        this.b = new li2(gl.M(36.0f), gl.M(2.0f), -13522392);
    }
}
