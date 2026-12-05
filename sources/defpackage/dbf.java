package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public abstract class dbf {
    public static boolean a() {
        if (kh7.e1().getBoolean("asr_live_text", true) && DictationAsr.N()) {
            return true;
        }
        return false;
    }
}
