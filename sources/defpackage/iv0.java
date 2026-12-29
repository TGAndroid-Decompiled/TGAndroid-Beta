package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class iv0 implements View.OnFocusChangeListener {
    public final byte a;
    public final w48 b;
    public final EditTextBoldCursor c;

    public iv0(w48 w48Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = w48Var;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        w48 w48Var = this.b;
        switch (b) {
            case 0:
                w48Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 1:
                w48Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            default:
                w48Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
        }
    }
}
