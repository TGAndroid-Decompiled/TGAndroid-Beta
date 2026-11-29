package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class sa6 {
    public final h95 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public sa6(h95 h95Var) {
        this.a = h95Var;
    }

    public static boolean a() {
        if (!DictationAsr.G() || !ye7.f1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
