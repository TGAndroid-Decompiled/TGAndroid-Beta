package defpackage;

import org.telegram.messenger.a;
public final class vi0 implements Runnable {
    public final byte a;
    public final qd[] b;

    public vi0(qd[] qdVarArr, byte b) {
        this.a = b;
        this.b = qdVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd[] qdVarArr = this.b;
        switch (b) {
            case 0:
                qd qdVar = new qd(3, null, a.b);
                qdVarArr[0] = qdVar;
                qdVar.q(500L);
                return;
            case 1:
                qd qdVar2 = qdVarArr[0];
                if (qdVar2 != null) {
                    qdVar2.dismiss();
                    return;
                }
                return;
            case 2:
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                qdVarArr[0] = null;
                return;
            case 3:
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                qdVarArr[0] = null;
                return;
            case 4:
                pl.e3(new vi0(qdVarArr, (byte) 6));
                return;
            case 5:
                pl.e3(new vi0(qdVarArr, (byte) 7));
                return;
            case 6:
                qdVarArr[0].dismiss();
                return;
            case 7:
                qdVarArr[0].dismiss();
                return;
            case 8:
                qd qdVar3 = qdVarArr[0];
                if (qdVar3 != null) {
                    qdVar3.dismiss();
                    return;
                }
                return;
            case 9:
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                qdVarArr[0] = null;
                return;
            default:
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                qdVarArr[0] = null;
                return;
        }
    }
}
