package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_ephemeral;
public final class nd4 implements Runnable {
    public final byte a;
    public final td4 b;
    public final TL_ephemeral.TL_sendMessage c;
    public final Object[] d;

    public nd4(td4 td4Var, TL_ephemeral.TL_sendMessage tL_sendMessage, Object[] objArr, byte b) {
        this.a = b;
        this.b = td4Var;
        this.c = tL_sendMessage;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        td4 td4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                td4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (p9a) objArr[4], booleanValue);
                return;
            default:
                td4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (p9a) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
