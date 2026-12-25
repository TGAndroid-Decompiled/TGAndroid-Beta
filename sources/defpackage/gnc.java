package defpackage;

import android.content.Context;
public final class gnc extends onc {
    public final tsb S1;

    public gnc(Context context, String str, String str2, CharSequence charSequence, tsb tsbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.S1 = tsbVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        tsb tsbVar = this.S1;
        if (tsbVar != null) {
            tsbVar.run();
        }
    }
}
