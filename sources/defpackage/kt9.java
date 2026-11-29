package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class kt9 implements TextView.OnEditorActionListener {
    public final byte a;
    public final ie b;

    public kt9(ie ieVar, byte b) {
        this.a = b;
        this.b = ieVar;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        ie ieVar = this.b;
        switch (b) {
            case 0:
                hm.t1(textView);
                View c = ieVar.c(-1);
                if (c != null) {
                    c.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                ieVar.c(-1).callOnClick();
                return true;
        }
    }
}
