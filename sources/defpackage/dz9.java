package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class dz9 extends we3 {
    @Override
    public final void a(Context context, int i, f50 f50Var, Handler handler, v84 v84Var, ArrayList arrayList) {
        arrayList.add(new fs6(context, this.b, handler, v84Var, f50Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, v84 v84Var, ArrayList arrayList) {
        us6 us6Var = new us6(context);
        us6Var.c = this.b;
        us6Var.d = (short) 5000;
        us6Var.e = handler;
        us6Var.f = v84Var;
        us6Var.g = (byte) 50;
        arrayList.add(new ws6(us6Var));
    }
}
