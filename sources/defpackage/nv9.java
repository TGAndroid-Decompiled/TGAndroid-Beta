package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class nv9 extends qd3 {
    @Override
    public final void c(Context context, int i, v50 v50Var, Handler handler, y74 y74Var, ArrayList arrayList) {
        arrayList.add(new pq6(context, this.b, handler, y74Var, v50Var));
    }

    @Override
    public final void e(Context context, int i, Handler handler, y74 y74Var, ArrayList arrayList) {
        er6 er6Var = new er6(context);
        er6Var.c = this.b;
        er6Var.d = (short) 5000;
        er6Var.e = handler;
        er6Var.f = y74Var;
        er6Var.g = (byte) 50;
        arrayList.add(new gr6(er6Var));
    }
}
