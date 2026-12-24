package defpackage;

import java.util.ArrayList;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;
public final class il4 implements Runnable {
    public final byte a;
    public final ql4 b;
    public final TLMethod_messages_sendMultiMedia c;
    public final Object[] d;

    public il4(ql4 ql4Var, TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia, Object[] objArr, byte b) {
        this.a = b;
        this.b = ql4Var;
        this.c = tLMethod_messages_sendMultiMedia;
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
