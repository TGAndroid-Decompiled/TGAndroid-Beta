package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.UndoView;
public final class uw1 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public uw1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    @Override
    public final void onClick(View view) {
        String str;
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                ImageView imageView = chatActivityEnterView.A2;
                wu1 wu1Var = (wu1) obj2;
                if (wu1Var != null) {
                    chatActivityEnterView.Y2 = !chatActivityEnterView.Y2;
                    l43 l43Var = chatActivityEnterView.i0;
                    if (l43Var == null) {
                        l43Var = new l43((Activity) obj, 2131231519);
                        chatActivityEnterView.i0 = l43Var;
                    }
                    l43Var.a(chatActivityEnterView.Y2, true);
                    imageView.setImageDrawable(chatActivityEnterView.i0);
                    SharedPreferences.Editor edit = gg7.w1(chatActivityEnterView.U).c4.edit();
                    edit.putBoolean("silent_" + chatActivityEnterView.I3, chatActivityEnterView.Y2).commit();
                    vu7.o(chatActivityEnterView.U).g0(chatActivityEnterView.I3, wu1Var.b(), true);
                    wu1Var.o6();
                    UndoView undoView = wu1Var.R3;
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
                    imageView.setContentDescription(rf6.M0(i, str));
                    chatActivityEnterView.G2(true);
                    return;
                }
                return;
            default:
                z24 z24Var = (z24) ((i6) obj3).b;
                boolean[] zArr = (boolean[]) obj2;
                if (!zArr[0]) {
                    zArr[0] = true;
                    bf[] bfVarArr = {new bf(3, null, z24Var.J.getContext())};
                    ?? tLMethod = new TLMethod();
                    w34 w34Var = z24Var.J;
                    String str2 = z24Var.x;
                    if (str2 == null) {
                        str2 = w34Var.a1[0];
                    }
                    tLMethod.lang_code = str2;
                    pm.i3(new rg7(this, bfVarArr, ConnectionsManager.getInstance(w34Var.g1).sendRequest(tLMethod, new wo0(this, bfVarArr, (jt2) obj, (byte) 23)), (byte) 24), 1000L);
                    return;
                }
                return;
        }
    }
}
