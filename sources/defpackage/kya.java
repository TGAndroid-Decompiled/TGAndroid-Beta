package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class kya implements Runnable {
    public final byte a;
    public final oya b;

    public kya(oya oyaVar, byte b) {
        this.a = b;
        this.b = oyaVar;
    }

    @Override
    public final void run() {
        za zaVar;
        vjc vjcVar;
        byte b = this.a;
        oya oyaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(oyaVar.f, DictationAsr.S()) && oyaVar.getParentActivity() != null && oyaVar.a != null) {
                    oyaVar.g0(oyaVar.getParentActivity());
                    oyaVar.a.h3.O(true);
                    oyaVar.h0();
                    oyaVar.i0();
                    return;
                } else if (oyaVar.y != DictationAsr.m() && (zaVar = oyaVar.a) != null && (vjcVar = zaVar.h3) != null) {
                    vjcVar.O(true);
                    oyaVar.i0();
                    return;
                } else {
                    oyaVar.k0();
                    return;
                }
            case 1:
                oyaVar.showDialog(new ut8((e) oyaVar, 8, true));
                return;
            default:
                oyaVar.k0();
                return;
        }
    }
}
