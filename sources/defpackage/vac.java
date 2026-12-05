package defpackage;

import android.content.Context;
public final class vac extends dbc {
    public final icb P1;

    public vac(Context context, String str, String str2, CharSequence charSequence, icb icbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = icbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        icb icbVar = this.P1;
        if (icbVar != null) {
            icbVar.run();
        }
    }
}
