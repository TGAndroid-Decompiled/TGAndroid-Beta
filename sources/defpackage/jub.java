package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;
public final class jub extends a01 implements otb {
    public int e;
    public final f0 f;

    public jub(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Mj));
    }

    @Override
    public final void updateColors() {
        zz0 zz0Var = this.d;
        if (zz0Var != null) {
            try {
                int w0 = wtb.w0(null, wtb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    zz0Var.setOuterColor(w0);
                    zz0Var.invalidate();
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }
}
