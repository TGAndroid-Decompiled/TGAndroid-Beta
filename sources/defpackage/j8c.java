package defpackage;

import android.content.Context;
public final class j8c extends r8c {
    public final lbb P1;

    public j8c(Context context, String str, String str2, CharSequence charSequence, lbb lbbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = lbbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        lbb lbbVar = this.P1;
        if (lbbVar != null) {
            lbbVar.run();
        }
    }
}
