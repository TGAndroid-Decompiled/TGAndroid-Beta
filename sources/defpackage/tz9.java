package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class tz9 extends hf3 {
    @Override
    public final void c(Context context, int i, a60 a60Var, Handler handler, y94 y94Var, ArrayList arrayList) {
        arrayList.add(new ft6(context, this.b, handler, y94Var, a60Var));
    }

    @Override
    public final void e(Context context, int i, Handler handler, y94 y94Var, ArrayList arrayList) {
        ut6 ut6Var = new ut6(context);
        ut6Var.c = this.b;
        ut6Var.d = (short) 5000;
        ut6Var.e = handler;
        ut6Var.f = y94Var;
        ut6Var.g = (byte) 50;
        arrayList.add(new wt6(ut6Var));
    }
}
