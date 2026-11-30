package defpackage;

import android.content.Context;
public final class a6c extends i6c {
    public final ibb T1;

    public a6c(Context context, String str, String str2, CharSequence charSequence, ibb ibbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.T1 = ibbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ibb ibbVar = this.T1;
        if (ibbVar != null) {
            ibbVar.run();
        }
    }
}
