package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class av0 implements View.OnFocusChangeListener {
    public final byte a;
    public final c28 b;
    public final EditTextBoldCursor c;

    public av0(c28 c28Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = c28Var;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 1:
                c28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            default:
                c28Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
        }
    }
}
