package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public abstract class h7f {
    public static boolean a() {
        if (ef7.e1().getBoolean("asr_live_text", true) && DictationAsr.G()) {
            return true;
        }
        return false;
    }
}
