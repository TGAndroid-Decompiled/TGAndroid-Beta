package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class nf6 {
    public final ce5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public nf6(ce5 ce5Var) {
        this.a = ce5Var;
    }

    public static boolean a() {
        if (!DictationAsr.Q() || !oj7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
