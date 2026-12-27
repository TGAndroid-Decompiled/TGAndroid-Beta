package defpackage;

import android.content.Context;
public final class s7e extends a8e {
    public final oub S1;

    public s7e(Context context, String str, String str2, CharSequence charSequence, oub oubVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.S1 = oubVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        oub oubVar = this.S1;
        if (oubVar != null) {
            oubVar.run();
        }
    }
}
