package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class nw0 implements View.OnFocusChangeListener {
    public final byte a;
    public final ab8 b;
    public final EditTextBoldCursor c;

    public nw0(ab8 ab8Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = ab8Var;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        ab8 ab8Var = this.b;
        switch (b) {
            case 0:
                ab8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 1:
                ab8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            default:
                ab8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
        }
    }
}
