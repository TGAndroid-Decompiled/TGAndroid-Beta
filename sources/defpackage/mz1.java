package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class mz1 implements Runnable {
    public final s87 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final s87 d;
    public final TLRPC.User e;
    public final ChatActivityEnterView f;

    public mz1(ChatActivityEnterView chatActivityEnterView, s87 s87Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, s87 s87Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = s87Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = s87Var2;
        this.e = user;
    }

    @Override
    public final void run() {
        int i;
        long j7;
        String E1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        bw1 bw1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.R() <= ol.M(20.0f) && !chatActivityEnterView.U0()) {
            if (bw1Var != null) {
                int i2 = chatActivityEnterView.R;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = zmb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                s87 s87Var = this.d;
                if (s87Var != null) {
                    i = s87Var.k.id;
                } else {
                    i = 0;
                }
                if (bw1Var == null) {
                    j7 = 0;
                } else {
                    j7 = bw1Var.j7();
                }
                w5d b = w5d.b(i2, j, this.b, text, url, c ? 1 : 0, i, j7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
                    bq0 bq0Var = chatActivityEnterView.m0;
                    if (bq0Var != null) {
                        bq0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                TLRPC.User user = this.e;
                if (user == null) {
                    E1 = null;
                } else {
                    E1 = yg7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
                }
                if (!TextUtils.isEmpty(E1)) {
                    yg7.s1(chatActivityEnterView.R);
                    yg7.e5(E1, bw1Var);
                    return;
                }
                ux0 ux0Var = new ux0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                ux0Var.m0 = chatActivityEnterView.D3;
                ux0Var.x(bw1Var, b);
                ux0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.N0(false);
        ol.u1(chatActivityEnterView);
        ol.e3(this, 150L);
    }
}
