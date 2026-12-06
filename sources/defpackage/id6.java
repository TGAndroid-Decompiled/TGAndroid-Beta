package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class id6 {
    public final xb5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public id6(xb5 xb5Var) {
        this.a = xb5Var;
    }

    public static boolean a() {
        if (!DictationAsr.N() || !qh7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
