package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class g04 extends t04 {
    public final t04 M1;

    public g04(t04 t04Var, e eVar, Context context, nvb nvbVar, ArrayList arrayList) {
        super(eVar, context, nvbVar, arrayList);
        this.M1 = t04Var;
    }

    @Override
    public final void B0() {
        this.M1.dismiss();
    }
}
