package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class dr0 extends View {
    public final byte a = 0;
    public final rm2 b;

    public dr0(Activity activity) {
        super(activity);
        this.b = new rm2(cn.M(30.0f), cn.M(3.0f), d7c.v0(null, d7c.g5, false));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        rm2 rm2Var = this.b;
        switch (b) {
            case 0:
                rm2Var.setBounds(0, 0, getWidth(), getHeight());
                rm2Var.b(d7c.v0(null, d7c.g5, false));
                rm2Var.setAlpha(255);
                rm2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                return;
            default:
                int M = cn.M(1.0f);
                rm2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                rm2Var.draw(canvas);
                invalidate();
                return;
        }
    }

    public dr0(Context context) {
        super(context);
        this.b = new rm2(cn.M(36.0f), cn.M(2.0f), -13522392);
    }
}
