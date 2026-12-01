package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Collections;
import org.telegram.tgnet.TLRPC;
public final class ni3 implements Runnable {
    public final byte a;
    public final yk3 b;
    public final long c;
    public final boolean d;

    public ni3(yk3 yk3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = yk3Var;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void run() {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder T2;
        byte b = this.a;
        boolean z = this.d;
        long j = this.c;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3 yk3Var2 = this.b;
                abb O1 = yk3Var2.getMessagesController().O1();
                long j2 = this.c;
                boolean z2 = this.d;
                O1.l0(j2, z2, false);
                t07 t07Var = new t07((byte) 10, false);
                t07Var.b = new ni3(yk3Var2, j2, z2, (byte) 1);
                t07Var.c = new ni3(yk3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    TLRPC.User X1 = yk3Var2.getMessagesController().X1(Long.valueOf(j2));
                    str = pw2.m(15, X1.first_name, null);
                    chat = X1;
                } else {
                    TLRPC.Chat M0 = yk3Var2.getMessagesController().M0(Long.valueOf(-j2));
                    str = M0.title;
                    chat = M0;
                }
                if (yk3Var2.E3()) {
                    T2 = gl.T2(ue6.a0("StoriesMovedToDialogs", null, 2131744407, str));
                } else {
                    T2 = gl.T2(ue6.a0("StoriesMovedToContacts", null, 2131744408, pw2.m(15, str, null)));
                }
                yk3Var2.T = p31.Y().V(Collections.singletonList(chat), T2, null, t07Var).j();
                return;
            case 1:
                yk3Var.getMessagesController().O1().l0(j, !z, false);
                return;
            default:
                yk3Var.getMessagesController().O1().l0(j, z, true);
                return;
        }
    }
}
