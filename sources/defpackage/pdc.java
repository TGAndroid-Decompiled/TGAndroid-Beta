package defpackage;

import android.content.Context;
public final class pdc extends xdc {
    public final cub P1;

    public pdc(Context context, String str, String str2, CharSequence charSequence, cub cubVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = cubVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        cub cubVar = this.P1;
        if (cubVar != null) {
            cubVar.run();
        }
    }
}
