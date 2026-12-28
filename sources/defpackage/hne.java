package defpackage;
public final class hne implements Runnable {
    public final byte a;
    public final qne b;

    public hne(qne qneVar, byte b) {
        this.a = b;
        this.b = qneVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qne qneVar = this.b;
        switch (b) {
            case 0:
                qneVar.x();
                return;
            case 1:
                one oneVar = qneVar.Q;
                if (oneVar != null) {
                    long j = oneVar.a;
                    if (j > 0) {
                        qneVar.L = j;
                        return;
                    }
                    return;
                }
                return;
            case 2:
                jne jneVar = qneVar.a;
                if (jneVar != null) {
                    jneVar.h0();
                    return;
                }
                return;
            default:
                jne jneVar2 = qneVar.a;
                if (jneVar2 != null) {
                    jneVar2.u();
                    return;
                }
                return;
        }
    }
}
