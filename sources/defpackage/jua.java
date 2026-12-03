package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class jua implements Runnable {
    public final byte a;
    public final nua b;

    public jua(nua nuaVar, byte b) {
        this.a = b;
        this.b = nuaVar;
    }

    @Override
    public final void run() {
        wa waVar;
        kfc kfcVar;
        byte b = this.a;
        nua nuaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(nuaVar.n, DictationAsr.L()) && nuaVar.getParentActivity() != null && nuaVar.a != null) {
                    nuaVar.e0(nuaVar.getParentActivity());
                    nuaVar.a.g3.O(true);
                    nuaVar.f0();
                    return;
                } else if (nuaVar.w != DictationAsr.l() && (waVar = nuaVar.a) != null && (kfcVar = waVar.g3) != null) {
                    kfcVar.O(true);
                    return;
                } else {
                    nuaVar.h0();
                    return;
                }
            case 1:
                nuaVar.showDialog(new cq8((e) nuaVar, 8, true));
                return;
            default:
                nuaVar.h0();
                return;
        }
    }
}
