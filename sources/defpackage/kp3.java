package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class kp3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final y0f c;

    public kp3(boolean[] zArr, y0f y0fVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = y0fVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                y0f y0fVar = this.c;
                yp3[] yp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    y0fVar.a(null, null, true);
                    return;
                }
                return;
            case 1:
                boolean[] zArr2 = this.b;
                y0f y0fVar2 = this.c;
                yp3[] yp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    y0fVar2.a(null, null, true);
                    return;
                }
                return;
            case 2:
                boolean[] zArr3 = this.b;
                y0f y0fVar3 = this.c;
                yp3[] yp3VarArr3 = DictationAsr.a;
                if (!zArr3[0]) {
                    y0fVar3.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr4 = this.b;
                y0f y0fVar4 = this.c;
                yp3[] yp3VarArr4 = DictationAsr.a;
                if (!zArr4[0]) {
                    y0fVar4.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
