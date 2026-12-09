package defpackage;

import org.telegram.messenger.a;
public final class fj0 implements Runnable {
    public final byte a;
    public final de[] b;

    public fj0(de[] deVarArr, byte b) {
        this.a = b;
        this.b = deVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de[] deVarArr = this.b;
        switch (b) {
            case 0:
                de deVar = new de(3, null, a.b);
                deVarArr[0] = deVar;
                deVar.r(500L);
                return;
            case 1:
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    deVar2.dismiss();
                    return;
                }
                return;
            case 2:
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                return;
            case 3:
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                deVarArr[0] = null;
                return;
            case 4:
                bm.f3(new fj0(deVarArr, (byte) 6));
                return;
            case 5:
                bm.f3(new fj0(deVarArr, (byte) 7));
                return;
            case 6:
                deVarArr[0].dismiss();
                return;
            case 7:
                deVarArr[0].dismiss();
                return;
            case 8:
                de deVar3 = deVarArr[0];
                if (deVar3 != null) {
                    deVar3.dismiss();
                    return;
                }
                return;
            case 9:
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                deVarArr[0] = null;
                return;
            default:
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                deVarArr[0] = null;
                return;
        }
    }
}
