package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class fwb extends g01 implements kvb {
    public int e;
    public final f0 f;

    public fwb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Kj));
    }

    @Override
    public final void updateColors() {
        f01 f01Var = this.d;
        if (f01Var != null) {
            try {
                int x0 = svb.x0(null, svb.Kj, false);
                if (x0 != this.e) {
                    this.e = x0;
                    f01Var.setOuterColor(x0);
                    f01Var.invalidate();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
