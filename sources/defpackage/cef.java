package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public abstract class cef {
    public static boolean a() {
        if (mj7.e1().getBoolean("asr_live_text", true) && DictationAsr.Q()) {
            return true;
        }
        return false;
    }
}
