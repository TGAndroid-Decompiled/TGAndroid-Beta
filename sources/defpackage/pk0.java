package defpackage;

import org.telegram.messenger.a;
public final class pk0 implements Runnable {
    public final byte a;
    public final df[] b;

    public pk0(df[] dfVarArr, byte b) {
        this.a = b;
        this.b = dfVarArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        df[] dfVarArr = this.b;
        switch (b) {
            case 0:
                df dfVar = new df(3, null, a.b);
                dfVarArr[0] = dfVar;
                dfVar.r(500L);
                return;
            case 1:
                df dfVar2 = dfVarArr[0];
                if (dfVar2 != null) {
                    dfVar2.dismiss();
                    return;
                }
                return;
            case 2:
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                dfVarArr[0] = null;
                return;
            case 3:
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                dfVarArr[0] = null;
                return;
            case 4:
                an.h3(new pk0(dfVarArr, (byte) 6));
                return;
            case 5:
                an.h3(new pk0(dfVarArr, (byte) 7));
                return;
            case 6:
                dfVarArr[0].dismiss();
                return;
            case 7:
                dfVarArr[0].dismiss();
                return;
            case 8:
                df dfVar3 = dfVarArr[0];
                if (dfVar3 != null) {
                    dfVar3.dismiss();
                    return;
                }
                return;
            case 9:
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                dfVarArr[0] = null;
                return;
            default:
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                dfVarArr[0] = null;
                return;
        }
    }
}
