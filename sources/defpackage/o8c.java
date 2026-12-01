package defpackage;

import android.content.Context;
public final class o8c extends w8c {
    public final pbb P1;

    public o8c(Context context, String str, String str2, CharSequence charSequence, pbb pbbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = pbbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        pbb pbbVar = this.P1;
        if (pbbVar != null) {
            pbbVar.run();
        }
    }
}
