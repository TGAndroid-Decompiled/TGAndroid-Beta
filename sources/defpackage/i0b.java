package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class i0b implements Runnable {
    public final byte a;
    public final m0b b;

    public i0b(m0b m0bVar, byte b) {
        this.a = b;
        this.b = m0bVar;
    }

    @Override
    public final void run() {
        za zaVar;
        jmc jmcVar;
        byte b = this.a;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(m0bVar.f, DictationAsr.c0()) && m0bVar.getParentActivity() != null && m0bVar.a != null) {
                    m0bVar.f0(m0bVar.getParentActivity());
                    m0bVar.a.g3.O(true);
                    m0bVar.g0();
                    m0bVar.h0();
                    return;
                } else if (m0bVar.y != DictationAsr.s() && (zaVar = m0bVar.a) != null && (jmcVar = zaVar.g3) != null) {
                    jmcVar.O(true);
                    m0bVar.h0();
                    return;
                } else {
                    m0bVar.j0();
                    return;
                }
            case 1:
                m0bVar.showDialog(new lv8((e) m0bVar, 8, true));
                return;
            default:
                m0bVar.j0();
                return;
        }
    }
}
