package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class rk6 {
    public final vi5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public rk6(vi5 vi5Var) {
        this.a = vi5Var;
    }

    public static boolean a() {
        if (!DictationAsr.Q() || !ep7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
