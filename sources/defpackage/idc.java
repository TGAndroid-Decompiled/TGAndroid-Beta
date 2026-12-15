package defpackage;

import android.content.Context;
public final class idc extends qdc {
    public final vtb P1;

    public idc(Context context, String str, String str2, CharSequence charSequence, vtb vtbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = vtbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        vtb vtbVar = this.P1;
        if (vtbVar != null) {
            vtbVar.run();
        }
    }
}
