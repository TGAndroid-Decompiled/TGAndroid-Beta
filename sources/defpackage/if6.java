package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class if6 {
    public final xd5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public if6(xd5 xd5Var) {
        this.a = xd5Var;
    }

    public static boolean a() {
        if (!DictationAsr.O() || !ij7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
