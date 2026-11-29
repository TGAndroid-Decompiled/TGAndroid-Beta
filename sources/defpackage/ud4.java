package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_ephemeral;
public final class ud4 implements Runnable {
    public final byte a;
    public final ae4 b;
    public final TL_ephemeral.TL_sendMessage c;
    public final Object[] d;

    public ud4(ae4 ae4Var, TL_ephemeral.TL_sendMessage tL_sendMessage, Object[] objArr, byte b) {
        this.a = b;
        this.b = ae4Var;
        this.c = tL_sendMessage;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        ae4 ae4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                ae4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (v9a) objArr[4], booleanValue);
                return;
            default:
                ae4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (v9a) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
