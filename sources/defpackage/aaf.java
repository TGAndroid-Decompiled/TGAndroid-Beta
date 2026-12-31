package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;
public final class aaf extends paf {
    public final byte f2 = 2;
    public final Runnable g2;

    public aaf(Activity activity, String str, String str2, h4c h4cVar, int i, trc trcVar, zn1 zn1Var) {
        super(activity, str, str2, null, null, h4cVar, i, false, trcVar);
        this.g2 = zn1Var;
    }

    @Override
    public final void dismiss() {
        byte b = this.f2;
        Runnable runnable = this.g2;
        switch (b) {
            case 0:
                super.dismiss();
                ocb ocbVar = (ocb) runnable;
                if (ocbVar != null) {
                    ocbVar.run();
                    return;
                }
                return;
            case 1:
                super.dismiss();
                runnable.run();
                return;
            default:
                super.dismiss();
                ((zn1) runnable).run();
                return;
        }
    }

    public aaf(Activity activity, String str, String str2, CharSequence charSequence, ArrayList arrayList, h4c h4cVar, int i, boolean z, Runnable runnable) {
        super(activity, str, str2, charSequence, arrayList, h4cVar, i, z, null);
        this.g2 = runnable;
    }

    public aaf(Context context, String str, String str2, CharSequence charSequence, ocb ocbVar) {
        super(context, str, str2, charSequence, null, null, 0, false, null);
        this.g2 = ocbVar;
    }
}
