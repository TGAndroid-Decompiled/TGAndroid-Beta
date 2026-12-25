package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class p8a extends ii3 {
    @Override
    public final void c(Context context, int i, r60 r60Var, Handler handler, sd4 sd4Var, ArrayList arrayList) {
        arrayList.add(new wz6(context, this.b, handler, sd4Var, r60Var));
    }

    @Override
    public final void e(Context context, int i, Handler handler, sd4 sd4Var, ArrayList arrayList) {
        l07 l07Var = new l07(context);
        l07Var.c = this.b;
        l07Var.d = (short) 5000;
        l07Var.e = handler;
        l07Var.f = sd4Var;
        l07Var.g = (byte) 50;
        arrayList.add(new n07(l07Var));
    }
}
