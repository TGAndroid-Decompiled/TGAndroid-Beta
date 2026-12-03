package defpackage;

import android.content.Context;
public final class g9c extends o9c {
    public final ncb P1;

    public g9c(Context context, String str, String str2, CharSequence charSequence, ncb ncbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = ncbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ncb ncbVar = this.P1;
        if (ncbVar != null) {
            ncbVar.run();
        }
    }
}
