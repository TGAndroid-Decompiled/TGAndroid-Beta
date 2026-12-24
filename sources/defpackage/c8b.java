package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class c8b implements Runnable {
    public final byte a;
    public final g8b b;

    public c8b(g8b g8bVar, byte b) {
        this.a = b;
        this.b = g8bVar;
    }

    @Override
    public final void run() {
        za zaVar;
        suc sucVar;
        byte b = this.a;
        g8b g8bVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(g8bVar.f, DictationAsr.c0()) && g8bVar.getParentActivity() != null && g8bVar.a != null) {
                    g8bVar.m0(g8bVar.getParentActivity());
                    g8bVar.a.j3.O(true);
                    g8bVar.n0();
                    g8bVar.o0();
                    return;
                } else if (g8bVar.y != DictationAsr.s() && (zaVar = g8bVar.a) != null && (sucVar = zaVar.j3) != null) {
                    sucVar.O(true);
                    g8bVar.o0();
                    return;
                } else {
                    g8bVar.q0();
                    return;
                }
            case 1:
                g8bVar.showDialog(new z19((e) g8bVar, 8, true));
                return;
            default:
                g8bVar.q0();
                return;
        }
    }
}
