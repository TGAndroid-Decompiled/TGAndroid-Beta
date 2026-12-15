package defpackage;

import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
public final class iya implements Runnable {
    public final byte a;
    public final mya b;

    public iya(mya myaVar, byte b) {
        this.a = b;
        this.b = myaVar;
    }

    @Override
    public final void run() {
        za zaVar;
        tjc tjcVar;
        byte b = this.a;
        mya myaVar = this.b;
        switch (b) {
            case 0:
                if (!Arrays.equals(myaVar.f, DictationAsr.S()) && myaVar.getParentActivity() != null && myaVar.a != null) {
                    myaVar.g0(myaVar.getParentActivity());
                    myaVar.a.h3.O(true);
                    myaVar.h0();
                    myaVar.i0();
                    return;
                } else if (myaVar.y != DictationAsr.m() && (zaVar = myaVar.a) != null && (tjcVar = zaVar.h3) != null) {
                    tjcVar.O(true);
                    myaVar.i0();
                    return;
                } else {
                    myaVar.k0();
                    return;
                }
            case 1:
                myaVar.showDialog(new st8((e) myaVar, 8, true));
                return;
            default:
                myaVar.k0();
                return;
        }
    }
}
