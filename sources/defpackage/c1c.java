package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class c1c extends i01 implements h0c {
    public int e;
    public final f0 f;

    public c1c(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.Ej));
    }

    @Override
    public final void updateColors() {
        h01 h01Var = this.d;
        if (h01Var != null) {
            try {
                int v0 = p0c.v0(null, p0c.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    h01Var.setOuterColor(v0);
                    h01Var.invalidate();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
