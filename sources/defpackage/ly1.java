package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class ly1 implements Runnable {
    public final z77 a;
    public final long b;
    public final TL_keyboard.KeyboardButtonProto c;
    public final z77 d;
    public final s8d e;
    public final ChatActivityEnterView f;

    public ly1(ChatActivityEnterView chatActivityEnterView, z77 z77Var, long j, TL_keyboard.KeyboardButtonProto keyboardButtonProto, z77 z77Var2, s8d s8dVar) {
        this.f = chatActivityEnterView;
        this.a = z77Var;
        this.b = j;
        this.c = keyboardButtonProto;
        this.d = z77Var2;
        this.e = s8dVar;
    }

    @Override
    public final void run() {
        int i;
        long t7;
        String I1;
        ChatActivityEnterView chatActivityEnterView = this.f;
        wu1 wu1Var = chatActivityEnterView.H3;
        if (chatActivityEnterView.e2.J() <= pm.M(20.0f) && !chatActivityEnterView.a1()) {
            if (wu1Var != null) {
                int i2 = chatActivityEnterView.U;
                long j = this.a.k.dialog_id;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = this.c;
                String text = keyboardButtonProto.getText();
                String url = keyboardButtonProto.getUrl();
                boolean c = jvd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeSimpleWebView.class);
                z77 z77Var = this.d;
                if (z77Var != null) {
                    i = z77Var.k.id;
                } else {
                    i = 0;
                }
                if (wu1Var == null) {
                    t7 = 0;
                } else {
                    t7 = wu1Var.t7();
                }
                m8g b = m8g.b(i2, j, this.b, text, url, c ? 1 : 0, i, t7, null, false, null, null, 0, false, false);
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity != null && launchActivity.P() != null && LaunchActivity.N1.P().m(b) != null) {
                    sq0 sq0Var = chatActivityEnterView.p0;
                    if (sq0Var != null) {
                        sq0Var.setOpened(false);
                        return;
                    }
                    return;
                }
                s8d s8dVar = this.e;
                if (s8dVar == null) {
                    I1 = null;
                } else {
                    I1 = gg7.w1(chatActivityEnterView.U).I1(s8dVar.restriction_reason);
                }
                if (!TextUtils.isEmpty(I1)) {
                    gg7.w1(chatActivityEnterView.U);
                    gg7.k5(I1, wu1Var);
                    return;
                }
                cy0 cy0Var = new cy0(chatActivityEnterView.getContext(), chatActivityEnterView.N4);
                cy0Var.p0 = chatActivityEnterView.G3;
                cy0Var.x(wu1Var, b);
                cy0Var.show();
                return;
            }
            return;
        }
        chatActivityEnterView.R0(false);
        pm.x1(chatActivityEnterView);
        pm.i3(this, 150L);
    }
}
