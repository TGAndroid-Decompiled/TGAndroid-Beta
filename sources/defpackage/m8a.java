package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class m8a implements TextView.OnEditorActionListener {
    public final byte a;
    public final df b;

    public m8a(df dfVar, byte b) {
        this.a = b;
        this.b = dfVar;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        df dfVar = this.b;
        switch (b) {
            case 0:
                an.x1(textView);
                View d = dfVar.d(-1);
                if (d != null) {
                    d.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                dfVar.d(-1).callOnClick();
                return true;
        }
    }
}
