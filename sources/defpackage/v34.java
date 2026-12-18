package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class v34 extends h44 {
    public final h44 P1;

    public v34(h44 h44Var, e eVar, Context context, f6c f6cVar, ArrayList arrayList) {
        super(eVar, context, f6cVar, arrayList);
        this.P1 = h44Var;
    }

    @Override
    public final void B0() {
        this.P1.dismiss();
    }
}
