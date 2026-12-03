package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class uc6 {
    public final jb5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public uc6(jb5 jb5Var) {
        this.a = jb5Var;
    }

    public static boolean a() {
        if (!DictationAsr.K() || !ah7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
