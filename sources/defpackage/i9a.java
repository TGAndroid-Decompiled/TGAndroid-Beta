package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class i9a extends bi3 {
    @Override
    public final void c(Context context, int i, p60 p60Var, Handler handler, nd4 nd4Var, ArrayList arrayList) {
        arrayList.add(new d07(context, this.b, handler, nd4Var, p60Var));
    }

    @Override
    public final void e(Context context, int i, Handler handler, nd4 nd4Var, ArrayList arrayList) {
        s07 s07Var = new s07(context);
        s07Var.c = this.b;
        s07Var.d = (short) 5000;
        s07Var.e = handler;
        s07Var.f = nd4Var;
        s07Var.g = (byte) 50;
        arrayList.add(new u07(s07Var));
    }
}
