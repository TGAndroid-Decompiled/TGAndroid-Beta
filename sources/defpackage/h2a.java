package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class h2a extends gf3 {
    @Override
    public final void a(Context context, int i, g50 g50Var, Handler handler, j94 j94Var, ArrayList arrayList) {
        arrayList.add(new hu6(context, this.b, handler, j94Var, g50Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, j94 j94Var, ArrayList arrayList) {
        vu6 vu6Var = new vu6(context);
        vu6Var.c = this.b;
        vu6Var.d = (short) 5000;
        vu6Var.e = handler;
        vu6Var.f = j94Var;
        vu6Var.g = (byte) 50;
        arrayList.add(new xu6(vu6Var));
    }
}
