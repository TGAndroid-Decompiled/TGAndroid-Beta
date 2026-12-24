package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jl4 implements Runnable {
    public final byte a;
    public final ql4 b;
    public final TLRPC.TL_messages_sendMedia c;
    public final Object[] d;

    public jl4(ql4 ql4Var, TLRPC.TL_messages_sendMedia tL_messages_sendMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = ql4Var;
        this.c = tL_messages_sendMedia;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        ql4 ql4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                ql4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (qpa) objArr[4], booleanValue);
                return;
            default:
                ql4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (qpa) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
