package defpackage;

import android.content.Context;
import android.text.TextUtils;
public final class rla extends aea {
    public tja f;
    public final ema h;

    public rla(ema emaVar, Context context, ua3 ua3Var) {
        super(context, 13.0f, ua3Var);
        this.h = emaVar;
    }

    @Override
    public final void a(String str) {
        tja tjaVar = this.f;
        if (tjaVar != null) {
            an.r(tjaVar);
        }
        this.f = new tja(this, str, (byte) 2);
        boolean isEmpty = TextUtils.isEmpty(str);
        tja tjaVar2 = this.f;
        if (!isEmpty) {
            an.i3(tjaVar2, 300L);
        } else {
            tjaVar2.run();
        }
        if (this.f != null) {
            ema emaVar = this.h;
            if (!emaVar.U) {
                emaVar.U = true;
                emaVar.x.E();
                emaVar.y.g1(0, -emaVar.r.getPaddingTop());
            }
        }
    }
}
