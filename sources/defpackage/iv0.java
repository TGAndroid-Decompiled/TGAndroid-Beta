package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class iv0 implements View.OnFocusChangeListener {
    public final byte a;
    public final f38 b;
    public final EditTextBoldCursor c;

    public iv0(f38 f38Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = f38Var;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        f38 f38Var = this.b;
        switch (b) {
            case 0:
                f38Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 1:
                f38Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            default:
                f38Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
        }
    }
}
