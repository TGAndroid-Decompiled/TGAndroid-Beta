package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class qr3 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final llc c;

    public qr3(boolean[] zArr, llc llcVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = llcVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                llc llcVar = this.c;
                yr3[] yr3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    llcVar.a(null, null, true);
                    return;
                }
                return;
            default:
                boolean[] zArr2 = this.b;
                llc llcVar2 = this.c;
                yr3[] yr3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    llcVar2.a(null, null, true);
                    return;
                }
                return;
        }
    }
}
