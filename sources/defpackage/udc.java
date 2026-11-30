package defpackage;

import android.text.PrecomputedText;
public final class udc extends cj7 {
    @Override
    public final boolean c(CharSequence charSequence) {
        if (!(charSequence instanceof PrecomputedText)) {
            return false;
        }
        return true;
    }
}
