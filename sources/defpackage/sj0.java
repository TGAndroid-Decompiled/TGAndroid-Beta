package defpackage;

import org.telegram.messenger.a;
public final class sj0 implements Runnable {
    public final byte a;
    public final ee[] b;

    public sj0(ee[] eeVarArr, byte b) {
        this.a = b;
        this.b = eeVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ee[] eeVarArr = this.b;
        switch (b) {
            case 0:
                ee eeVar = new ee(3, null, a.b);
                eeVarArr[0] = eeVar;
                eeVar.r(500L);
                return;
            case 1:
                ee eeVar2 = eeVarArr[0];
                if (eeVar2 != null) {
                    eeVar2.dismiss();
                    return;
                }
                return;
            case 2:
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                eeVarArr[0] = null;
                return;
            case 3:
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                eeVarArr[0] = null;
                return;
            case 4:
                cm.f3(new sj0(eeVarArr, (byte) 6));
                return;
            case 5:
                cm.f3(new sj0(eeVarArr, (byte) 7));
                return;
            case 6:
                eeVarArr[0].dismiss();
                return;
            case 7:
                eeVarArr[0].dismiss();
                return;
            case 8:
                ee eeVar3 = eeVarArr[0];
                if (eeVar3 != null) {
                    eeVar3.dismiss();
                    return;
                }
                return;
            case 9:
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                eeVarArr[0] = null;
                return;
            default:
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                eeVarArr[0] = null;
                return;
        }
    }
}
