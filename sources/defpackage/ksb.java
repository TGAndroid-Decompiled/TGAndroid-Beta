package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class ksb extends dz0 implements qrb {
    public int e;
    public final f0 f;

    public ksb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Mj));
    }

    @Override
    public final void updateColors() {
        cz0 cz0Var = this.d;
        if (cz0Var != null) {
            try {
                int w0 = xrb.w0(null, xrb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    cz0Var.setOuterColor(w0);
                    cz0Var.invalidate();
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}
