package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class m12 implements Runnable {
    public final qh7 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final qh7 d;
    public final TLRPC.User e;
    public final ChatActivityEnterView f;

    public m12(ChatActivityEnterView chatActivityEnterView, qh7 qh7Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, qh7 qh7Var2, TLRPC.User user) {
        this.f = chatActivityEnterView;
        this.a = qh7Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = qh7Var2;
        this.e = user;
    }

    @Override
    public final void run() {
        int i;
        long q7;
        String I1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        wx1 wx1Var = chatActivityEnterView.H3;
        if (chatActivityEnterView.e2.J() <= cn.M(20.0f) && !chatActivityEnterView.Z0()) {
            if (wx1Var != null) {
                int i2 = chatActivityEnterView.U;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = i0c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                qh7 qh7Var = this.d;
                if (qh7Var != null) {
                    i = qh7Var.k.id;
                } else {
                    i = 0;
                }
                if (wx1Var == null) {
                    q7 = 0;
                } else {
                    q7 = wx1Var.q7();
                }
                amd b = amd.b(i2, j, this.b, text, url, c ? 1 : 0, i, q7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().l(b) != null) {
                    cs0 cs0Var = chatActivityEnterView.p0;
                    if (cs0Var != null) {
                        cs0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                TLRPC.User user = this.e;
                if (user == null) {
                    I1 = null;
                } else {
                    I1 = cq7.w1(chatActivityEnterView.U).I1(user.restriction_reason);
                }
                if (!TextUtils.isEmpty(I1)) {
                    cq7.w1(chatActivityEnterView.U);
                    cq7.l5(I1, wx1Var);
                    return;
                }
                rz0 rz0Var = new rz0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                rz0Var.p0 = chatActivityEnterView.G3;
                rz0Var.x(wx1Var, b);
                rz0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.Q0(false);
        cn.x1(chatActivityEnterView);
        cn.h3(this, 150L);
    }
}
