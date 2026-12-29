package defpackage;

import java.util.ArrayList;
public final class lh4 implements Runnable {
    public final byte a;
    public final rh4 b;
    public final wwd c;
    public final Object[] d;

    public lh4(rh4 rh4Var, wwd wwdVar, Object[] objArr, byte b) {
        this.a = b;
        this.b = rh4Var;
        this.c = wwdVar;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        rh4 rh4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                rh4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (aha) objArr[4], booleanValue);
                return;
            default:
                rh4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (aha) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
