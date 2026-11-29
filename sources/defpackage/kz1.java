package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class kz1 implements Runnable {
    public final s67 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final s67 d;
    public final TLRPC.User e;
    public final ChatActivityEnterView f;

    public kz1(ChatActivityEnterView chatActivityEnterView, s67 s67Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, s67 s67Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = s67Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = s67Var2;
        this.e = user;
    }

    @Override
    public final void run() {
        int i;
        long k7;
        String F1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (chatActivityEnterView.b2.Q() <= hm.L(20.0f) && !chatActivityEnterView.V0()) {
            if (zv1Var != null) {
                int i2 = chatActivityEnterView.R;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = ekb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                s67 s67Var = this.d;
                if (s67Var != null) {
                    i = s67Var.k.id;
                } else {
                    i = 0;
                }
                if (zv1Var == null) {
                    k7 = 0;
                } else {
                    k7 = zv1Var.k7();
                }
                n2d b = n2d.b(i2, j, this.b, text, url, c ? 1 : 0, i, k7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null && launchActivity.O() != null && LaunchActivity.H1.O().l(b) != null) {
                    eq0 eq0Var = chatActivityEnterView.m0;
                    if (eq0Var != null) {
                        eq0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                TLRPC.User user = this.e;
                if (user == null) {
                    F1 = null;
                } else {
                    F1 = ye7.t1(chatActivityEnterView.R).F1(user.restriction_reason);
                }
                if (!TextUtils.isEmpty(F1)) {
                    ye7.t1(chatActivityEnterView.R);
                    ye7.g5(F1, zv1Var);
                    return;
                }
                wx0 wx0Var = new wx0(chatActivityEnterView.getContext(), chatActivityEnterView.K4);
                wx0Var.m0 = chatActivityEnterView.D3;
                wx0Var.x(zv1Var, b);
                wx0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.N0(false);
        hm.t1(chatActivityEnterView);
        hm.d3(this, 150L);
    }
}
