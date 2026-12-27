package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class h12 implements Runnable {
    public final vh7 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final vh7 d;
    public final TLRPC.User e;
    public final ChatActivityEnterView f;

    public h12(ChatActivityEnterView chatActivityEnterView, vh7 vh7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, vh7 vh7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = vh7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = vh7Var2;
        this.e = user;
    }

    @Override
    public final void run() {
        int i;
        long t7;
        String I1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        rx1 rx1Var = chatActivityEnterView.H3;
        if (chatActivityEnterView.e2.J() <= an.M(20.0f) && !chatActivityEnterView.Z0()) {
            if (rx1Var != null) {
                int i2 = chatActivityEnterView.U;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = erc.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                vh7 vh7Var = this.d;
                if (vh7Var != null) {
                    i = vh7Var.k.id;
                } else {
                    i = 0;
                }
                if (rx1Var == null) {
                    t7 = 0;
                } else {
                    t7 = rx1Var.t7();
                }
                o6f b = o6f.b(i2, j, this.b, text, url, c ? 1 : 0, i, t7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().l(b) != null) {
                    yr0 yr0Var = chatActivityEnterView.p0;
                    if (yr0Var != null) {
                        yr0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                TLRPC.User user = this.e;
                if (user == null) {
                    I1 = null;
                } else {
                    I1 = kq7.w1(chatActivityEnterView.U).I1(user.restriction_reason);
                }
                if (!TextUtils.isEmpty(I1)) {
                    kq7.w1(chatActivityEnterView.U);
                    kq7.m5(I1, rx1Var);
                    return;
                }
                nz0 nz0Var = new nz0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                nz0Var.p0 = chatActivityEnterView.G3;
                nz0Var.x(rx1Var, b);
                nz0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.Q0(false);
        an.x1(chatActivityEnterView);
        an.i3(this, 150L);
    }
}
