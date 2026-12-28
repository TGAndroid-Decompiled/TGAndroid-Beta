package defpackage;

import android.app.Activity;
public final class qye extends yye {
    public final qo1 S1;

    public qye(Activity activity, String str, String str2, p5c p5cVar, int i, ylc ylcVar, qo1 qo1Var) {
        super(activity, str, str2, null, p5cVar, i, false, ylcVar);
        this.S1 = qo1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.S1.run();
    }
}
