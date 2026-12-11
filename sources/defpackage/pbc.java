package defpackage;

import android.content.Context;
public final class pbc extends xbc {
    public final hub P1;

    public pbc(Context context, String str, String str2, CharSequence charSequence, hub hubVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = hubVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        hub hubVar = this.P1;
        if (hubVar != null) {
            hubVar.run();
        }
    }
}
