package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class un3 implements Runnable {
    public final byte a;
    public final eq3 b;
    public final long c;
    public final boolean d;

    public un3(eq3 eq3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = eq3Var;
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
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3 eq3Var2 = this.b;
                uob S1 = eq3Var2.getMessagesController().S1();
                long j2 = this.c;
                boolean z2 = this.d;
                S1.l0(j2, z2, false);
                la7 la7Var = new la7((byte) 10);
                la7Var.b = new un3(eq3Var2, j2, z2, (byte) 1);
                la7Var.c = new un3(eq3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User b2 = eq3Var2.getMessagesController().b2(Long.valueOf(j2));
                    str = h03.m(15, b2.first_name, null);
                    chat = b2;
                } else {
                    TLRPC.Chat O0 = eq3Var2.getMessagesController().O0(Long.valueOf(-j2));
                    str = O0.title;
                    chat = O0;
                }
                if (eq3Var2.N3()) {
                    W2 = cn.W2(uo6.a0("StoriesMovedToDialogs", null, 2131744211, str));
                } else {
                    W2 = cn.W2(uo6.a0("StoriesMovedToContacts", null, 2131744212, h03.m(15, str, null)));
                }
                eq3Var2.W = b61.Y().V(Collections.singletonList(chat), W2, null, la7Var).j();
                return;
            case 1:
                eq3Var.getMessagesController().S1().l0(j, !z, false);
                return;
            default:
                eq3Var.getMessagesController().S1().l0(j, z, true);
                return;
        }
    }
}
