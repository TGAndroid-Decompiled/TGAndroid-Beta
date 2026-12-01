package defpackage;

import android.content.Context;
public final class m8c extends u8c {
    public final ubb P1;

    public m8c(Context context, String str, String str2, CharSequence charSequence, ubb ubbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = ubbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ubb ubbVar = this.P1;
        if (ubbVar != null) {
            ubbVar.run();
        }
    }
}
