package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;
public final class pz1 implements View.OnClickListener {
    public final rx1 a;
    public final Activity b;
    public final ChatActivityEnterView c;

    public pz1(ChatActivityEnterView chatActivityEnterView, rx1 rx1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = rx1Var;
        this.b = activity;
    }

    @Override
    public final void onClick(View view) {
        String str;
        int i;
        int i2;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.A2;
        rx1 rx1Var = this.a;
        if (rx1Var == null) {
            return;
        }
        chatActivityEnterView.Y2 = !chatActivityEnterView.Y2;
        v83 v83Var = chatActivityEnterView.i0;
        if (v83Var == null) {
            v83Var = new v83(this.b, 2131231519);
            chatActivityEnterView.i0 = v83Var;
        }
        v83Var.a(chatActivityEnterView.Y2, true);
        imageView.setImageDrawable(chatActivityEnterView.i0);
        SharedPreferences.Editor edit = kq7.w1(chatActivityEnterView.U).c4.edit();
        edit.putBoolean("silent_" + chatActivityEnterView.I3, chatActivityEnterView.Y2).commit();
        c58.n(chatActivityEnterView.U).c0(chatActivityEnterView.I3, rx1Var.c(), true);
        rx1Var.o6();
        UndoView undoView = rx1Var.R3;
        if (undoView != null) {
            if (!chatActivityEnterView.Y2) {
                i2 = 54;
            } else {
                i2 = 55;
            }
            undoView.j(i2, 0L, null);
        }
        if (chatActivityEnterView.Y2) {
            str = "AccDescrChanSilentOn";
            i = 2131754902;
        } else {
            str = "AccDescrChanSilentOff";
            i = 2131754903;
        }
        imageView.setContentDescription(qo6.M0(i, str));
        chatActivityEnterView.F2(true);
    }
}
