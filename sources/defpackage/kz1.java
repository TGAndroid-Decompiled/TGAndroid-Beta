package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class kz1 implements Runnable {
    public final fc7 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final fc7 d;
    public final TLRPC.User e;
    public final ChatActivityEnterView f;

    public kz1(ChatActivityEnterView chatActivityEnterView, fc7 fc7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, fc7 fc7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = fc7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = fc7Var2;
        this.e = user;
    }

    @Override
    public final void run() {
        int i;
        long i7;
        String G1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.J() <= bm.M(20.0f) && !chatActivityEnterView.U0()) {
            if (zv1Var != null) {
                int i2 = chatActivityEnterView.R;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = rtb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                fc7 fc7Var = this.d;
                if (fc7Var != null) {
                    i = fc7Var.k.id;
                } else {
                    i = 0;
                }
                if (zv1Var == null) {
                    i7 = 0;
                } else {
                    i7 = zv1Var.i7();
                }
                sdd b = sdd.b(i2, j, this.b, text, url, c ? 1 : 0, i, i7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.L1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.L1.P().l(b) != null) {
                    lq0 lq0Var = chatActivityEnterView.m0;
                    if (lq0Var != null) {
                        lq0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                TLRPC.User user = this.e;
                if (user == null) {
                    G1 = null;
                } else {
                    G1 = pk7.u1(chatActivityEnterView.R).G1(user.restriction_reason);
                }
                if (!TextUtils.isEmpty(G1)) {
                    pk7.u1(chatActivityEnterView.R);
                    pk7.i5(G1, zv1Var);
                    return;
                }
                by0 by0Var = new by0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                by0Var.m0 = chatActivityEnterView.D3;
                by0Var.x(zv1Var, b);
                by0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.N0(false);
        bm.x1(chatActivityEnterView);
        bm.h3(this, 150L);
    }
}
