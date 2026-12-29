package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class oya implements Runnable {
    public final byte a;
    public final sya b;

    public oya(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override
    public final void run() {
        xa xaVar;
        f8f f8fVar;
        byte b = this.a;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(syaVar.f, DictationAsr.c0()) && syaVar.getParentActivity() != null && syaVar.a != null) {
                    syaVar.n0(syaVar.getParentActivity());
                    syaVar.a.j3.O(true);
                    syaVar.o0();
                    syaVar.p0();
                    return;
                } else if (syaVar.y != DictationAsr.s() && (xaVar = syaVar.a) != null && (f8fVar = xaVar.j3) != null) {
                    f8fVar.O(true);
                    syaVar.p0();
                    return;
                } else {
                    syaVar.r0();
                    return;
                }
            case 1:
                syaVar.showDialog(new dv8((e) syaVar, 8, true));
                return;
            default:
                syaVar.r0();
                return;
        }
    }
}
