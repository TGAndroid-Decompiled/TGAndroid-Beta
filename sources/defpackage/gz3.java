package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class gz3 extends tz3 {
    public final tz3 M1;

    public gz3(tz3 tz3Var, e eVar, Context context, atb atbVar, ArrayList arrayList) {
        super(eVar, context, atbVar, arrayList);
        this.M1 = tz3Var;
    }

    @Override
    public final void B0() {
        this.M1.dismiss();
    }
}
