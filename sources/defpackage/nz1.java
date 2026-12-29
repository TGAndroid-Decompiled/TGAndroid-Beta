package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class nz1 implements Runnable {
    public final dc7 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final dc7 d;
    public final k2d e;
    public final ChatActivityEnterView f;

    public nz1(ChatActivityEnterView chatActivityEnterView, dc7 dc7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, dc7 dc7Var2, k2d k2dVar) {
        this.f = chatActivityEnterView;
        this.a = dc7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = dc7Var2;
        this.e = k2dVar;
    }

    @Override
    public final void run() {
        int i;
        long t7;
        String I1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        yv1 yv1Var = chatActivityEnterView.H3;
        if (chatActivityEnterView.e2.J() <= nm.M(20.0f) && !chatActivityEnterView.Z0()) {
            if (yv1Var != null) {
                int i2 = chatActivityEnterView.U;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = hmd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                dc7 dc7Var = this.d;
                if (dc7Var != null) {
                    i = dc7Var.k.id;
                } else {
                    i = 0;
                }
                if (yv1Var == null) {
                    t7 = 0;
                } else {
                    t7 = yv1Var.t7();
                }
                t0g b = t0g.b(i2, j, this.b, text, url, c ? 1 : 0, i, t7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().m(b) != null) {
                    ar0 ar0Var = chatActivityEnterView.p0;
                    if (ar0Var != null) {
                        ar0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                k2d k2dVar = this.e;
                if (k2dVar == null) {
                    I1 = null;
                } else {
                    I1 = mk7.w1(chatActivityEnterView.U).I1(k2dVar.restriction_reason);
                }
                if (!TextUtils.isEmpty(I1)) {
                    mk7.w1(chatActivityEnterView.U);
                    mk7.k5(I1, yv1Var);
                    return;
                }
                ny0 ny0Var = new ny0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                ny0Var.p0 = chatActivityEnterView.G3;
                ny0Var.x(yv1Var, b);
                ny0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.Q0(false);
        nm.x1(chatActivityEnterView);
        nm.i3(this, 150L);
    }
}
