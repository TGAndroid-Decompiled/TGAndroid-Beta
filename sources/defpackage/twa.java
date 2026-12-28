package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class twa implements Runnable {
    public final byte a;
    public final xwa b;

    public twa(xwa xwaVar, byte b) {
        this.a = b;
        this.b = xwaVar;
    }

    @Override
    public final void run() {
        xa xaVar;
        o4f o4fVar;
        byte b = this.a;
        xwa xwaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(xwaVar.f, DictationAsr.c0()) && xwaVar.getParentActivity() != null && xwaVar.a != null) {
                    xwaVar.n0(xwaVar.getParentActivity());
                    xwaVar.a.j3.O(true);
                    xwaVar.o0();
                    xwaVar.p0();
                    return;
                } else if (xwaVar.y != DictationAsr.s() && (xaVar = xwaVar.a) != null && (o4fVar = xaVar.j3) != null) {
                    o4fVar.O(true);
                    xwaVar.p0();
                    return;
                } else {
                    xwaVar.r0();
                    return;
                }
            case 1:
                xwaVar.showDialog(new lt8((e) xwaVar, 8, true));
                return;
            default:
                xwaVar.r0();
                return;
        }
    }
}
