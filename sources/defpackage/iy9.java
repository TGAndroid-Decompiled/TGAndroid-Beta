package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class iy9 implements TextView.OnEditorActionListener {
    public final byte a;
    public final ce b;

    public iy9(ce ceVar, byte b) {
        this.a = b;
        this.b = ceVar;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        ce ceVar = this.b;
        switch (b) {
            case 0:
                am.w1(textView);
                View d = ceVar.d(-1);
                if (d != null) {
                    d.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                ceVar.d(-1).callOnClick();
                return true;
        }
    }
}
