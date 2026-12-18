package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class g6b implements Runnable {
    public final byte a;
    public final k6b b;

    public g6b(k6b k6bVar, byte b) {
        this.a = b;
        this.b = k6bVar;
    }

    @Override
    public final void run() {
        za zaVar;
        ksc kscVar;
        byte b = this.a;
        k6b k6bVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(k6bVar.f, DictationAsr.S()) && k6bVar.getParentActivity() != null && k6bVar.a != null) {
                    k6bVar.m0(k6bVar.getParentActivity());
                    k6bVar.a.k3.O(true);
                    k6bVar.n0();
                    k6bVar.o0();
                    return;
                } else if (k6bVar.y != DictationAsr.m() && (zaVar = k6bVar.a) != null && (kscVar = zaVar.k3) != null) {
                    kscVar.O(true);
                    k6bVar.o0();
                    return;
                } else {
                    k6bVar.q0();
                    return;
                }
            case 1:
                k6bVar.showDialog(new m09((e) k6bVar, 8, true));
                return;
            default:
                k6bVar.q0();
                return;
        }
    }
}
