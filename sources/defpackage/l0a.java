package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class l0a extends kf3 {
    @Override
    public final void a(Context context, int i, g50 g50Var, Handler handler, l94 l94Var, ArrayList arrayList) {
        arrayList.add(new ct6(context, this.b, handler, l94Var, g50Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, l94 l94Var, ArrayList arrayList) {
        rt6 rt6Var = new rt6(context);
        rt6Var.c = this.b;
        rt6Var.d = (short) 5000;
        rt6Var.e = handler;
        rt6Var.f = l94Var;
        rt6Var.g = (byte) 50;
        arrayList.add(new tt6(rt6Var));
    }
}
