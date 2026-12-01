package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class i4c extends u4c {
    public final w4c p3;

    public i4c(w4c w4cVar, Context context) {
        super(w4cVar, context);
        this.p3 = w4cVar;
    }

    @Override
    public final boolean W0() {
        ArrayList arrayList = this.p3.b;
        if (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((o4c) arrayList.get(0)).c == null || ((o4c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3.y0();
    }
}
