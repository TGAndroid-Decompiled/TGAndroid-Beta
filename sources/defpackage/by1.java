package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class by1 extends p02 {
    public final ChatActivityEnterView G;

    public by1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity);
        this.G = chatActivityEnterView;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        ChatActivityEnterView chatActivityEnterView = this.G;
        Paint paint = chatActivityEnterView.F2;
        float[] fArr = chatActivityEnterView.c7;
        float[] fArr2 = chatActivityEnterView.b7;
        int i = ChatActivityEnterView.U7;
        if (chatActivityEnterView.r0()) {
            if (chatActivityEnterView.a7 == null) {
                gb9 gb9Var = new gb9(2131623977, bm.M(28.0f), bm.M(28.0f), false, null);
                chatActivityEnterView.a7 = gb9Var;
                gb9Var.F(true);
                chatActivityEnterView.a7.p0 = false;
                int I0 = chatActivityEnterView.I0(gyb.Pf);
                gb9 gb9Var2 = chatActivityEnterView.a7;
                gb9Var2.a0 = true;
                gb9Var2.M(I0, "Cup Grey");
                chatActivityEnterView.a7.M(I0, "Box_Grey 2");
                chatActivityEnterView.a7.M(I0, "Box Grey");
                chatActivityEnterView.a7.j();
                chatActivityEnterView.a7.N(this);
                chatActivityEnterView.a7.P(true, 0.0f);
            }
            gb9 gb9Var3 = chatActivityEnterView.a7;
            float width = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            float f2 = 1.0f;
            if (getScaleX() != 0.0f) {
                f = getScaleX();
            } else {
                f = 1.0f;
            }
            if (getScaleY() != 0.0f) {
                f2 = getScaleY();
            }
            if (chatActivityEnterView.l0(chatActivityEnterView.a2, fArr2) && chatActivityEnterView.l0(this, fArr)) {
                width = ds1.y(fArr2[0], fArr[0], f, width);
            }
            float M = bm.M(14.0f) / f;
            float M2 = bm.M(14.0f) / f2;
            gb9Var3.setBounds(Math.round(width - M), Math.round(height - M2), Math.round(width + M), Math.round(height + M2));
            gb9Var3.draw(canvas);
            return;
        }
        super.onDraw(canvas);
        if (getTag() != null && chatActivityEnterView.e2 != null && !chatActivityEnterView.X0 && !this.x && !sy6.d0(chatActivityEnterView.R).v0[0].isEmpty() && paint != null) {
            canvas.drawCircle(bm.M(9.0f) + (getWidth() / 2), (getHeight() / 2) - bm.M(8.0f), bm.M(5.0f), paint);
        }
    }
}
