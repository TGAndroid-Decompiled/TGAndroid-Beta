package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class fwa implements Runnable {
    public final byte a;
    public final jwa b;

    public fwa(jwa jwaVar, byte b) {
        this.a = b;
        this.b = jwaVar;
    }

    @Override
    public final void run() {
        ya yaVar;
        hhc hhcVar;
        byte b = this.a;
        jwa jwaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(jwaVar.n, DictationAsr.P()) && jwaVar.getParentActivity() != null && jwaVar.a != null) {
                    jwaVar.e0(jwaVar.getParentActivity());
                    jwaVar.a.h3.O(true);
                    jwaVar.f0();
                    jwaVar.g0();
                    return;
                } else if (jwaVar.x != DictationAsr.m() && (yaVar = jwaVar.a) != null && (hhcVar = yaVar.h3) != null) {
                    hhcVar.O(true);
                    jwaVar.g0();
                    return;
                } else {
                    jwaVar.i0();
                    return;
                }
            case 1:
                jwaVar.showDialog(new tr8((e) jwaVar, 8, true));
                return;
            default:
                jwaVar.i0();
                return;
        }
    }
}
