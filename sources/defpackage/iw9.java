package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class iw9 extends ud3 {
    @Override
    public final void a(Context context, int i, h40 h40Var, Handler handler, u74 u74Var, ArrayList arrayList) {
        arrayList.add(new qp6(context, this.b, handler, u74Var, h40Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, u74 u74Var, ArrayList arrayList) {
        fq6 fq6Var = new fq6(context);
        fq6Var.c = this.b;
        fq6Var.d = (short) 5000;
        fq6Var.e = handler;
        fq6Var.f = u74Var;
        fq6Var.g = (byte) 50;
        arrayList.add(new hq6(fq6Var));
    }
}
