package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class eya implements Runnable {
    public final byte a;
    public final iya b;

    public eya(iya iyaVar, byte b) {
        this.a = b;
        this.b = iyaVar;
    }

    @Override
    public final void run() {
        za zaVar;
        kjc kjcVar;
        byte b = this.a;
        iya iyaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(iyaVar.n, DictationAsr.Q()) && iyaVar.getParentActivity() != null && iyaVar.a != null) {
                    iyaVar.f0(iyaVar.getParentActivity());
                    iyaVar.a.h3.O(true);
                    iyaVar.g0();
                    iyaVar.h0();
                    return;
                } else if (iyaVar.x != DictationAsr.m() && (zaVar = iyaVar.a) != null && (kjcVar = zaVar.h3) != null) {
                    kjcVar.O(true);
                    iyaVar.h0();
                    return;
                } else {
                    iyaVar.j0();
                    return;
                }
            case 1:
                iyaVar.showDialog(new ot8((e) iyaVar, 8, true));
                return;
            default:
                iyaVar.j0();
                return;
        }
    }
}
