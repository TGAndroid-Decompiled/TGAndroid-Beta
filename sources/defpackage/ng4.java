package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ng4 implements Runnable {
    public final byte a;
    public final vg4 b;
    public final TLRPC.TL_messages_sendMultiMedia c;
    public final Object[] d;

    public ng4(vg4 vg4Var, TLRPC.TL_messages_sendMultiMedia tL_messages_sendMultiMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = vg4Var;
        this.c = tL_messages_sendMultiMedia;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        vg4 vg4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                vg4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (zfa) objArr[4], booleanValue);
                return;
            default:
                vg4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (zfa) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
