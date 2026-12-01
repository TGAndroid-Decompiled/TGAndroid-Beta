package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class rta implements Runnable {
    public final byte a;
    public final vta b;

    public rta(vta vtaVar, byte b) {
        this.a = b;
        this.b = vtaVar;
    }

    @Override
    public final void run() {
        va vaVar;
        qec qecVar;
        byte b = this.a;
        vta vtaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(vtaVar.n, DictationAsr.I()) && vtaVar.getParentActivity() != null && vtaVar.a != null) {
                    vtaVar.e0(vtaVar.getParentActivity());
                    vtaVar.a.g3.O(true);
                    return;
                } else if (vtaVar.s != DictationAsr.l() && (vaVar = vtaVar.a) != null && (qecVar = vaVar.g3) != null) {
                    qecVar.O(true);
                    return;
                } else {
                    vtaVar.g0();
                    return;
                }
            default:
                vtaVar.showDialog(new op8((e) vtaVar, 8, true));
                return;
        }
    }
}
