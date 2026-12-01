package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class qta implements Runnable {
    public final byte a;
    public final uta b;

    public qta(uta utaVar, byte b) {
        this.a = b;
        this.b = utaVar;
    }

    @Override
    public final void run() {
        va vaVar;
        oec oecVar;
        byte b = this.a;
        uta utaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(utaVar.n, DictationAsr.I()) && utaVar.getParentActivity() != null && utaVar.a != null) {
                    utaVar.d0(utaVar.getParentActivity());
                    utaVar.a.g3.O(true);
                    return;
                } else if (utaVar.s != DictationAsr.l() && (vaVar = utaVar.a) != null && (oecVar = vaVar.g3) != null) {
                    oecVar.O(true);
                    return;
                } else {
                    utaVar.f0();
                    return;
                }
            default:
                utaVar.showDialog(new np8((e) utaVar, 8, true));
                return;
        }
    }
}
