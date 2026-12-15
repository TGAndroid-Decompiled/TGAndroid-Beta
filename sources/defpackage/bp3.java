package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class bp3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final cdc c;

    public bp3(boolean[] zArr, cdc cdcVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = cdcVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                cdc cdcVar = this.c;
                jp3[] jp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    cdcVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                cdc cdcVar2 = this.c;
                jp3[] jp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    cdcVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
