package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class bo3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final p8c c;

    public bo3(boolean[] zArr, p8c p8cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = p8cVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                p8c p8cVar = this.c;
                lo3[] lo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    p8cVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                p8c p8cVar2 = this.c;
                lo3[] lo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    p8cVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
