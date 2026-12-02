package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class tc6 {
    public final ib5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public tc6(ib5 ib5Var) {
        this.a = ib5Var;
    }

    public static boolean a() {
        if (!DictationAsr.J() || !zg7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
