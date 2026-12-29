package defpackage;

import android.content.Context;
import android.view.View;
public final class v35 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        bda bdaVar = (bda) view;
        bxb bxbVar = (bxb) v6fVar.H;
        bdaVar.h(bxbVar.participants_count, bxbVar);
        bdaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        bda bdaVar = new bda(context, false, false, uleVar, false);
        bdaVar.setCellBackgroundVisible(false);
        return bdaVar;
    }
}
