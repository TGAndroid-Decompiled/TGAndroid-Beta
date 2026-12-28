package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class mz1 implements Runnable {
    public final xa7 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final xa7 d;
    public final qzc e;
    public final ChatActivityEnterView f;

    public mz1(ChatActivityEnterView chatActivityEnterView, xa7 xa7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, xa7 xa7Var2, qzc qzcVar) {
        this.f = chatActivityEnterView;
        this.a = xa7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = xa7Var2;
        this.e = qzcVar;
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
                boolean c = njd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                xa7 xa7Var = this.d;
                if (xa7Var != null) {
                    i = xa7Var.k.id;
                } else {
                    i = 0;
                }
                if (yv1Var == null) {
                    t7 = 0;
                } else {
                    t7 = yv1Var.t7();
                }
                zwf b = zwf.b(i2, j, this.b, text, url, c ? 1 : 0, i, t7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().m(b) != null) {
                    ar0 ar0Var = chatActivityEnterView.p0;
                    if (ar0Var != null) {
                        ar0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                qzc qzcVar = this.e;
                if (qzcVar == null) {
                    I1 = null;
                } else {
                    I1 = gj7.w1(chatActivityEnterView.U).I1(qzcVar.restriction_reason);
                }
                if (!TextUtils.isEmpty(I1)) {
                    gj7.w1(chatActivityEnterView.U);
                    gj7.m5(I1, yv1Var);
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
