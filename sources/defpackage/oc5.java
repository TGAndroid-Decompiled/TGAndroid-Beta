package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class oc5 implements DialogInterface.OnShowListener {
    public final byte a;
    public final wd b;
    public final EditTextBoldCursor c;
    public final Object d;

    public oc5(Object obj, wd wdVar, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.d = obj;
        this.b = wdVar;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        wd wdVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((uc5) obj).b.f1(null, wdVar, editTextBoldCursor, true);
                return;
            default:
                ((pc5) obj).n1.b.f1(null, wdVar, editTextBoldCursor, true);
                return;
        }
    }
}
