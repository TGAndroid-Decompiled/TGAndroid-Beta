package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class r6c extends d7c {
    public final f7c p3;

    public r6c(f7c f7cVar, Context context) {
        super(f7cVar, context);
        this.p3 = f7cVar;
    }

    @Override
    public final boolean W0() {
        ArrayList arrayList = this.p3.b;
        if (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((x6c) arrayList.get(0)).c == null || ((x6c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) {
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
