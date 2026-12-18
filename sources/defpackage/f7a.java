package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class f7a implements TextView.OnEditorActionListener {
    public final byte a;
    public final ee b;

    public f7a(ee eeVar, byte b) {
        this.a = b;
        this.b = eeVar;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        ee eeVar = this.b;
        switch (b) {
            case 0:
                cm.w1(textView);
                View d = eeVar.d(-1);
                if (d != null) {
                    d.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                eeVar.d(-1).callOnClick();
                return true;
        }
    }
}
