package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class dk3 implements Runnable {
    public final byte a;
    public final om3 b;
    public final long c;
    public final boolean d;

    public dk3(om3 om3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = om3Var;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder W2;
        byte b = this.a;
        boolean z = this.d;
        long j = this.c;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var2 = this.b;
                yhb Q1 = om3Var2.getMessagesController().Q1();
                long j2 = this.c;
                boolean z2 = this.d;
                Q1.l0(j2, z2, false);
                vj2 vj2Var = new vj2((byte) 11, false);
                vj2Var.b = new dk3(om3Var2, j2, z2, (byte) 1);
                vj2Var.c = new dk3(om3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User Z1 = om3Var2.getMessagesController().Z1(Long.valueOf(j2));
                    str = yx2.m(15, Z1.first_name, null);
                    chat = Z1;
                } else {
                    TLRPC.Chat M0 = om3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                if (om3Var2.G3()) {
                    W2 = bm.W2(wi6.a0("StoriesMovedToDialogs", null, 2131744239, str));
                } else {
                    W2 = bm.W2(wi6.a0("StoriesMovedToContacts", null, 2131744240, yx2.m(15, str, null)));
                }
                om3Var2.T = j41.Y().V(Collections.singletonList(chat), W2, null, vj2Var).j();
                return;
            case 1:
                om3Var.getMessagesController().Q1().l0(j, !z, false);
                return;
            default:
                om3Var.getMessagesController().Q1().l0(j, z, true);
                return;
        }
    }
}
