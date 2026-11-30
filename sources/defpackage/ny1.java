package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class ny1 implements Runnable {
    public final y57 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final y57 d;
    public final TLRPC.User e;
    public final ChatActivityEnterView f;

    public ny1(ChatActivityEnterView chatActivityEnterView, y57 y57Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, y57 y57Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = y57Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = y57Var2;
        this.e = user;
    }

    @Override
    public final void run() {
        int i;
        long j7;
        String E1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        cv1 cv1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.Q() <= gl.M(20.0f) && !chatActivityEnterView.U0()) {
            if (cv1Var != null) {
                int i2 = chatActivityEnterView.R;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = ujb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                y57 y57Var = this.d;
                if (y57Var != null) {
                    i = y57Var.k.id;
                } else {
                    i = 0;
                }
                if (cv1Var == null) {
                    j7 = 0;
                } else {
                    j7 = cv1Var.j7();
                }
                d2d b = d2d.b(i2, j, this.b, text, url, c ? 1 : 0, i, j7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
                    ep0 ep0Var = chatActivityEnterView.m0;
                    if (ep0Var != null) {
                        ep0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                TLRPC.User user = this.e;
                if (user == null) {
                    E1 = null;
                } else {
                    E1 = ce7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
                }
                if (!TextUtils.isEmpty(E1)) {
                    ce7.s1(chatActivityEnterView.R);
                    ce7.f5(E1, cv1Var);
                    return;
                }
                xw0 xw0Var = new xw0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                xw0Var.m0 = chatActivityEnterView.D3;
                xw0Var.x(cv1Var, b);
                xw0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.N0(false);
        gl.u1(chatActivityEnterView);
        gl.e3(this, 150L);
    }
}
