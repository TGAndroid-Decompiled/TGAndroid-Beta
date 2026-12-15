package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class lf6 {
    public final ae5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public lf6(ae5 ae5Var) {
        this.a = ae5Var;
    }

    public static boolean a() {
        if (!DictationAsr.Q() || !mj7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
