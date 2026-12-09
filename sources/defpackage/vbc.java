package defpackage;

import android.content.Context;
public final class vbc extends dcc {
    public final psb P1;

    public vbc(Context context, String str, String str2, CharSequence charSequence, psb psbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = psbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        psb psbVar = this.P1;
        if (psbVar != null) {
            psbVar.run();
        }
    }
}
