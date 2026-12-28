package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class of6 {
    public final oe5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public of6(oe5 oe5Var) {
        this.a = oe5Var;
    }

    public static boolean a() {
        if (!DictationAsr.a0() || !gj7.g1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
