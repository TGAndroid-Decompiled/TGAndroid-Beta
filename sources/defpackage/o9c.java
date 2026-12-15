package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class o9c extends z9c {
    public final bac q3;

    public o9c(bac bacVar, Context context) {
        super(bacVar, context);
        this.q3 = bacVar;
    }

    @Override
    public final boolean Y0() {
        ArrayList arrayList = this.q3.b;
        if (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((u9c) arrayList.get(0)).c == null || ((u9c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.q3.A0();
    }
}
