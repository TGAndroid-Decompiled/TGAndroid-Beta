package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class gv9 extends ad3 {
    @Override
    public final void a(Context context, int i, x30 x30Var, Handler handler, y64 y64Var, ArrayList arrayList) {
        arrayList.add(new ro6(context, this.b, handler, y64Var, x30Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, y64 y64Var, ArrayList arrayList) {
        hp6 hp6Var = new hp6(context);
        hp6Var.c = this.b;
        hp6Var.d = (short) 5000;
        hp6Var.e = handler;
        hp6Var.f = y64Var;
        hp6Var.g = (byte) 50;
        arrayList.add(new jp6(hp6Var));
    }
}
