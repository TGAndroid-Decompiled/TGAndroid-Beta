package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;
public final class eja implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final KeyEvent.Callback d;

    public eja(KeyEvent.Callback callback, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        String str;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                Switch r10 = (Switch) ((g02) obj2).f;
                r10.c(!r10.h, true);
                ((isb) obj).encrypted_requests_disabled = !r10.h;
                ((fja) callback).A0();
                return;
            case 1:
                Switch r102 = (Switch) ((g02) obj2).f;
                r102.c(!r102.h, true);
                ((isb) obj).call_requests_disabled = !r102.h;
                ((fja) callback).A0();
                return;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) callback;
                ImageView imageView = chatActivityEnterView.A2;
                yv1 yv1Var = (yv1) obj2;
                if (yv1Var != null) {
                    chatActivityEnterView.Y2 = !chatActivityEnterView.Y2;
                    a63 a63Var = chatActivityEnterView.i0;
                    if (a63Var == null) {
                        a63Var = new a63((Activity) obj, 2131231519);
                        chatActivityEnterView.i0 = a63Var;
                    }
                    a63Var.a(chatActivityEnterView.Y2, true);
                    imageView.setImageDrawable(chatActivityEnterView.i0);
                    SharedPreferences.Editor edit = mk7.w1(chatActivityEnterView.U).c4.edit();
                    edit.putBoolean("silent_" + chatActivityEnterView.I3, chatActivityEnterView.Y2).commit();
                    dz7.n(chatActivityEnterView.U).c0(chatActivityEnterView.I3, yv1Var.b(), true);
                    yv1Var.o6();
                    UndoView undoView = yv1Var.R3;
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
                    imageView.setContentDescription(fj6.M0(i, str));
                    chatActivityEnterView.F2(true);
                    return;
                }
                return;
        }
    }
}
