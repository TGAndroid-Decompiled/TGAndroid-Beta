package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class a54 extends m54 {
    public final m54 P1;

    public a54(m54 m54Var, e eVar, Context context, z6c z6cVar, ArrayList arrayList) {
        super(eVar, context, z6cVar, arrayList);
        this.P1 = m54Var;
    }

    @Override
    public final void C0() {
        this.P1.dismiss();
    }
}
