package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class kn3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final v7c c;

    public kn3(boolean[] zArr, v7c v7cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = v7cVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                v7c v7cVar = this.c;
                tn3[] tn3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    v7cVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                v7c v7cVar2 = this.c;
                tn3[] tn3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    v7cVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
