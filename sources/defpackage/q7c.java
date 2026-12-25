package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class q7c extends z11 implements w6c {
    public int e;
    public final f0 f;

    public q7c(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.Ej));
    }

    @Override
    public final void updateColors() {
        y11 y11Var = this.d;
        if (y11Var != null) {
            try {
                int v0 = d7c.v0(null, d7c.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    y11Var.setOuterColor(v0);
                    y11Var.invalidate();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }
}
