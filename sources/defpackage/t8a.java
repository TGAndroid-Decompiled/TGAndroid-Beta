package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class t8a implements TextView.OnEditorActionListener {
    public final byte a;
    public final ef b;

    public t8a(ef efVar, byte b) {
        this.a = b;
        this.b = efVar;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        ef efVar = this.b;
        switch (b) {
            case 0:
                cn.x1(textView);
                View d = efVar.d(-1);
                if (d != null) {
                    d.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                efVar.d(-1).callOnClick();
                return true;
        }
    }
}
