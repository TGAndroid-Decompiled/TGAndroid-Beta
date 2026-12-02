package defpackage;

import org.telegram.messenger.a;
public final class ui0 implements Runnable {
    public final byte a;
    public final pd[] b;

    public ui0(pd[] pdVarArr, byte b) {
        this.a = b;
        this.b = pdVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pd[] pdVarArr = this.b;
        switch (b) {
            case 0:
                pd pdVar = new pd(3, null, a.b);
                pdVarArr[0] = pdVar;
                pdVar.q(500L);
                return;
            case 1:
                pd pdVar2 = pdVarArr[0];
                if (pdVar2 != null) {
                    pdVar2.dismiss();
                    return;
                }
                return;
            case 2:
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                pdVarArr[0] = null;
                return;
            case 3:
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                pdVarArr[0] = null;
                return;
            case 4:
                ol.d3(new ui0(pdVarArr, (byte) 6));
                return;
            case 5:
                ol.d3(new ui0(pdVarArr, (byte) 7));
                return;
            case 6:
                pdVarArr[0].dismiss();
                return;
            case 7:
                pdVarArr[0].dismiss();
                return;
            case 8:
                pd pdVar3 = pdVarArr[0];
                if (pdVar3 != null) {
                    pdVar3.dismiss();
                    return;
                }
                return;
            case 9:
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                pdVarArr[0] = null;
                return;
            default:
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                pdVarArr[0] = null;
                return;
        }
    }
}
