package defpackage;

import android.content.Context;
public final class igc extends qgc {
    public final eyb P1;

    public igc(Context context, String str, String str2, CharSequence charSequence, eyb eybVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = eybVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        eyb eybVar = this.P1;
        if (eybVar != null) {
            eybVar.run();
        }
    }
}
