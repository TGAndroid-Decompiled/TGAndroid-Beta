package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class hz3 extends uz3 {
    public final uz3 M1;

    public hz3(uz3 uz3Var, e eVar, Context context, ysb ysbVar, ArrayList arrayList) {
        super(eVar, context, ysbVar, arrayList);
        this.M1 = uz3Var;
    }

    @Override
    public final void B0() {
        this.M1.dismiss();
    }
}
