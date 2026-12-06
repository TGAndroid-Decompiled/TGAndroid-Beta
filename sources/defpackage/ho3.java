package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class ho3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final kac c;

    public ho3(boolean[] zArr, kac kacVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = kacVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                kac kacVar = this.c;
                so3[] so3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    kacVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                kac kacVar2 = this.c;
                so3[] so3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    kacVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
