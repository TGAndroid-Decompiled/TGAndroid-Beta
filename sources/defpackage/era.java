package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class era implements Runnable {
    public final byte a;
    public final ira b;

    public era(ira iraVar, byte b) {
        this.a = b;
        this.b = iraVar;
    }

    @Override
    public final void run() {
        va vaVar;
        ccc cccVar;
        byte b = this.a;
        ira iraVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(iraVar.n, DictationAsr.I()) && iraVar.getParentActivity() != null && iraVar.a != null) {
                    iraVar.c0(iraVar.getParentActivity());
                    iraVar.a.g3.O(true);
                    return;
                } else if (iraVar.s != DictationAsr.l() && (vaVar = iraVar.a) != null && (cccVar = vaVar.g3) != null) {
                    cccVar.O(true);
                    return;
                } else {
                    iraVar.e0();
                    return;
                }
            default:
                iraVar.showDialog(new an8((e) iraVar, 8, true));
                return;
        }
    }
}
