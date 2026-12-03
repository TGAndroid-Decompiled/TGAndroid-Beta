package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class c04 extends p04 {
    public final p04 M1;

    public c04(p04 p04Var, e eVar, Context context, stb stbVar, ArrayList arrayList) {
        super(eVar, context, stbVar, arrayList);
        this.M1 = p04Var;
    }

    @Override
    public final void B0() {
        this.M1.dismiss();
    }
}
