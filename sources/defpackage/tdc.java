package defpackage;

import android.content.Context;
public final class tdc extends bec {
    public final wrb P1;

    public tdc(Context context, String str, String str2, CharSequence charSequence, wrb wrbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = wrbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        wrb wrbVar = this.P1;
        if (wrbVar != null) {
            wrbVar.run();
        }
    }
}
