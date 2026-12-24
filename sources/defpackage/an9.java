package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.tl.TL_stars;
public final class an9 implements z4b, aqc {
    public final ho9 a;

    public an9(ho9 ho9Var) {
        this.a = ho9Var;
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        this.a.k0(tL_starGiftUnique, j, z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.p0((ykc) obj);
    }
}
