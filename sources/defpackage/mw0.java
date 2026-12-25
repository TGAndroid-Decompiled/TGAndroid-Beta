package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class mw0 implements View.OnFocusChangeListener {
    public final byte a;
    public final da8 b;
    public final EditTextBoldCursor c;

    public mw0(da8 da8Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = da8Var;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        da8 da8Var = this.b;
        switch (b) {
            case 0:
                da8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 1:
                da8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            default:
                da8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
        }
    }
}
