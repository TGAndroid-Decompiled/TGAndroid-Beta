package defpackage;

import android.app.Activity;
public final class pye extends yye {
    public final Runnable S1;

    public pye(Activity activity, String str, String str2, CharSequence charSequence, p5c p5cVar, int i, boolean z, Runnable runnable) {
        super(activity, str, str2, charSequence, p5cVar, i, z, null);
        this.S1 = runnable;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.S1.run();
    }
}
