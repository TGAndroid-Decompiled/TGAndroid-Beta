package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class sf6 {
    public final qe5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public sf6(qe5 qe5Var) {
        this.a = qe5Var;
    }

    public static boolean a() {
        if (!DictationAsr.a0() || !mk7.g1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
