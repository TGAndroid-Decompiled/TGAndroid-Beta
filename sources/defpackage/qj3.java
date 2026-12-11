package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class qj3 implements Runnable {
    public final byte a;
    public final am3 b;
    public final long c;
    public final boolean d;

    public qj3(am3 am3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = am3Var;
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
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3 am3Var2 = this.b;
                meb O1 = am3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                w27 w27Var = new w27((byte) 9, false);
                w27Var.b = new qj3(am3Var2, j2, z2, (byte) 1);
                w27Var.c = new qj3(am3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = am3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = px2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = am3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                if (am3Var2.G3()) {
                    V2 = am.V2(jh6.a0("StoriesMovedToDialogs", null, 2131744334, str));
                } else {
                    V2 = am.V2(jh6.a0("StoriesMovedToContacts", null, 2131744335, px2.m(15, str, null)));
                }
                am3Var2.T = m41.Y().V(Collections.singletonList(chat), V2, null, w27Var).j();
                return;
            case 1:
                am3Var.getMessagesController().O1().l0(j, !z, false);
                return;
            default:
                am3Var.getMessagesController().O1().l0(j, z, true);
                return;
        }
    }
}
