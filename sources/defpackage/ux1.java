package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ux1 extends h02 {
    public final ChatActivityEnterView G;

    public ux1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity);
        this.G = chatActivityEnterView;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        ChatActivityEnterView chatActivityEnterView = this.G;
        Paint paint = chatActivityEnterView.F2;
        float[] fArr = chatActivityEnterView.f7;
        float[] fArr2 = chatActivityEnterView.e7;
        int i = ChatActivityEnterView.f8;
        if (chatActivityEnterView.r0()) {
            if (chatActivityEnterView.d7 == null) {
                q49 q49Var = new q49(2131623977, hm.L(28.0f), hm.L(28.0f), false, null);
                chatActivityEnterView.d7 = q49Var;
                q49Var.E(true);
                chatActivityEnterView.d7.p0 = false;
                int J0 = chatActivityEnterView.J0(brb.Vf);
                q49 q49Var2 = chatActivityEnterView.d7;
                q49Var2.a0 = true;
                q49Var2.L(J0, "Cup Grey");
                chatActivityEnterView.d7.L(J0, "Box_Grey 2");
                chatActivityEnterView.d7.L(J0, "Box Grey");
                chatActivityEnterView.d7.j();
                chatActivityEnterView.d7.M(this);
                chatActivityEnterView.d7.O(true, 0.0f);
            }
            q49 q49Var3 = chatActivityEnterView.d7;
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
                width = bq1.z(fArr2[0], fArr[0], f, width);
            }
            float L = hm.L(14.0f) / f;
            float L2 = hm.L(14.0f) / f2;
            q49Var3.setBounds(Math.round(width - L), Math.round(height - L2), Math.round(width + L), Math.round(height + L2));
            q49Var3.draw(canvas);
            return;
        }
        super.onDraw(canvas);
        if (getTag() != null && chatActivityEnterView.e2 != null && !chatActivityEnterView.X0 && !this.x && !iu6.d0(chatActivityEnterView.R).v0[0].isEmpty() && paint != null) {
            canvas.drawCircle(hm.L(9.0f) + (getWidth() / 2), (getHeight() / 2) - hm.L(8.0f), hm.L(5.0f), paint);
        }
    }
}
