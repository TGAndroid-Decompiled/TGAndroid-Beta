package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class bsd extends v11 implements hrd {
    public int e;
    public final f0 f;

    public bsd(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.Ej));
    }

    @Override
    public final void updateColors() {
        u11 u11Var = this.d;
        if (u11Var != null) {
            try {
                int v0 = ord.v0(null, ord.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    u11Var.setOuterColor(v0);
                    u11Var.invalidate();
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
