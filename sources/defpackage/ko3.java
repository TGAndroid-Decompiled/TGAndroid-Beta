package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class ko3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ebc c;

    public ko3(boolean[] zArr, ebc ebcVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ebcVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                ebc ebcVar = this.c;
                vo3[] vo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    ebcVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                ebc ebcVar2 = this.c;
                vo3[] vo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    ebcVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
