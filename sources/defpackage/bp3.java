package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class bp3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final adc c;

    public bp3(boolean[] zArr, adc adcVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = adcVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                adc adcVar = this.c;
                jp3[] jp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    adcVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                adc adcVar2 = this.c;
                jp3[] jp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    adcVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
