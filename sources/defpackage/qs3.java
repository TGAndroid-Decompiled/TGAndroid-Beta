package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class qs3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final pnc c;

    public qs3(boolean[] zArr, pnc pncVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = pncVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                pnc pncVar = this.c;
                ft3[] ft3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    pncVar.a(null, null, true);
                    return;
                }
                return;
            case 1:
                boolean[] zArr2 = this.b;
                pnc pncVar2 = this.c;
                ft3[] ft3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    pncVar2.a(null, null, true);
                    return;
                }
                return;
            case 2:
                boolean[] zArr3 = this.b;
                pnc pncVar3 = this.c;
                ft3[] ft3VarArr3 = DictationAsr.a;
                if (!zArr3[0]) {
                    pncVar3.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr4 = this.b;
                pnc pncVar4 = this.c;
                ft3[] ft3VarArr4 = DictationAsr.a;
                if (!zArr4[0]) {
                    pncVar4.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
