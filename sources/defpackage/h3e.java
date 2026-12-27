package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class h3e extends s3e {
    public final u3e s3;

    public h3e(u3e u3eVar, Context context) {
        super(u3eVar, context);
        this.s3 = u3eVar;
    }

    @Override
    public final boolean Z0() {
        ArrayList arrayList = this.s3.b;
        if (getAdapter() == null || this.Z1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((n3e) arrayList.get(0)).c == null || ((n3e) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.s3.H0();
    }
}
