package defpackage;

import android.content.DialogInterface;
import android.widget.EditText;
public final class sf implements DialogInterface.OnDismissListener {
    public final byte a;
    public final EditText b;

    public sf(EditText editText, byte b) {
        this.a = b;
        this.b = editText;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        EditText editText = this.b;
        switch (b) {
            case 0:
                cm.w1(editText);
                return;
            default:
                cm.w1(editText);
                return;
        }
    }
}
