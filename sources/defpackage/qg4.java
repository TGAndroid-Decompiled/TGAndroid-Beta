package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qg4 implements Runnable {
    public final byte a;
    public final yg4 b;
    public final TLRPC.TL_messages_sendMultiMedia c;
    public final Object[] d;

    public qg4(yg4 yg4Var, TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = yg4Var;
        this.c = tL_messages_sendMultiMedia;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        yg4 yg4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                yg4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (dga) objArr[4], booleanValue);
                return;
            default:
                yg4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (dga) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
