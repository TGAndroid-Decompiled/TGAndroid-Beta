package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class r48 extends si9 {
    public final kjb F;

    public r48(kjb kjbVar, Context context, i58 i58Var, Bitmap bitmap, Bitmap bitmap2, bn0 bn0Var) {
        super(context, i58Var, bitmap, bitmap2, bn0Var);
        this.F = kjbVar;
    }

    @Override
    public final void g(e21 e21Var) {
        int indexOf = e21.a.indexOf(e21Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        kjb kjbVar = this.F;
        kjbVar.K0.b(indexOf);
        kjbVar.s(e21Var);
    }
}
