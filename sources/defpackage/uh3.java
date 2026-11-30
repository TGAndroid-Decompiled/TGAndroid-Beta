package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class uh3 implements Runnable {
    public final byte a;
    public final gk3 b;
    public final long c;
    public final boolean d;

    public uh3(gk3 gk3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = gk3Var;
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
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                gk3 gk3Var2 = this.b;
                z9b O1 = gk3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                vz6 vz6Var = new vz6((byte) 10, false);
                vz6Var.b = new uh3(gk3Var2, j2, z2, (byte) 1);
                vz6Var.c = new uh3(gk3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = gk3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = wv2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = gk3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                if (gk3Var2.E3()) {
                    T2 = hl.T2(xd6.a0("StoriesMovedToDialogs", null, 2131744407, str));
                } else {
                    T2 = hl.T2(xd6.a0("StoriesMovedToContacts", null, 2131744408, wv2.m(15, str, null)));
                }
                gk3Var2.T = e31.Y().V(Collections.singletonList(chat), T2, null, vz6Var).j();
                return;
            case 1:
                gk3Var.getMessagesController().O1().l0(j, !z, false);
                return;
            default:
                gk3Var.getMessagesController().O1().l0(j, z, true);
                return;
        }
    }
}
