package defpackage;

import android.content.DialogInterface;
import android.widget.EditText;
public final class lf implements DialogInterface.OnDismissListener {
    public final byte a;
    public final EditText b;

    public lf(EditText editText, byte b) {
        this.a = b;
        this.b = editText;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        EditText editText = this.b;
        switch (b) {
            case 0:
                ul.v1(editText);
                return;
            default:
                ul.v1(editText);
                return;
        }
    }
}
