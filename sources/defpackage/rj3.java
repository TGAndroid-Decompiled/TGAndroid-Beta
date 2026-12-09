package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class rj3 implements Runnable {
    public final byte a;
    public final bm3 b;
    public final long c;
    public final boolean d;

    public rj3(bm3 bm3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = bm3Var;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder V2;
        byte b = this.a;
        boolean z = this.d;
        long j = this.c;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                bm3 bm3Var2 = this.b;
                reb O1 = bm3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                i37 i37Var = new i37((byte) 9, false);
                i37Var.b = new rj3(bm3Var2, j2, z2, (byte) 1);
                i37Var.c = new rj3(bm3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = bm3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = sx2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = bm3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                if (bm3Var2.F3()) {
                    V2 = bm.V2(kh6.a0("StoriesMovedToDialogs", null, 2131744348, str));
                } else {
                    V2 = bm.V2(kh6.a0("StoriesMovedToContacts", null, 2131744349, sx2.m(15, str, null)));
                }
                bm3Var2.T = m41.Y().V(Collections.singletonList(chat), V2, null, i37Var).j();
                return;
            case 1:
                bm3Var.getMessagesController().O1().l0(j, !z, false);
                return;
            default:
                bm3Var.getMessagesController().O1().l0(j, z, true);
                return;
        }
    }
}
