package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class ec6 {
    public final wb5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public ec6(wb5 wb5Var) {
        this.a = wb5Var;
    }

    public static boolean a() {
        if (!DictationAsr.a0() || !gg7.g1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
