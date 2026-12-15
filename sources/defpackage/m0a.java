package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class m0a extends kf3 {
    @Override
    public final void a(Context context, int i, g50 g50Var, Handler handler, m94 m94Var, ArrayList arrayList) {
        arrayList.add(new dt6(context, this.b, handler, m94Var, g50Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, m94 m94Var, ArrayList arrayList) {
        st6 st6Var = new st6(context);
        st6Var.c = this.b;
        st6Var.d = (short) 5000;
        st6Var.e = handler;
        st6Var.f = m94Var;
        st6Var.g = (byte) 50;
        arrayList.add(new ut6(st6Var));
    }
}
