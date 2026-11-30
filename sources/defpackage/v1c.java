package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class v1c extends i2c {
    public final k2c p3;

    public v1c(k2c k2cVar, Context context) {
        super(k2cVar, context);
        this.p3 = k2cVar;
    }

    @Override
    public final boolean V0() {
        ArrayList arrayList = this.p3.b;
        if (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((b2c) arrayList.get(0)).c == null || ((b2c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) {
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
