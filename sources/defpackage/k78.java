package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.ui.PasscodeActivity;
public final class k78 implements TextWatcher {
    public final byte a;
    public final PasscodeActivity b;

    public k78(PasscodeActivity passcodeActivity, byte b) {
        this.a = b;
        this.b = passcodeActivity;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
        PasscodeActivity passcodeActivity = this.b;
        switch (b) {
            case 0:
                g78 g78Var = passcodeActivity.W;
                if (passcodeActivity.V) {
                    passcodeActivity.n.removeCallbacks(g78Var);
                    g78Var.run();
                    return;
                }
                return;
            default:
                g78 g78Var2 = passcodeActivity.W;
                if (passcodeActivity.V) {
                    passcodeActivity.n.removeCallbacks(g78Var2);
                    g78Var2.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
