package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class mz9 extends ye3 {
    @Override
    public final void a(Context context, int i, f50 f50Var, Handler handler, w84 w84Var, ArrayList arrayList) {
        arrayList.add(new gs6(context, this.b, handler, w84Var, f50Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, w84 w84Var, ArrayList arrayList) {
        vs6 vs6Var = new vs6(context);
        vs6Var.c = this.b;
        vs6Var.d = (short) 5000;
        vs6Var.e = handler;
        vs6Var.f = w84Var;
        vs6Var.g = (byte) 50;
        arrayList.add(new xs6(vs6Var));
    }
}
