package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.c0;
public final class lme extends u01 implements rle {
    public int e;
    public final c0 f;

    public lme(c0 c0Var, Context context) {
        super(context);
        this.f = c0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.Ej));
    }

    @Override
    public final void updateColors() {
        t01 t01Var = this.d;
        if (t01Var != null) {
            try {
                int v0 = yle.v0(null, yle.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    t01Var.setOuterColor(v0);
                    t01Var.invalidate();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
