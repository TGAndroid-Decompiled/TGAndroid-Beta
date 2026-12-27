package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class ul6 {
    public final tj5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public ul6(tj5 tj5Var) {
        this.a = tj5Var;
    }

    public static boolean a() {
        if (!DictationAsr.a0() || !kq7.g1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
