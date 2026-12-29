package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class u0a implements TextView.OnEditorActionListener {
    public final byte a;
    public final ze b;

    public u0a(ze zeVar, byte b) {
        this.a = b;
        this.b = zeVar;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        ze zeVar = this.b;
        switch (b) {
            case 0:
                nm.x1(textView);
                View d = zeVar.d(-1);
                if (d != null) {
                    d.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                zeVar.d(-1).callOnClick();
                return true;
        }
    }
}
