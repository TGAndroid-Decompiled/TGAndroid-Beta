package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class m7c extends x7c {
    public final z7c q3;

    public m7c(z7c z7cVar, Context context) {
        super(z7cVar, context);
        this.q3 = z7cVar;
    }

    @Override
    public final boolean X0() {
        ArrayList arrayList = this.q3.b;
        if (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((s7c) arrayList.get(0)).c == null || ((s7c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) {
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
