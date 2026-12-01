package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class jw9 extends ud3 {
    @Override
    public final void a(Context context, int i, h40 h40Var, Handler handler, t74 t74Var, ArrayList arrayList) {
        arrayList.add(new pp6(context, this.b, handler, t74Var, h40Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, t74 t74Var, ArrayList arrayList) {
        eq6 eq6Var = new eq6(context);
        eq6Var.c = this.b;
        eq6Var.d = (short) 5000;
        eq6Var.e = handler;
        eq6Var.f = t74Var;
        eq6Var.g = (byte) 50;
        arrayList.add(new gq6(eq6Var));
    }
}
