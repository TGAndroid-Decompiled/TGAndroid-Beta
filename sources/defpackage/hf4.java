package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hf4 implements Runnable {
    public final byte a;
    public final pf4 b;
    public final TLRPC.TL_messages_sendMultiMedia c;
    public final Object[] d;

    public hf4(pf4 pf4Var, TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = pf4Var;
        this.c = tL_messages_sendMultiMedia;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        pf4 pf4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                pf4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (oca) objArr[4], booleanValue);
                return;
            default:
                pf4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (oca) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
