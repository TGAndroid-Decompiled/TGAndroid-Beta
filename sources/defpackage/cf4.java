package defpackage;

import java.util.ArrayList;
public final class cf4 implements Runnable {
    public final byte a;
    public final nf4 b;
    public final wee c;
    public final Object[] d;

    public cf4(nf4 nf4Var, wee weeVar, Object[] objArr, byte b) {
        this.a = b;
        this.b = nf4Var;
        this.c = weeVar;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        nf4 nf4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                nf4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (waa) objArr[4], booleanValue);
                return;
            default:
                nf4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (waa) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
