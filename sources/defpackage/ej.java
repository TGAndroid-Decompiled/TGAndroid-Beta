package defpackage;

import android.widget.Button;
import android.widget.TextView;
public final class ej extends TextView {
    @Override
    public final CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }
}
