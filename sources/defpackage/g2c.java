package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class g2c extends s2c {
    public final u2c p3;

    public g2c(u2c u2cVar, Context context) {
        super(u2cVar, context);
        this.p3 = u2cVar;
    }

    @Override
    public final boolean U0() {
        ArrayList arrayList = this.p3.b;
        if (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((m2c) arrayList.get(0)).c == null || ((m2c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) {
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
