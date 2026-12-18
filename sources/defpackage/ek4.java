package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ek4 implements Runnable {
    public final byte a;
    public final mk4 b;
    public final TLRPC.TL_messages_sendMultiMedia c;
    public final Object[] d;

    public ek4(mk4 mk4Var, TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = mk4Var;
        this.c = tL_messages_sendMultiMedia;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        mk4 mk4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                mk4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (zna) objArr[4], booleanValue);
                return;
            default:
                mk4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (zna) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
