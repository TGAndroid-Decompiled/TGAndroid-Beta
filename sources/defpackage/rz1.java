package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class rz1 implements Runnable {
    public final ab7 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final ab7 d;
    public final TLRPC.User e;
    public final ChatActivityEnterView f;

    public rz1(ChatActivityEnterView chatActivityEnterView, ab7 ab7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ab7 ab7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = ab7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = ab7Var2;
        this.e = user;
    }

    @Override
    public final void run() {
        int i;
        long i7;
        String E1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        gw1 gw1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.J() <= bm.M(20.0f) && !chatActivityEnterView.T0()) {
            if (gw1Var != null) {
                int i2 = chatActivityEnterView.R;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = frb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                ab7 ab7Var = this.d;
                if (ab7Var != null) {
                    i = ab7Var.k.id;
                } else {
                    i = 0;
                }
                if (gw1Var == null) {
                    i7 = 0;
                } else {
                    i7 = gw1Var.i7();
                }
                iad b = iad.b(i2, j, this.b, text, url, c ? 1 : 0, i, i7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.I1.O().l(b) != null) {
                    nq0 nq0Var = chatActivityEnterView.m0;
                    if (nq0Var != null) {
                        nq0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                TLRPC.User user = this.e;
                if (user == null) {
                    E1 = null;
                } else {
                    E1 = lj7.s1(chatActivityEnterView.R).E1(user.restriction_reason);
                }
                if (!TextUtils.isEmpty(E1)) {
                    lj7.s1(chatActivityEnterView.R);
                    lj7.g5(E1, gw1Var);
                    return;
                }
                fy0 fy0Var = new fy0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                fy0Var.m0 = chatActivityEnterView.D3;
                fy0Var.x(gw1Var, b);
                fy0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.M0(false);
        bm.w1(chatActivityEnterView);
        bm.g3(this, 150L);
    }
}
