package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class jda extends b6a {
    public t8a f;
    public final wda h;

    public jda(wda wdaVar, Context context, y73 y73Var) {
        super(context, 13.0f, y73Var);
        this.h = wdaVar;
    }

    @Override
    public final void a(String str) {
        t8a t8aVar = this.f;
        if (t8aVar != null) {
            nm.r(t8aVar);
        }
        this.f = new t8a(this, str, (byte) 4);
        boolean isEmpty = TextUtils.isEmpty(str);
        t8a t8aVar2 = this.f;
        if (!isEmpty) {
            nm.i3(t8aVar2, 300L);
        } else {
            t8aVar2.run();
        }
        if (this.f != null) {
            wda wdaVar = this.h;
            if (!wdaVar.U) {
                wdaVar.U = true;
                wdaVar.x.E();
                wdaVar.y.g1(0, -wdaVar.r.getPaddingTop());
            }
        }
    }
}
