package defpackage;

import org.telegram.messenger.a;
public final class qj0 implements Runnable {
    public final byte a;
    public final bf[] b;

    public qj0(bf[] bfVarArr, byte b) {
        this.a = b;
        this.b = bfVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bf[] bfVarArr = this.b;
        switch (b) {
            case 0:
                bf bfVar = new bf(3, null, a.b);
                bfVarArr[0] = bfVar;
                bfVar.r(500L);
                return;
            case 1:
                bf bfVar2 = bfVarArr[0];
                if (bfVar2 != null) {
                    bfVar2.dismiss();
                    return;
                }
                return;
            case 2:
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                bfVarArr[0] = null;
                return;
            case 3:
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                bfVarArr[0] = null;
                return;
            case 4:
                pm.h3(new qj0(bfVarArr, (byte) 6));
                return;
            case 5:
                pm.h3(new qj0(bfVarArr, (byte) 7));
                return;
            case 6:
                bfVarArr[0].dismiss();
                return;
            case 7:
                bfVarArr[0].dismiss();
                return;
            case 8:
                bf bfVar3 = bfVarArr[0];
                if (bfVar3 != null) {
                    bfVar3.dismiss();
                    return;
                }
                return;
            case 9:
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                bfVarArr[0] = null;
                return;
            default:
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                bfVarArr[0] = null;
                return;
        }
    }
}
