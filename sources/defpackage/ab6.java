package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class ab6 {
    public final q95 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public ab6(q95 q95Var) {
        this.a = q95Var;
    }

    public static boolean a() {
        if (!DictationAsr.G() || !ef7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
