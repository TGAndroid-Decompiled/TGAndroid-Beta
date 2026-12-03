package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class nz1 implements Runnable {
    public final u87 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final u87 d;
    public final TLRPC.User e;
    public final ChatActivityEnterView f;

    public nz1(ChatActivityEnterView chatActivityEnterView, u87 u87Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, u87 u87Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = u87Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = u87Var2;
        this.e = user;
    }

    @Override
    public final void run() {
        int i;
        long j7;
        String E1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        cw1 cw1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.R() <= pl.M(20.0f) && !chatActivityEnterView.T0()) {
            if (cw1Var != null) {
                int i2 = chatActivityEnterView.R;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = anb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                u87 u87Var = this.d;
                if (u87Var != null) {
                    i = u87Var.k.id;
                } else {
                    i = 0;
                }
                if (cw1Var == null) {
                    j7 = 0;
                } else {
                    j7 = cw1Var.j7();
                }
                x5d b = x5d.b(i2, j, this.b, text, url, c ? 1 : 0, i, j7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
                    cq0 cq0Var = chatActivityEnterView.m0;
                    if (cq0Var != null) {
                        cq0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                TLRPC.User user = this.e;
                if (user == null) {
                    E1 = null;
                } else {
                    E1 = ah7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
                }
                if (!TextUtils.isEmpty(E1)) {
                    ah7.s1(chatActivityEnterView.R);
                    ah7.g5(E1, cw1Var);
                    return;
                }
                vx0 vx0Var = new vx0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                vx0Var.m0 = chatActivityEnterView.D3;
                vx0Var.x(cw1Var, b);
                vx0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.M0(false);
        pl.v1(chatActivityEnterView);
        pl.f3(this, 150L);
    }
}
