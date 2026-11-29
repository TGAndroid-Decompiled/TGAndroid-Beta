package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class ln3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final t5c c;

    public ln3(boolean[] zArr, t5c t5cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = t5cVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                t5c t5cVar = this.c;
                un3[] un3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    t5cVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                t5c t5cVar2 = this.c;
                un3[] un3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    t5cVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
