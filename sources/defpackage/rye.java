package defpackage;

import android.content.Context;
public final class rye extends yye {
    public final ghb S1;

    public rye(Context context, String str, String str2, CharSequence charSequence, ghb ghbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.S1 = ghbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ghb ghbVar = this.S1;
        if (ghbVar != null) {
            ghbVar.run();
        }
    }
}
