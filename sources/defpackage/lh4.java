package defpackage;

import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class lh4 implements TextView.OnEditorActionListener {
    public final byte a;
    public final AlertDialog$Builder b;

    public lh4(AlertDialog$Builder alertDialog$Builder, byte b) {
        this.a = b;
        this.b = alertDialog$Builder;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        AlertDialog$Builder alertDialog$Builder = this.b;
        switch (b) {
            case 0:
                ul.v1(textView);
                alertDialog$Builder.a.f(-1).callOnClick();
                return false;
            case 1:
                ul.v1(textView);
                alertDialog$Builder.a.f(-1).callOnClick();
                return false;
            case 2:
                ul.v1(textView);
                alertDialog$Builder.a.f(-1).callOnClick();
                return false;
            default:
                if (i != 5) {
                    return false;
                }
                alertDialog$Builder.a.f(-1).callOnClick();
                return true;
        }
    }
}
