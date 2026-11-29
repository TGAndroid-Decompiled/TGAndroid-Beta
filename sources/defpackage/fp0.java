package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class fp0 extends View {
    public final byte a = 0;
    public final kj2 b;

    public fp0(Activity activity) {
        super(activity);
        this.b = new kj2(hm.L(30.0f), hm.L(3.0f), brb.w0(null, brb.m5, false));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        kj2 kj2Var = this.b;
        switch (b) {
            case 0:
                kj2Var.setBounds(0, 0, getWidth(), getHeight());
                kj2Var.b(brb.w0(null, brb.m5, false));
                kj2Var.setAlpha(255);
                kj2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                return;
            default:
                int L = hm.L(1.0f);
                kj2Var.setBounds(L, L, (getWidth() - L) - L, (getHeight() - L) - L);
                kj2Var.draw(canvas);
                invalidate();
                return;
        }
    }

    public fp0(Context context) {
        super(context);
        this.b = new kj2(hm.L(36.0f), hm.L(2.0f), -13522392);
    }
}
