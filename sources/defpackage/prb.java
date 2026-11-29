package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class prb extends c01 implements tqb {
    public int e;
    public final f0 f;

    public prb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Mj));
    }

    @Override
    public final void updateColors() {
        b01 b01Var = this.d;
        if (b01Var != null) {
            try {
                int w0 = brb.w0(null, brb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    b01Var.setOuterColor(w0);
                    b01Var.invalidate();
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }
}
