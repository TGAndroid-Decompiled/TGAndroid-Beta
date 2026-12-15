package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class bp3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ycc c;

    public bp3(boolean[] zArr, ycc yccVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = yccVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                ycc yccVar = this.c;
                jp3[] jp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    yccVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                ycc yccVar2 = this.c;
                jp3[] jp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    yccVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
