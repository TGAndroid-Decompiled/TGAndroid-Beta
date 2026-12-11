package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class jo3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final yac c;

    public jo3(boolean[] zArr, yac yacVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = yacVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                yac yacVar = this.c;
                uo3[] uo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    yacVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                yac yacVar2 = this.c;
                uo3[] uo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    yacVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
