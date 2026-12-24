package defpackage;

import android.content.Context;
public final class noc extends voc {
    public final vub S1;

    public noc(Context context, String str, String str2, CharSequence charSequence, vub vubVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.S1 = vubVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        vub vubVar = this.S1;
        if (vubVar != null) {
            vubVar.run();
        }
    }
}
