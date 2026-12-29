package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kh4 implements Runnable {
    public final byte a;
    public final rh4 b;
    public final TLRPC.TL_messages_sendMedia c;
    public final Object[] d;

    public kh4(rh4 rh4Var, TLRPC.TL_messages_sendMedia tL_messages_sendMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = rh4Var;
        this.c = tL_messages_sendMedia;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        rh4 rh4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                rh4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (aha) objArr[4], booleanValue);
                return;
            default:
                rh4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (aha) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
