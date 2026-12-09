package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class l04 extends y04 {
    public final y04 M1;

    public l04(y04 y04Var, e eVar, Context context, iwb iwbVar, ArrayList arrayList) {
        super(eVar, context, iwbVar, arrayList);
        this.M1 = y04Var;
    }

    @Override
    public final void B0() {
        this.M1.dismiss();
    }
}
