package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class rm3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final q6c c;

    public rm3(boolean[] zArr, q6c q6cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = q6cVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                q6c q6cVar = this.c;
                an3[] an3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    q6cVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                q6c q6cVar2 = this.c;
                an3[] an3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    q6cVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
