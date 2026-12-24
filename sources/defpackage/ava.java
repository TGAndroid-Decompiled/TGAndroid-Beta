package defpackage;

import android.content.Context;
import android.view.View;
public final class ava extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        Object obj = htcVar.H;
        if (obj instanceof p99) {
            p99 p99Var = (p99) obj;
            ((cva) view).b(htcVar.m, p99Var.d, p99Var.e, z);
        } else if (obj instanceof cq7) {
            ((cva) view).a(htcVar.m, ((cq7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new cva(context);
    }
}
