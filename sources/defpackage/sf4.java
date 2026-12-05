package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sf4 implements Runnable {
    public final byte a;
    public final ag4 b;
    public final TLRPC.TL_messages_sendMultiMedia c;
    public final Object[] d;

    public sf4(ag4 ag4Var, TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = ag4Var;
        this.c = tL_messages_sendMultiMedia;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        ag4 ag4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                ag4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (wda) objArr[4], booleanValue);
                return;
            default:
                ag4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (wda) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
