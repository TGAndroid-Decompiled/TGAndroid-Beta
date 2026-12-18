package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class tz9 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        uz9 uz9Var = (uz9) view;
        uz9Var.set((TL_iv.RichMessage) zqcVar.H);
        uz9Var.setTranslationLoading(zqcVar.e);
    }

    @Override
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.d == zqcVar2.d && zqcVar.H == zqcVar2.H && zqcVar.e == zqcVar2.e) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        uz9 uz9Var = new uz9(i, f6cVar, context);
        uz9Var.setPadding(cm.M(20.0f), 0, cm.M(20.0f), cm.M(16.0f));
        return uz9Var;
    }

    @Override
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        if (zqcVar.d == zqcVar2.d) {
            return true;
        }
        return false;
    }
}
