package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class co3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final q8c c;

    public co3(boolean[] zArr, q8c q8cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = q8cVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                q8c q8cVar = this.c;
                mo3[] mo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    q8cVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                q8c q8cVar2 = this.c;
                mo3[] mo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    q8cVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
