package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class o12 implements Runnable {
    public final fi7 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final fi7 d;
    public final TLRPC.User e;
    public final ChatActivityEnterView f;

    public o12(ChatActivityEnterView chatActivityEnterView, fi7 fi7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, fi7 fi7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = fi7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = fi7Var2;
        this.e = user;
    }

    @Override
    public final void run() {
        int i;
        long q7;
        String H1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        yx1 yx1Var = chatActivityEnterView.H3;
        if (chatActivityEnterView.e2.J() <= cn.M(20.0f) && !chatActivityEnterView.Z0()) {
            if (yx1Var != null) {
                int i2 = chatActivityEnterView.U;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = p1c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                fi7 fi7Var = this.d;
                if (fi7Var != null) {
                    i = fi7Var.k.id;
                } else {
                    i = 0;
                }
                if (yx1Var == null) {
                    q7 = 0;
                } else {
                    q7 = yx1Var.q7();
                }
                ind b = ind.b(i2, j, this.b, text, url, c ? 1 : 0, i, q7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.O1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.O1.P().l(b) != null) {
                    ds0 ds0Var = chatActivityEnterView.p0;
                    if (ds0Var != null) {
                        ds0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                TLRPC.User user = this.e;
                if (user == null) {
                    H1 = null;
                } else {
                    H1 = pq7.v1(chatActivityEnterView.U).H1(user.restriction_reason);
                }
                if (!TextUtils.isEmpty(H1)) {
                    pq7.v1(chatActivityEnterView.U);
                    pq7.k5(H1, yx1Var);
                    return;
                }
                sz0 sz0Var = new sz0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                sz0Var.p0 = chatActivityEnterView.G3;
                sz0Var.x(yx1Var, b);
                sz0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.Q0(false);
        cn.x1(chatActivityEnterView);
        cn.h3(this, 150L);
    }
}
