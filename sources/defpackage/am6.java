package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class am6 {
    public final ck5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public am6(ck5 ck5Var) {
        this.a = ck5Var;
    }

    public static boolean a() {
        if (!DictationAsr.a0() || !pq7.f1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
