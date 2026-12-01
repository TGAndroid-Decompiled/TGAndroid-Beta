package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;
public final class jx1 implements View.OnClickListener {
    public final ov1 a;
    public final Activity b;
    public final ChatActivityEnterView c;

    public jx1(ChatActivityEnterView chatActivityEnterView, ov1 ov1Var, Activity activity) {
        this.c = chatActivityEnterView;
        this.a = ov1Var;
        this.b = activity;
    }

    @Override
    public final void onClick(View view) {
        String str;
        int i;
        int i2;
        ChatActivityEnterView chatActivityEnterView = this.c;
        ImageView imageView = chatActivityEnterView.x2;
        ov1 ov1Var = this.a;
        if (ov1Var == null) {
            return;
        }
        chatActivityEnterView.V2 = !chatActivityEnterView.V2;
        i53 i53Var = chatActivityEnterView.f0;
        if (i53Var == null) {
            i53Var = new i53(this.b, 2131231516, ctb.Nl);
            chatActivityEnterView.f0 = i53Var;
        }
        i53Var.a(chatActivityEnterView.V2, true);
        imageView.setImageDrawable(chatActivityEnterView.f0);
        SharedPreferences.Editor edit = fg7.s1(chatActivityEnterView.R).X3.edit();
        edit.putBoolean("silent_" + chatActivityEnterView.F3, chatActivityEnterView.V2).commit();
        ot7.n(chatActivityEnterView.R).c0(chatActivityEnterView.F3, ov1Var.c(), true);
        ov1Var.h6();
        UndoView undoView = ov1Var.N3;
        if (undoView != null) {
            if (!chatActivityEnterView.V2) {
                i2 = 54;
            } else {
                i2 = 55;
            }
            undoView.j(i2, 0L, null);
        }
        if (chatActivityEnterView.V2) {
            str = "AccDescrChanSilentOn";
            i = 2131754902;
        } else {
            str = "AccDescrChanSilentOff";
            i = 2131754903;
        }
        imageView.setContentDescription(ve6.M0(i, str));
        chatActivityEnterView.y2(true);
    }
}
