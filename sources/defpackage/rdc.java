package defpackage;

import android.content.Context;
public final class rdc extends zdc {
    public final fub P1;

    public rdc(Context context, String str, String str2, CharSequence charSequence, fub fubVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = fubVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        fub fubVar = this.P1;
        if (fubVar != null) {
            fubVar.run();
        }
    }
}
