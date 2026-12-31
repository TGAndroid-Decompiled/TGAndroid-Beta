package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class a24 extends l04 {
    public final rzc P1;
    public final w34 Q1;

    public a24(w34 w34Var, e eVar, Context context, wue wueVar, ArrayList arrayList, rzc rzcVar) {
        super(eVar, context, wueVar, arrayList);
        this.Q1 = w34Var;
        this.P1 = rzcVar;
    }

    @Override
    public final void A0(boolean z) {
        w34 w34Var = this.Q1;
        ArrayList arrayList = w34Var.t1;
        rzc rzcVar = this.P1;
        if (z) {
            if (!arrayList.contains(Long.valueOf(rzcVar.id))) {
                arrayList.add(Long.valueOf(rzcVar.id));
            }
        } else {
            arrayList.remove(Long.valueOf(rzcVar.id));
        }
        w34Var.T();
    }

    @Override
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}
