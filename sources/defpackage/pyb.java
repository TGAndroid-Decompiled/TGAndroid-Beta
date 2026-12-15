package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class pyb extends l01 implements vxb {
    public int e;
    public final f0 f;

    public pyb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.Ej));
    }

    @Override
    public final void updateColors() {
        k01 k01Var = this.d;
        if (k01Var != null) {
            try {
                int v0 = cyb.v0(null, cyb.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    k01Var.setOuterColor(v0);
                    k01Var.invalidate();
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }
}
