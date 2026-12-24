package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class mx1 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final boolean b;
    public final tw7 c;

    public mx1(tw7 tw7Var, boolean z, byte b) {
        this.a = b;
        this.c = tw7Var;
        this.b = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = true;
        boolean z2 = this.b;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) tw7Var;
                int i = ChatActivityEnterView.V7;
                if (qc.b(chatActivityEnterView.R, chatActivityEnterView.m()) == null) {
                    z = false;
                }
                if (z || z2) {
                    bm.h3(new ww1(chatActivityEnterView, z, (byte) 0), 180L);
                    return;
                }
                return;
            default:
                xnb xnbVar = (xnb) tw7Var;
                xnbVar.B2 = false;
                xnbVar.Y0.x(7, true);
                if (z2) {
                    xnbVar.p(true);
                    return;
                }
                return;
        }
    }
}
