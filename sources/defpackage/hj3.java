package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class hj3 implements Runnable {
    public final byte a;
    public final sl3 b;
    public final long c;
    public final boolean d;

    public hj3(sl3 sl3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = sl3Var;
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
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3 sl3Var2 = this.b;
                xbb O1 = sl3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                o17 o17Var = new o17((byte) 10, false);
                o17Var.b = new hj3(sl3Var2, j2, z2, (byte) 1);
                o17Var.c = new hj3(sl3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = sl3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = jx2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = sl3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                if (sl3Var2.F3()) {
                    U2 = pl.U2(qf6.a0("StoriesMovedToDialogs", null, 2131744399, str));
                } else {
                    U2 = pl.U2(qf6.a0("StoriesMovedToContacts", null, 2131744400, jx2.m(15, str, null)));
                }
                sl3Var2.T = c41.Y().V(Collections.singletonList(chat), U2, null, o17Var).j();
                return;
            case 1:
                sl3Var.getMessagesController().O1().l0(j, !z, false);
                return;
            default:
                sl3Var.getMessagesController().O1().l0(j, z, true);
                return;
        }
    }
}
