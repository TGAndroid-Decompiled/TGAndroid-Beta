package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class m1a implements TextView.OnEditorActionListener {
    public final byte a;
    public final de b;

    public m1a(de deVar, byte b) {
        this.a = b;
        this.b = deVar;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        de deVar = this.b;
        switch (b) {
            case 0:
                bm.x1(textView);
                View d = deVar.d(-1);
                if (d != null) {
                    d.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                deVar.d(-1).callOnClick();
                return true;
        }
    }
}
