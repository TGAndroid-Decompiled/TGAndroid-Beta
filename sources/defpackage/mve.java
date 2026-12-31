package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.c0;
public final class mve extends j01 implements tue {
    public int e;
    public final c0 f;

    public mve(c0 c0Var, Context context) {
        super(context);
        this.f = c0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.Ej));
    }

    @Override
    public final void updateColors() {
        i01 i01Var = this.d;
        if (i01Var != null) {
            try {
                int v0 = ave.v0(null, ave.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    i01Var.setOuterColor(v0);
                    i01Var.invalidate();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
