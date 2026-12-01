package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class ptb extends oz0 implements vsb {
    public int e;
    public final f0 f;

    public ptb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Mj));
    }

    @Override
    public final void updateColors() {
        nz0 nz0Var = this.d;
        if (nz0Var != null) {
            try {
                int w0 = ctb.w0(null, ctb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    nz0Var.setOuterColor(w0);
                    nz0Var.invalidate();
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }
}
