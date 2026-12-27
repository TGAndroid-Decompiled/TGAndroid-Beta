package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class iw0 implements View.OnFocusChangeListener {
    public final byte a;
    public final wa8 b;
    public final EditTextBoldCursor c;

    public iw0(wa8 wa8Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = wa8Var;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        wa8 wa8Var = this.b;
        switch (b) {
            case 0:
                wa8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 1:
                wa8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            default:
                wa8Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
        }
    }
}
