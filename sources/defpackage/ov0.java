package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ov0 implements View.OnFocusChangeListener {
    public final byte a;
    public final l98 b;
    public final EditTextBoldCursor c;

    public ov0(l98 l98Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = l98Var;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        l98 l98Var = this.b;
        switch (b) {
            case 0:
                l98Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 1:
                l98Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            default:
                l98Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
        }
    }
}
