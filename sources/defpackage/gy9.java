package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class gy9 extends ne3 {
    @Override
    public final void a(Context context, int i, v40 v40Var, Handler handler, o84 o84Var, ArrayList arrayList) {
        arrayList.add(new vq6(context, this.b, handler, o84Var, v40Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, o84 o84Var, ArrayList arrayList) {
        kr6 kr6Var = new kr6(context);
        kr6Var.c = this.b;
        kr6Var.d = (short) 5000;
        kr6Var.e = handler;
        kr6Var.f = o84Var;
        kr6Var.g = (byte) 50;
        arrayList.add(new mr6(kr6Var));
    }
}
