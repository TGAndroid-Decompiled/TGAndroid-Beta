package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.FrameLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class av0 implements TextWatcher {
    public final byte a = 1;
    public final int b;
    public boolean c;
    public final EditTextBoldCursor d;
    public final FrameLayout e;

    public av0(nv3 nv3Var, int i, xv3 xv3Var, boolean z) {
        this.e = nv3Var;
        this.b = i;
        this.d = xv3Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        FrameLayout frameLayout = this.e;
        int i = this.b;
        EditTextBoldCursor editTextBoldCursor = this.d;
        switch (b) {
            case 0:
                CharSequence text = editTextBoldCursor.getText();
                if (!this.c && text.length() > i) {
                    this.c = true;
                    text = text.subSequence(0, i);
                    editTextBoldCursor.setText(text);
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    this.c = false;
                }
                ((m08) frameLayout).c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(text));
                return;
            default:
                xv3 xv3Var = (xv3) editTextBoldCursor;
                nv3 nv3Var = (nv3) frameLayout;
                if (!nv3Var.a) {
                    if (i > 0 && editable != null && editable.length() > i) {
                        nv3Var.a = true;
                        xv3Var.setText(editable.subSequence(0, i));
                        xv3Var.setSelection(xv3Var.length());
                        nv3Var.a = false;
                    }
                    nv3Var.b(editable);
                }
                if (this.c) {
                    while (true) {
                        int indexOf = editable.toString().indexOf("\n");
                        if (indexOf >= 0) {
                            editable.delete(indexOf, indexOf + 1);
                        }
                    }
                }
                wo woVar = nv3Var.y;
                if (woVar != null && i > 0) {
                    woVar.a();
                    nv3Var.c();
                    return;
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    public av0(EditTextBoldCursor editTextBoldCursor, int i, m08 m08Var) {
        this.d = editTextBoldCursor;
        this.b = i;
        this.e = m08Var;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
