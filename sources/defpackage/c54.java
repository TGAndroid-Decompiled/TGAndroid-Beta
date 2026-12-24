package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class c54 extends o54 {
    public final o54 P1;

    public c54(o54 o54Var, e eVar, Context context, h8c h8cVar, ArrayList arrayList) {
        super(eVar, context, h8cVar, arrayList);
        this.P1 = o54Var;
    }

    @Override
    public final void C0() {
        this.P1.dismiss();
    }
}
