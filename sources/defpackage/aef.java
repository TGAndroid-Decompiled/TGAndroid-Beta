package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public abstract class aef {
    public static boolean a() {
        if (lj7.e1().getBoolean("asr_live_text", true) && DictationAsr.P()) {
            return true;
        }
        return false;
    }
}
