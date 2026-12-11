package defpackage;

import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class av0 implements View.OnFocusChangeListener {
    public final byte a;
    public final r18 b;
    public final EditTextBoldCursor c;

    public av0(r18 r18Var, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = r18Var;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        r18 r18Var = this.b;
        switch (b) {
            case 0:
                r18Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 1:
                r18Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            default:
                r18Var.c(z, !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
        }
    }
}
