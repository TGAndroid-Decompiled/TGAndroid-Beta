package defpackage;

import android.text.PrecomputedText;
public final class c5f extends k1i {
    @Override
    public final boolean i(CharSequence charSequence) {
        if (!(charSequence instanceof PrecomputedText)) {
            return false;
        }
        return true;
    }
}
