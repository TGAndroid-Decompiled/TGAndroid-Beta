package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class if4 implements Runnable {
    public final byte a;
    public final qf4 b;
    public final TLRPC.TL_messages_sendMultiMedia c;
    public final Object[] d;

    public if4(qf4 qf4Var, TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = qf4Var;
        this.c = tL_messages_sendMultiMedia;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        qf4 qf4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                qf4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (pca) objArr[4], booleanValue);
                return;
            default:
                qf4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (pca) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
