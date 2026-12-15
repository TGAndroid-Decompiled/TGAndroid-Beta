package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class hya implements Runnable {
    public final byte a;
    public final lya b;

    public hya(lya lyaVar, byte b) {
        this.a = b;
        this.b = lyaVar;
    }

    @Override
    public final void run() {
        za zaVar;
        rjc rjcVar;
        byte b = this.a;
        lya lyaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(lyaVar.f, DictationAsr.R()) && lyaVar.getParentActivity() != null && lyaVar.a != null) {
                    lyaVar.g0(lyaVar.getParentActivity());
                    lyaVar.a.h3.O(true);
                    lyaVar.h0();
                    lyaVar.i0();
                    return;
                } else if (lyaVar.y != DictationAsr.m() && (zaVar = lyaVar.a) != null && (rjcVar = zaVar.h3) != null) {
                    rjcVar.O(true);
                    lyaVar.i0();
                    return;
                } else {
                    lyaVar.k0();
                    return;
                }
            case 1:
                lyaVar.showDialog(new rt8((e) lyaVar, 8, true));
                return;
            default:
                lyaVar.k0();
                return;
        }
    }
}
