package defpackage;

import android.content.Context;
public final class k6c extends s6c {
    public final bab T1;

    public k6c(Context context, String str, String str2, CharSequence charSequence, bab babVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.T1 = babVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        bab babVar = this.T1;
        if (babVar != null) {
            babVar.run();
        }
    }
}
