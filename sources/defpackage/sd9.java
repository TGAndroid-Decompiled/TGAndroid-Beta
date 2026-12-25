package defpackage;

import android.widget.Button;
import android.widget.TextView;
public final class sd9 extends TextView {
    @Override
    public final CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }
}
