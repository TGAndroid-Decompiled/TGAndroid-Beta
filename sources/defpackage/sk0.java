package defpackage;

import org.telegram.messenger.a;
public final class sk0 implements Runnable {
    public final byte a;
    public final ef[] b;

    public sk0(ef[] efVarArr, byte b) {
        this.a = b;
        this.b = efVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ef[] efVarArr = this.b;
        switch (b) {
            case 0:
                ef efVar = new ef(3, null, a.b);
                efVarArr[0] = efVar;
                efVar.r(500L);
                return;
            case 1:
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.dismiss();
                    return;
                }
                return;
            case 2:
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                efVarArr[0] = null;
                return;
            case 3:
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                efVarArr[0] = null;
                return;
            case 4:
                cn.g3(new sk0(efVarArr, (byte) 6));
                return;
            case 5:
                cn.g3(new sk0(efVarArr, (byte) 7));
                return;
            case 6:
                efVarArr[0].dismiss();
                return;
            case 7:
                efVarArr[0].dismiss();
                return;
            case 8:
                ef efVar3 = efVarArr[0];
                if (efVar3 != null) {
                    efVar3.dismiss();
                    return;
                }
                return;
            case 9:
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                efVarArr[0] = null;
                return;
            default:
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                efVarArr[0] = null;
                return;
        }
    }
}
