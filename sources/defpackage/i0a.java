package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class i0a extends kf3 {
    @Override
    public final void a(Context context, int i, g50 g50Var, Handler handler, j94 j94Var, ArrayList arrayList) {
        arrayList.add(new at6(context, this.b, handler, j94Var, g50Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, j94 j94Var, ArrayList arrayList) {
        pt6 pt6Var = new pt6(context);
        pt6Var.c = this.b;
        pt6Var.d = (short) 5000;
        pt6Var.e = handler;
        pt6Var.f = j94Var;
        pt6Var.g = (byte) 50;
        arrayList.add(new rt6(pt6Var));
    }
}
