package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ag4 implements Runnable {
    public final byte a;
    public final ig4 b;
    public final TLRPC.TL_messages_sendMultiMedia c;
    public final Object[] d;

    public ag4(ig4 ig4Var, TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = ig4Var;
        this.c = tL_messages_sendMultiMedia;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        ig4 ig4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                ig4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (cfa) objArr[4], booleanValue);
                return;
            default:
                ig4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (cfa) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
