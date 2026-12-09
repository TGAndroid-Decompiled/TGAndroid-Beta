package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class bxa implements Runnable {
    public final byte a;
    public final fxa b;

    public bxa(fxa fxaVar, byte b) {
        this.a = b;
        this.b = fxaVar;
    }

    @Override
    public final void run() {
        za zaVar;
        bic bicVar;
        byte b = this.a;
        fxa fxaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(fxaVar.n, DictationAsr.P()) && fxaVar.getParentActivity() != null && fxaVar.a != null) {
                    fxaVar.e0(fxaVar.getParentActivity());
                    fxaVar.a.h3.O(true);
                    fxaVar.f0();
                    fxaVar.g0();
                    return;
                } else if (fxaVar.x != DictationAsr.m() && (zaVar = fxaVar.a) != null && (bicVar = zaVar.h3) != null) {
                    bicVar.O(true);
                    fxaVar.g0();
                    return;
                } else {
                    fxaVar.i0();
                    return;
                }
            case 1:
                fxaVar.showDialog(new ys8((e) fxaVar, 8, true));
                return;
            default:
                fxaVar.i0();
                return;
        }
    }
}
