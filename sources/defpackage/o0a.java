package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class o0a extends kf3 {
    @Override
    public final void a(Context context, int i, g50 g50Var, Handler handler, m94 m94Var, ArrayList arrayList) {
        arrayList.add(new ft6(context, this.b, handler, m94Var, g50Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, m94 m94Var, ArrayList arrayList) {
        ut6 ut6Var = new ut6(context);
        ut6Var.c = this.b;
        ut6Var.d = (short) 5000;
        ut6Var.e = handler;
        ut6Var.f = m94Var;
        ut6Var.g = (byte) 50;
        arrayList.add(new wt6(ut6Var));
    }
}
