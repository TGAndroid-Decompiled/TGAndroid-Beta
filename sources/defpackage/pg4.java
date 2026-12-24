package defpackage;

import java.util.ArrayList;
import org.telegram.tlgen.TLMethod_ephemeral_sendMessage;
public final class pg4 implements Runnable {
    public final byte a;
    public final vg4 b;
    public final TLMethod_ephemeral_sendMessage c;
    public final Object[] d;

    public pg4(vg4 vg4Var, TLMethod_ephemeral_sendMessage tLMethod_ephemeral_sendMessage, Object[] objArr, byte b) {
        this.a = b;
        this.b = vg4Var;
        this.c = tLMethod_ephemeral_sendMessage;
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
                vg4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (bia) objArr[4], booleanValue);
                return;
            default:
                vg4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (bia) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
