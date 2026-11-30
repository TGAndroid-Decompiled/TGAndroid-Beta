package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class crb extends dz0 implements hqb {
    public int e;
    public final f0 f;

    public crb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Mj));
    }

    @Override
    public final void updateColors() {
        cz0 cz0Var = this.d;
        if (cz0Var != null) {
            try {
                int w0 = pqb.w0(null, pqb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    cz0Var.setOuterColor(w0);
                    cz0Var.invalidate();
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}
