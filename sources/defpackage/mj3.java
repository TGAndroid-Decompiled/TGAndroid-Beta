package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class mj3 implements Runnable {
    public final byte a;
    public final xl3 b;
    public final long c;
    public final boolean d;

    public mj3(xl3 xl3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = xl3Var;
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
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                xl3 xl3Var2 = this.b;
                vdb O1 = xl3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                e27 e27Var = new e27((byte) 9, false);
                e27Var.b = new mj3(xl3Var2, j2, z2, (byte) 1);
                e27Var.c = new mj3(xl3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = xl3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = nx2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = xl3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                if (xl3Var2.F3()) {
                    U2 = ul.U2(fg6.a0("StoriesMovedToDialogs", null, 2131744357, str));
                } else {
                    U2 = ul.U2(fg6.a0("StoriesMovedToContacts", null, 2131744358, nx2.m(15, str, null)));
                }
                xl3Var2.T = h41.Y().V(Collections.singletonList(chat), U2, null, e27Var).j();
                return;
            case 1:
                xl3Var.getMessagesController().O1().l0(j, !z, false);
                return;
            default:
                xl3Var.getMessagesController().O1().l0(j, z, true);
                return;
        }
    }
}
