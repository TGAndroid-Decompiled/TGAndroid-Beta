package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class ry9 extends te3 {
    @Override
    public final void a(Context context, int i, a50 a50Var, Handler handler, s84 s84Var, ArrayList arrayList) {
        arrayList.add(new br6(context, this.b, handler, s84Var, a50Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, s84 s84Var, ArrayList arrayList) {
        qr6 qr6Var = new qr6(context);
        qr6Var.c = this.b;
        qr6Var.d = (short) 5000;
        qr6Var.e = handler;
        qr6Var.f = s84Var;
        qr6Var.g = (byte) 50;
        arrayList.add(new sr6(qr6Var));
    }
}
