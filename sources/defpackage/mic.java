package defpackage;

import android.text.PrecomputedText;
public final class mic extends um7 {
    @Override
    public final boolean c(CharSequence charSequence) {
        if (!(charSequence instanceof PrecomputedText)) {
            return false;
        }
        return true;
    }
}
