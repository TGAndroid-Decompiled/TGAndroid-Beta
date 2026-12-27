package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class v7b implements Runnable {
    public final byte a;
    public final z7b b;

    public v7b(z7b z7bVar, byte b) {
        this.a = b;
        this.b = z7bVar;
    }

    @Override
    public final void run() {
        za zaVar;
        wde wdeVar;
        byte b = this.a;
        z7b z7bVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(z7bVar.f, DictationAsr.c0()) && z7bVar.getParentActivity() != null && z7bVar.a != null) {
                    z7bVar.n0(z7bVar.getParentActivity());
                    z7bVar.a.j3.O(true);
                    z7bVar.o0();
                    z7bVar.p0();
                    return;
                } else if (z7bVar.y != DictationAsr.s() && (zaVar = z7bVar.a) != null && (wdeVar = zaVar.j3) != null) {
                    wdeVar.O(true);
                    z7bVar.p0();
                    return;
                } else {
                    z7bVar.r0();
                    return;
                }
            case 1:
                z7bVar.showDialog(new w19((e) z7bVar, 8, true));
                return;
            default:
                z7bVar.r0();
                return;
        }
    }
}
