package defpackage;

import android.content.Context;
public final class h9c extends p9c {
    public final jcb P1;

    public h9c(Context context, String str, String str2, CharSequence charSequence, jcb jcbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = jcbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        jcb jcbVar = this.P1;
        if (jcbVar != null) {
            jcbVar.run();
        }
    }
}
