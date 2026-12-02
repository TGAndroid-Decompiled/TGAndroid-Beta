package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class cw9 implements TextView.OnEditorActionListener {
    public final byte a;
    public final pd b;

    public cw9(pd pdVar, byte b) {
        this.a = b;
        this.b = pdVar;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        pd pdVar = this.b;
        switch (b) {
            case 0:
                ol.u1(textView);
                View c = pdVar.c(-1);
                if (c != null) {
                    c.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                pdVar.c(-1).callOnClick();
                return true;
        }
    }
}
