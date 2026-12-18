package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class a8a extends gh3 {
    @Override
    public final void c(Context context, int i, r50 r50Var, Handler handler, pc4 pc4Var, ArrayList arrayList) {
        arrayList.add(new az6(context, this.b, handler, pc4Var, r50Var));
    }

    @Override
    public final void e(Context context, int i, Handler handler, pc4 pc4Var, ArrayList arrayList) {
        pz6 pz6Var = new pz6(context);
        pz6Var.c = this.b;
        pz6Var.d = (short) 5000;
        pz6Var.e = handler;
        pz6Var.f = pc4Var;
        pz6Var.g = (byte) 50;
        arrayList.add(new rz6(pz6Var));
    }
}
