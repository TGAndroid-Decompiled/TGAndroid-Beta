package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public abstract class a6f {
    public static boolean a() {
        if (ye7.f1().getBoolean("asr_live_text", true) && DictationAsr.G()) {
            return true;
        }
        return false;
    }
}
