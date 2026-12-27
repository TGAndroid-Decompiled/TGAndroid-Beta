package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class pn3 implements Runnable {
    public final byte a;
    public final zp3 b;
    public final long c;
    public final boolean d;

    public pn3(zp3 zp3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = zp3Var;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder X2;
        byte b = this.a;
        boolean z = this.d;
        long j = this.c;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3 zp3Var2 = this.b;
                npb S1 = zp3Var2.getMessagesController().S1();
                long j2 = this.c;
                boolean z2 = this.d;
                S1.l0(j2, z2, false);
                sa7 sa7Var = new sa7((byte) 10);
                sa7Var.b = new pn3(zp3Var2, j2, z2, (byte) 1);
                sa7Var.c = new pn3(zp3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User b2 = zp3Var2.getMessagesController().b2(Long.valueOf(j2));
                    str = b03.m(15, b2.first_name, null);
                    chat = b2;
                } else {
                    TLRPC.Chat O0 = zp3Var2.getMessagesController().O0(Long.valueOf(-j2));
                    str = O0.title;
                    chat = O0;
                }
                if (zp3Var2.N3()) {
                    X2 = an.X2(qo6.a0("StoriesMovedToDialogs", null, 2131744211, str));
                } else {
                    X2 = an.X2(qo6.a0("StoriesMovedToContacts", null, 2131744212, b03.m(15, str, null)));
                }
                zp3Var2.W = x51.Y().V(Collections.singletonList(chat), X2, null, sa7Var).j();
                return;
            case 1:
                zp3Var.getMessagesController().S1().l0(j, !z, false);
                return;
            default:
                zp3Var.getMessagesController().S1().l0(j, z, true);
                return;
        }
    }
}
