package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class dk3 implements Runnable {
    public final byte a;
    public final nm3 b;
    public final long c;
    public final boolean d;

    public dk3(nm3 nm3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = nm3Var;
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
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                nm3 nm3Var2 = this.b;
                yfb O1 = nm3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                r37 r37Var = new r37((byte) 9, false);
                r37Var.b = new dk3(nm3Var2, j2, z2, (byte) 1);
                r37Var.c = new dk3(nm3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = nm3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = by2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = nm3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                if (nm3Var2.G3()) {
                    V2 = bm.V2(fi6.a0("StoriesMovedToDialogs", null, 2131744318, str));
                } else {
                    V2 = bm.V2(fi6.a0("StoriesMovedToContacts", null, 2131744319, by2.m(15, str, null)));
                }
                nm3Var2.T = m41.Y().V(Collections.singletonList(chat), V2, null, r37Var).j();
                return;
            case 1:
                nm3Var.getMessagesController().O1().l0(j, !z, false);
                return;
            default:
                nm3Var.getMessagesController().O1().l0(j, z, true);
                return;
        }
    }
}
