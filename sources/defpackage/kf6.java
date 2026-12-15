package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class kf6 {
    public final zd5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public kf6(zd5 zd5Var) {
        this.a = zd5Var;
    }

    public static boolean a() {
        if (!DictationAsr.P() || !lj7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
