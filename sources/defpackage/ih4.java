package defpackage;

import java.util.ArrayList;
public final class ih4 implements Runnable {
    public final byte a;
    public final qh4 b;
    public final y2e c;
    public final Object[] d;

    public ih4(qh4 qh4Var, y2e y2eVar, Object[] objArr, byte b) {
        this.a = b;
        this.b = qh4Var;
        this.c = y2eVar;
        this.d = objArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object[] objArr = this.d;
        qh4 qh4Var = this.b;
        switch (b) {
            case 0:
                boolean booleanValue = ((Boolean) objArr[5]).booleanValue();
                qh4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (hfa) objArr[4], booleanValue);
                return;
            default:
                qh4Var.getSendMessagesHelper().O(this.c, (ArrayList) objArr[1], (ArrayList) objArr[2], null, (hfa) objArr[4], ((Boolean) objArr[5]).booleanValue());
                return;
        }
    }
}
