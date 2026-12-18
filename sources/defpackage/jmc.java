package defpackage;

import android.content.Context;
public final class jmc extends rmc {
    public final stb S1;

    public jmc(Context context, String str, String str2, CharSequence charSequence, stb stbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.S1 = stbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        stb stbVar = this.S1;
        if (stbVar != null) {
            stbVar.run();
        }
    }
}
