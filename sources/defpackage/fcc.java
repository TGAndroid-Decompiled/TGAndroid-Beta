package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class fcc extends qcc {
    public final scc p3;

    public fcc(scc sccVar, Context context) {
        super(sccVar, context);
        this.p3 = sccVar;
    }

    @Override
    public final boolean Z0() {
        ArrayList arrayList = this.p3.b;
        if (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((lcc) arrayList.get(0)).c == null || ((lcc) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3.A0();
    }
}
