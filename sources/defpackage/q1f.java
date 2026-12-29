package defpackage;

import android.content.Context;
public final class q1f extends h2f {
    public final vib f2;

    public q1f(Context context, String str, String str2, CharSequence charSequence, vib vibVar) {
        super(context, str, str2, charSequence, null, null, 0, false, null);
        this.f2 = vibVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        vib vibVar = this.f2;
        if (vibVar != null) {
            vibVar.run();
        }
    }
}
