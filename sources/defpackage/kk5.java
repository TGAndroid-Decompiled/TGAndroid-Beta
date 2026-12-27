package defpackage;

import android.content.DialogInterface;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class kk5 implements DialogInterface.OnShowListener {
    public final byte a;
    public final df b;
    public final EditTextBoldCursor c;
    public final Object d;

    public kk5(Object obj, df dfVar, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.d = obj;
        this.b = dfVar;
        this.c = editTextBoldCursor;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        EditTextBoldCursor editTextBoldCursor = this.c;
        df dfVar = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((rk5) obj).b.g1(null, dfVar, editTextBoldCursor, true);
                return;
            default:
                ((mk5) obj).q1.b.g1(null, dfVar, editTextBoldCursor, true);
                return;
        }
    }
}
