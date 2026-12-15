package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class ek3 implements Runnable {
    public final byte a;
    public final om3 b;
    public final long c;
    public final boolean d;

    public ek3(om3 om3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = om3Var;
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
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var2 = this.b;
                cgb O1 = om3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                v37 v37Var = new v37((byte) 9, false);
                v37Var.b = new ek3(om3Var2, j2, z2, (byte) 1);
                v37Var.c = new ek3(om3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = om3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = by2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = om3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                if (om3Var2.G3()) {
                    V2 = bm.V2(ii6.a0("StoriesMovedToDialogs", null, 2131744318, str));
                } else {
                    V2 = bm.V2(ii6.a0("StoriesMovedToContacts", null, 2131744319, by2.m(15, str, null)));
                }
                om3Var2.T = m41.Y().V(Collections.singletonList(chat), V2, null, v37Var).j();
                return;
            case 1:
                om3Var.getMessagesController().O1().l0(j, !z, false);
                return;
            default:
                om3Var.getMessagesController().O1().l0(j, z, true);
                return;
        }
    }
}
