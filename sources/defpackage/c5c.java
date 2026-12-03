package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class c5c extends o5c {
    public final q5c p3;

    public c5c(q5c q5cVar, Context context) {
        super(q5cVar, context);
        this.p3 = q5cVar;
    }

    @Override
    public final boolean W0() {
        ArrayList arrayList = this.p3.b;
        if (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((i5c) arrayList.get(0)).c == null || ((i5c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.p3.z0();
    }
}
