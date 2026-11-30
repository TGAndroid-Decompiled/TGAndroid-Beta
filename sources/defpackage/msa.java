package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class msa implements Runnable {
    public final byte a;
    public final qsa b;

    public msa(qsa qsaVar, byte b) {
        this.a = b;
        this.b = qsaVar;
    }

    @Override
    public final void run() {
        wa waVar;
        jdc jdcVar;
        byte b = this.a;
        qsa qsaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(qsaVar.n, DictationAsr.I()) && qsaVar.getParentActivity() != null && qsaVar.a != null) {
                    qsaVar.d0(qsaVar.getParentActivity());
                    qsaVar.a.g3.O(true);
                    return;
                } else if (qsaVar.s != DictationAsr.l() && (waVar = qsaVar.a) != null && (jdcVar = waVar.g3) != null) {
                    jdcVar.O(true);
                    return;
                } else {
                    qsaVar.f0();
                    return;
                }
            default:
                qsaVar.showDialog(new io8((e) qsaVar, 8, true));
                return;
        }
    }
}
