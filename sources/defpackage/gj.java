package defpackage;

import android.view.KeyEvent;
import android.widget.TextView;
public final class gj implements TextView.OnEditorActionListener {
    public final byte a;

    public gj(byte b) {
        this.a = b;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                an.x1(textView);
                return false;
            case 1:
                if (i != 6) {
                    return false;
                }
                an.x1(textView);
                return true;
            case 2:
                if (i == 6) {
                    textView.clearFocus();
                    an.x1(textView);
                }
                return false;
            case 3:
                if (i == 6) {
                    textView.clearFocus();
                    an.x1(textView);
                }
                return false;
            case 4:
                if (i != 6) {
                    return false;
                }
                an.x1(textView);
                return true;
            default:
                if (i != 6) {
                    return false;
                }
                an.x1(textView);
                return true;
        }
    }
}
