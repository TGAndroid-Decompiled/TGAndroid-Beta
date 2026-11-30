package defpackage;

import android.content.Context;
public final class h7c extends p7c {
    public final qbb T1;

    public h7c(Context context, String str, String str2, CharSequence charSequence, qbb qbbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.T1 = qbbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        qbb qbbVar = this.T1;
        if (qbbVar != null) {
            qbbVar.run();
        }
    }
}
