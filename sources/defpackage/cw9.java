package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class cw9 implements TextView.OnEditorActionListener {
    public final byte a;
    public final qd b;

    public cw9(qd qdVar, byte b) {
        this.a = b;
        this.b = qdVar;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        qd qdVar = this.b;
        switch (b) {
            case 0:
                pl.v1(textView);
                View c = qdVar.c(-1);
                if (c != null) {
                    c.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                qdVar.c(-1).callOnClick();
                return true;
        }
    }
}
