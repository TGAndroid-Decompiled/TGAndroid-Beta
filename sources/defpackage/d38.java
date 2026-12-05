package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class d38 extends eh9 {
    public final fib F;

    public d38(fib fibVar, Context context, u38 u38Var, Bitmap bitmap, Bitmap bitmap2, rm0 rm0Var) {
        super(context, u38Var, bitmap, bitmap2, rm0Var);
        this.F = fibVar;
    }

    @Override
    public final void g(u11 u11Var) {
        int indexOf = u11.a.indexOf(u11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        fib fibVar = this.F;
        fibVar.e1.b(indexOf);
        fibVar.s(u11Var);
    }
}
