package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class rh3 implements Runnable {
    public final byte a;
    public final dk3 b;
    public final long c;
    public final boolean d;

    public rh3(dk3 dk3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = dk3Var;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder T2;
        byte b = this.a;
        boolean z = this.d;
        long j = this.c;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                dk3 dk3Var2 = this.b;
                s8b O1 = dk3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                uy6 uy6Var = new uy6((byte) 10, false);
                uy6Var.b = new rh3(dk3Var2, j2, z2, (byte) 1);
                uy6Var.c = new rh3(dk3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = dk3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = uv2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = dk3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                if (dk3Var2.E3()) {
                    T2 = gl.T2(sc6.a0("StoriesMovedToDialogs", null, 2131744407, str));
                } else {
                    T2 = gl.T2(sc6.a0("StoriesMovedToContacts", null, 2131744408, uv2.m(15, str, null)));
                }
                dk3Var2.T = e31.Y().V(Collections.singletonList(chat), T2, null, uy6Var).j();
                return;
            case 1:
                dk3Var.getMessagesController().O1().l0(j, !z, false);
                return;
            default:
                dk3Var.getMessagesController().O1().l0(j, z, true);
                return;
        }
    }
}
