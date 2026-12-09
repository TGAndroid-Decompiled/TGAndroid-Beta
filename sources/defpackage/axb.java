package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class axb extends l01 implements fwb {
    public int e;
    public final f0 f;

    public axb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Kj));
    }

    @Override
    public final void updateColors() {
        k01 k01Var = this.d;
        if (k01Var != null) {
            try {
                int x0 = nwb.x0(null, nwb.Kj, false);
                if (x0 != this.e) {
                    this.e = x0;
                    k01Var.setOuterColor(x0);
                    k01Var.invalidate();
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }
}
