package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import org.telegram.ui.Dictation.DictationAsr;
public final class me6 {
    public final cd5 a;
    public boolean c;
    public volatile boolean d;
    public Thread e;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public long f = 1;

    public me6(cd5 cd5Var) {
        this.a = cd5Var;
    }

    public static boolean a() {
        if (!DictationAsr.N() || !li7.e1().getBoolean("asr_live_captions", false)) {
            return false;
        }
        return true;
    }
}
