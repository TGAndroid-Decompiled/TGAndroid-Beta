package defpackage;

import android.content.Context;
public final class h9c extends p9c {
    public final ocb P1;

    public h9c(Context context, String str, String str2, CharSequence charSequence, ocb ocbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = ocbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ocb ocbVar = this.P1;
        if (ocbVar != null) {
            ocbVar.run();
        }
    }
}
