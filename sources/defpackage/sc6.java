package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class sc6 {
    public final hb5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public sc6(hb5 hb5Var) {
        this.a = hb5Var;
    }

    public static boolean a() {
        if (!DictationAsr.J() || !yg7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
