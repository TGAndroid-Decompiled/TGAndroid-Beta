package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class m9c extends x9c {
    public final z9c q3;

    public m9c(z9c z9cVar, Context context) {
        super(z9cVar, context);
        this.q3 = z9cVar;
    }

    @Override
    public final boolean Y0() {
        ArrayList arrayList = this.q3.b;
        if (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((s9c) arrayList.get(0)).c == null || ((s9c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) {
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
