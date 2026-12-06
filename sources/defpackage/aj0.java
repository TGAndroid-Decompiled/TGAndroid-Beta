package defpackage;

import org.telegram.messenger.a;
public final class aj0 implements Runnable {
    public final byte a;
    public final wd[] b;

    public aj0(wd[] wdVarArr, byte b) {
        this.a = b;
        this.b = wdVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wd[] wdVarArr = this.b;
        switch (b) {
            case 0:
                wd wdVar = new wd(3, null, a.b);
                wdVarArr[0] = wdVar;
                wdVar.t(500L);
                return;
            case 1:
                wd wdVar2 = wdVarArr[0];
                if (wdVar2 != null) {
                    wdVar2.dismiss();
                    return;
                }
                return;
            case 2:
                try {
                    wdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                wdVarArr[0] = null;
                return;
            case 3:
                try {
                    wdVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                wdVarArr[0] = null;
                return;
            case 4:
                ul.e3(new aj0(wdVarArr, (byte) 6));
                return;
            case 5:
                ul.e3(new aj0(wdVarArr, (byte) 7));
                return;
            case 6:
                wdVarArr[0].dismiss();
                return;
            case 7:
                wdVarArr[0].dismiss();
                return;
            case 8:
                wd wdVar3 = wdVarArr[0];
                if (wdVar3 != null) {
                    wdVar3.dismiss();
                    return;
                }
                return;
            case 9:
                try {
                    wdVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                wdVarArr[0] = null;
                return;
            default:
                try {
                    wdVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                wdVarArr[0] = null;
                return;
        }
    }
}
