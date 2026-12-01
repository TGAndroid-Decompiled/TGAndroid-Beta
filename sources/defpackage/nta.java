package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class nta implements Runnable {
    public final byte a;
    public final rta b;

    public nta(rta rtaVar, byte b) {
        this.a = b;
        this.b = rtaVar;
    }

    @Override
    public final void run() {
        va vaVar;
        lec lecVar;
        byte b = this.a;
        rta rtaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(rtaVar.n, DictationAsr.I()) && rtaVar.getParentActivity() != null && rtaVar.a != null) {
                    rtaVar.d0(rtaVar.getParentActivity());
                    rtaVar.a.g3.O(true);
                    return;
                } else if (rtaVar.s != DictationAsr.l() && (vaVar = rtaVar.a) != null && (lecVar = vaVar.g3) != null) {
                    lecVar.O(true);
                    return;
                } else {
                    rtaVar.f0();
                    return;
                }
            default:
                rtaVar.showDialog(new kp8((e) rtaVar, 8, true));
                return;
        }
    }
}
