package defpackage;

import android.text.PrecomputedText;
public final class t8f extends d5i {
    @Override
    public final boolean i(CharSequence charSequence) {
        if (!(charSequence instanceof PrecomputedText)) {
            return false;
        }
        return true;
    }
}
