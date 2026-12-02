package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class kub extends a01 implements ptb {
    public int e;
    public final f0 f;

    public kub(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.Mj));
    }

    @Override
    public final void updateColors() {
        zz0 zz0Var = this.d;
        if (zz0Var != null) {
            try {
                int w0 = xtb.w0(null, xtb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    zz0Var.setOuterColor(w0);
                    zz0Var.invalidate();
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
