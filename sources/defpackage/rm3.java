package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class rm3 implements Runnable {
    public final byte a;
    public final bp3 b;
    public final long c;
    public final boolean d;

    public rm3(bp3 bp3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = bp3Var;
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
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                bp3 bp3Var2 = this.b;
                vnb O1 = bp3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                yk2 yk2Var = new yk2((byte) 11);
                yk2Var.b = new rm3(bp3Var2, j2, z2, (byte) 1);
                yk2Var.c = new rm3(bp3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = bp3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = gz2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = bp3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                if (bp3Var2.N3()) {
                    V2 = cm.V2(on6.a0("StoriesMovedToDialogs", null, 2131744282, str));
                } else {
                    V2 = cm.V2(on6.a0("StoriesMovedToContacts", null, 2131744283, gz2.m(15, str, null)));
                }
                bp3Var2.W = d51.Y().V(Collections.singletonList(chat), V2, null, yk2Var).j();
                return;
            case 1:
                bp3Var.getMessagesController().O1().l0(j, !z, false);
                return;
            default:
                bp3Var.getMessagesController().O1().l0(j, z, true);
                return;
        }
    }
}
