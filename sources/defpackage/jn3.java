package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class jn3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final s7c c;

    public jn3(boolean[] zArr, s7c s7cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = s7cVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                s7c s7cVar = this.c;
                sn3[] sn3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    s7cVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                s7c s7cVar2 = this.c;
                sn3[] sn3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    s7cVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
