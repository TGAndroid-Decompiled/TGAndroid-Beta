package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class p9a extends ki3 {
    @Override
    public final void c(Context context, int i, r60 r60Var, Handler handler, ud4 ud4Var, ArrayList arrayList) {
        arrayList.add(new l07(context, this.b, handler, ud4Var, r60Var));
    }

    @Override
    public final void e(Context context, int i, Handler handler, ud4 ud4Var, ArrayList arrayList) {
        a17 a17Var = new a17(context);
        a17Var.c = this.b;
        a17Var.d = (short) 5000;
        a17Var.e = handler;
        a17Var.f = ud4Var;
        a17Var.g = (byte) 50;
        arrayList.add(new c17(a17Var));
    }
}
