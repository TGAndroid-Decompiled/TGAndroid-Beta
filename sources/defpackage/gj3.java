package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class gj3 implements Runnable {
    public final byte a;
    public final rl3 b;
    public final long c;
    public final boolean d;

    public gj3(rl3 rl3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = rl3Var;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder U2;
        byte b = this.a;
        boolean z = this.d;
        long j = this.c;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var2 = this.b;
                mdb O1 = rl3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                y17 y17Var = new y17((byte) 10, false);
                y17Var.b = new gj3(rl3Var2, j2, z2, (byte) 1);
                y17Var.c = new gj3(rl3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = rl3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = ix2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = rl3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                if (rl3Var2.F3()) {
                    U2 = pl.U2(ag6.a0("StoriesMovedToDialogs", null, 2131744356, str));
                } else {
                    U2 = pl.U2(ag6.a0("StoriesMovedToContacts", null, 2131744357, ix2.m(15, str, null)));
                }
                rl3Var2.T = c41.Y().V(Collections.singletonList(chat), U2, null, y17Var).j();
                return;
            case 1:
                rl3Var.getMessagesController().O1().l0(j, !z, false);
                return;
            default:
                rl3Var.getMessagesController().O1().l0(j, z, true);
                return;
        }
    }
}
