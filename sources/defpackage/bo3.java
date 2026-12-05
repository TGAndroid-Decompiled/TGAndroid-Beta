package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class bo3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final eac c;

    public bo3(boolean[] zArr, eac eacVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = eacVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                eac eacVar = this.c;
                mo3[] mo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    eacVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                eac eacVar2 = this.c;
                mo3[] mo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    eacVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
