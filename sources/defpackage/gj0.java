package defpackage;

import org.telegram.messenger.a;
public final class gj0 implements Runnable {
    public final byte a;
    public final ce[] b;

    public gj0(ce[] ceVarArr, byte b) {
        this.a = b;
        this.b = ceVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ce[] ceVarArr = this.b;
        switch (b) {
            case 0:
                ce ceVar = new ce(3, null, a.b);
                ceVarArr[0] = ceVar;
                ceVar.r(500L);
                return;
            case 1:
                ce ceVar2 = ceVarArr[0];
                if (ceVar2 != null) {
                    ceVar2.dismiss();
                    return;
                }
                return;
            case 2:
                try {
                    ceVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                ceVarArr[0] = null;
                return;
            case 3:
                try {
                    ceVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                ceVarArr[0] = null;
                return;
            case 4:
                am.f3(new gj0(ceVarArr, (byte) 6));
                return;
            case 5:
                am.f3(new gj0(ceVarArr, (byte) 7));
                return;
            case 6:
                ceVarArr[0].dismiss();
                return;
            case 7:
                ceVarArr[0].dismiss();
                return;
            case 8:
                ce ceVar3 = ceVarArr[0];
                if (ceVar3 != null) {
                    ceVar3.dismiss();
                    return;
                }
                return;
            case 9:
                try {
                    ceVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                ceVarArr[0] = null;
                return;
            default:
                try {
                    ceVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                ceVarArr[0] = null;
                return;
        }
    }
}
