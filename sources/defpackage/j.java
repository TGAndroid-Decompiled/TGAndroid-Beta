package defpackage;

import android.view.KeyEvent;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class j implements TextView.OnEditorActionListener {
    public final byte a;
    public final EditTextBoldCursor b;

    public j(EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = editTextBoldCursor;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.b;
        switch (b) {
            case 0:
                if (i != 3) {
                    return false;
                }
                pl.v1(editTextBoldCursor);
                return true;
            default:
                if (i != 3) {
                    return false;
                }
                pl.v1(editTextBoldCursor);
                return true;
        }
    }
}
