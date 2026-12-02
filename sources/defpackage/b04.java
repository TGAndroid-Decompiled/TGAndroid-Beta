package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class b04 extends o04 {
    public final o04 M1;

    public b04(o04 o04Var, e eVar, Context context, stb stbVar, ArrayList arrayList) {
        super(eVar, context, stbVar, arrayList);
        this.M1 = o04Var;
    }

    @Override
    public final void B0() {
        this.M1.dismiss();
    }
}
