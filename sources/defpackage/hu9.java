package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
public final class hu9 extends wd3 {
    @Override
    public final void a(Context context, int i, x40 x40Var, Handler handler, q74 q74Var, ArrayList arrayList) {
        arrayList.add(new io6(context, this.b, handler, q74Var, x40Var));
    }

    @Override
    public final void c(Context context, int i, Handler handler, q74 q74Var, ArrayList arrayList) {
        yo6 yo6Var = new yo6(context);
        yo6Var.c = this.b;
        yo6Var.d = (short) 5000;
        yo6Var.e = handler;
        yo6Var.f = q74Var;
        yo6Var.g = (byte) 50;
        arrayList.add(new ap6(yo6Var));
    }
}
