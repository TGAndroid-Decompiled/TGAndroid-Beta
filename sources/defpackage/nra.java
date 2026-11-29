package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class nra implements Runnable {
    public final byte a;
    public final rra b;

    public nra(rra rraVar, byte b) {
        this.a = b;
        this.b = rraVar;
    }

    @Override
    public final void run() {
        wa waVar;
        ncc nccVar;
        byte b = this.a;
        rra rraVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(rraVar.n, DictationAsr.I()) && rraVar.getParentActivity() != null && rraVar.a != null) {
                    rraVar.e0(rraVar.getParentActivity());
                    rraVar.a.g3.O(true);
                    return;
                } else if (rraVar.s != DictationAsr.l() && (waVar = rraVar.a) != null && (nccVar = waVar.g3) != null) {
                    nccVar.O(true);
                    return;
                } else {
                    rraVar.g0();
                    return;
                }
            default:
                rraVar.showDialog(new jn8((e) rraVar, 8, true));
                return;
        }
    }
}
