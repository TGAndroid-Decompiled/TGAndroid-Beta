package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class mtb extends oz0 implements ssb {
    public int e;
    public final f0 f;

    public mtb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.Mj));
    }

    @Override
    public final void updateColors() {
        nz0 nz0Var = this.d;
        if (nz0Var != null) {
            try {
                int w0 = zsb.w0(null, zsb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    nz0Var.setOuterColor(w0);
                    nz0Var.invalidate();
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
