package defpackage;

import android.content.DialogInterface;
import android.widget.EditText;
public final class df implements DialogInterface.OnDismissListener {
    public final byte a;
    public final EditText b;

    public df(EditText editText, byte b) {
        this.a = b;
        this.b = editText;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        EditText editText = this.b;
        switch (b) {
            case 0:
                ol.u1(editText);
                return;
            default:
                ol.u1(editText);
                return;
        }
    }
}
