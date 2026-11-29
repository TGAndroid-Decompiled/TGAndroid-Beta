package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class qi3 implements Runnable {
    public final byte a;
    public final bl3 b;
    public final long c;
    public final boolean d;

    public qi3(bl3 bl3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = bl3Var;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder S2;
        byte b = this.a;
        boolean z = this.d;
        long j = this.c;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                bl3 bl3Var2 = this.b;
                z8b P1 = bl3Var2.getMessagesController().P1();
                long j2 = this.c;
                boolean z2 = this.d;
                P1.l0(j2, z2, false);
                si2 si2Var = new si2((byte) 12, false);
                si2Var.b = new qi3(bl3Var2, j2, z2, (byte) 1);
                si2Var.c = new qi3(bl3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User Y1 = bl3Var2.getMessagesController().Y1(Long.valueOf(j2));
                    str = rw2.m(15, Y1.first_name, null);
                    chat = Y1;
                } else {
                    TLRPC.Chat N0 = bl3Var2.getMessagesController().N0(Long.valueOf(-j2));
                    str = N0.title;
                    chat = N0;
                }
                if (bl3Var2.F3()) {
                    S2 = hm.S2(nd6.a0("StoriesMovedToDialogs", null, 2131744383, str));
                } else {
                    S2 = hm.S2(nd6.a0("StoriesMovedToContacts", null, 2131744384, rw2.m(15, str, null)));
                }
                bl3Var2.T = d41.Y().V(Collections.singletonList(chat), S2, null, si2Var).j();
                return;
            case 1:
                bl3Var.getMessagesController().P1().l0(j, !z, false);
                return;
            default:
                bl3Var.getMessagesController().P1().l0(j, z, true);
                return;
        }
    }
}
