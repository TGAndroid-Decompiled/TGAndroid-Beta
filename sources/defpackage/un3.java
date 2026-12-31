package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class un3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final i9f c;

    public un3(boolean[] zArr, i9f i9fVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = i9fVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                i9f i9fVar = this.c;
                io3[] io3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    i9fVar.a(null, null, true);
                    return;
                }
                return;
            case 1:
                boolean[] zArr2 = this.b;
                i9f i9fVar2 = this.c;
                io3[] io3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    i9fVar2.a(null, null, true);
                    return;
                }
                return;
            case 2:
                boolean[] zArr3 = this.b;
                i9f i9fVar3 = this.c;
                io3[] io3VarArr3 = DictationAsr.a;
                if (!zArr3[0]) {
                    i9fVar3.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr4 = this.b;
                i9f i9fVar4 = this.c;
                io3[] io3VarArr4 = DictationAsr.a;
                if (!zArr4[0]) {
                    i9fVar4.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
