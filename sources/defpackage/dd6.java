package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class dd6 {
    public final rb5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public dd6(rb5 rb5Var) {
        this.a = rb5Var;
    }

    public static boolean a() {
        if (!DictationAsr.N() || !kh7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
