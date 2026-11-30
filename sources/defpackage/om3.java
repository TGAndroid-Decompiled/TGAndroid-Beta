package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class om3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final j5c c;

    public om3(boolean[] zArr, j5c j5cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = j5cVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                j5c j5cVar = this.c;
                xm3[] xm3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    j5cVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                j5c j5cVar2 = this.c;
                xm3[] xm3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    j5cVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
