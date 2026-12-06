package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class rz1 implements Runnable {
    public final k97 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final k97 d;
    public final TLRPC.User e;
    public final ChatActivityEnterView f;

    public rz1(ChatActivityEnterView chatActivityEnterView, k97 k97Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, k97 k97Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = k97Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = k97Var2;
        this.e = user;
    }

    @Override
    public final void run() {
        int i;
        long j7;
        String E1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        gw1 gw1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.J() <= ul.M(20.0f) && !chatActivityEnterView.T0()) {
            if (gw1Var != null) {
                int i2 = chatActivityEnterView.R;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = vob.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                k97 k97Var = this.d;
                if (k97Var != null) {
                    i = k97Var.k.id;
                } else {
                    i = 0;
                }
                if (gw1Var == null) {
                    j7 = 0;
                } else {
                    j7 = gw1Var.j7();
                }
                t7d b = t7d.b(i2, j, this.b, text, url, c ? 1 : 0, i, j7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
                    hq0 hq0Var = chatActivityEnterView.m0;
                    if (hq0Var != null) {
                        hq0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                TLRPC.User user = this.e;
                if (user == null) {
                    E1 = null;
                } else {
                    E1 = qh7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
                }
                if (!TextUtils.isEmpty(E1)) {
                    qh7.s1(chatActivityEnterView.R);
                    qh7.g5(E1, gw1Var);
                    return;
                }
                ay0 ay0Var = new ay0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                ay0Var.m0 = chatActivityEnterView.D3;
                ay0Var.x(gw1Var, b);
                ay0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.M0(false);
        ul.v1(chatActivityEnterView);
        ul.f3(this, 150L);
    }
}
