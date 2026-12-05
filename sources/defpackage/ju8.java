package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
public final class ju8 implements fy4, jd9, pg5 {
    public final mu8 a;

    public ju8(mu8 mu8Var) {
        this.a = mu8Var;
    }

    @Override
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            this.a.a0();
        } else {
            Long l = (Long) it.next();
            throw null;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        mu8 mu8Var = this.a;
        if (i >= mu8Var.r && i < mu8Var.s) {
            if (mu8Var.E) {
                mu8Var.Z(Long.valueOf(mu8Var.getMessagesController().z0.keyAt(i - mu8Var.r)), view);
                return true;
            }
            throw null;
        }
        return false;
    }

    @Override
    public final Object m(Object obj) {
        if (((Integer) obj).intValue() != this.a.x) {
            return null;
        }
        return Integer.valueOf(lvb.p1(0.12f, lvb.w0(null, lvb.p7, false)));
    }
}
