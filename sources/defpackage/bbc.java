package defpackage;

import android.content.Context;
public final class bbc extends jbc {
    public final rcb P1;

    public bbc(Context context, String str, String str2, CharSequence charSequence, rcb rcbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = rcbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        rcb rcbVar = this.P1;
        if (rcbVar != null) {
            rcbVar.run();
        }
    }
}
