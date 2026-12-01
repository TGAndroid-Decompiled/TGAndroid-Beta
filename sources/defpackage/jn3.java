package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class jn3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final x7c c;

    public jn3(boolean[] zArr, x7c x7cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = x7cVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                x7c x7cVar = this.c;
                sn3[] sn3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    x7cVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                x7c x7cVar2 = this.c;
                sn3[] sn3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    x7cVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
