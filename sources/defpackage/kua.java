package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class kua implements Runnable {
    public final byte a;
    public final oua b;

    public kua(oua ouaVar, byte b) {
        this.a = b;
        this.b = ouaVar;
    }

    @Override
    public final void run() {
        wa waVar;
        lfc lfcVar;
        byte b = this.a;
        oua ouaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(ouaVar.n, DictationAsr.M()) && ouaVar.getParentActivity() != null && ouaVar.a != null) {
                    ouaVar.e0(ouaVar.getParentActivity());
                    ouaVar.a.g3.O(true);
                    ouaVar.f0();
                    ouaVar.g0();
                    return;
                } else if (ouaVar.x != DictationAsr.l() && (waVar = ouaVar.a) != null && (lfcVar = waVar.g3) != null) {
                    lfcVar.O(true);
                    ouaVar.g0();
                    return;
                } else {
                    ouaVar.i0();
                    return;
                }
            case 1:
                ouaVar.showDialog(new dq8((e) ouaVar, 8, true));
                return;
            default:
                ouaVar.i0();
                return;
        }
    }
}
