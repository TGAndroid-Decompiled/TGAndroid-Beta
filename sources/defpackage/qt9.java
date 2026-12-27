package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
public final class qt9 implements ohe, pcb {
    public final uu9 a;

    public qt9(uu9 uu9Var) {
        this.a = uu9Var;
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        this.a.q0(tL_starGiftUnique, j, z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.u0((lce) obj);
    }
}
