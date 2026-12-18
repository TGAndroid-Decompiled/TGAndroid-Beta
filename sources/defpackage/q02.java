package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class q02 implements Runnable {
    public final ug7 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final ug7 d;
    public final TLRPC.User e;
    public final ChatActivityEnterView f;

    public q02(ChatActivityEnterView chatActivityEnterView, ug7 ug7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ug7 ug7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = ug7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = ug7Var2;
        this.e = user;
    }

    @Override
    public final void run() {
        int i;
        long p7;
        String E1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        zw1 zw1Var = chatActivityEnterView.H3;
        if (chatActivityEnterView.e2.J() <= cm.M(20.0f) && !chatActivityEnterView.W0()) {
            if (zw1Var != null) {
                int i2 = chatActivityEnterView.U;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = nzb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                ug7 ug7Var = this.d;
                if (ug7Var != null) {
                    i = ug7Var.k.id;
                } else {
                    i = 0;
                }
                if (zw1Var == null) {
                    p7 = 0;
                } else {
                    p7 = zw1Var.p7();
                }
                tkd b = tkd.b(i2, j, this.b, text, url, c ? 1 : 0, i, p7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.L1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.L1.O().l(b) != null) {
                    dr0 dr0Var = chatActivityEnterView.p0;
                    if (dr0Var != null) {
                        dr0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                TLRPC.User user = this.e;
                if (user == null) {
                    E1 = null;
                } else {
                    E1 = ep7.s1(chatActivityEnterView.U).E1(user.restriction_reason);
                }
                if (!TextUtils.isEmpty(E1)) {
                    ep7.s1(chatActivityEnterView.U);
                    ep7.g5(E1, zw1Var);
                    return;
                }
                ty0 ty0Var = new ty0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                ty0Var.p0 = chatActivityEnterView.G3;
                ty0Var.x(zw1Var, b);
                ty0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.P0(false);
        cm.w1(chatActivityEnterView);
        cm.g3(this, 150L);
    }
}
