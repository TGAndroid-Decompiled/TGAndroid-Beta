package defpackage;

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.c0;
public final class nje extends t01 implements tie {
    public int e;
    public final c0 f;

    public nje(c0 c0Var, Context context) {
        super(context);
        this.f = c0Var;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.Ej));
    }

    @Override
    public final void updateColors() {
        s01 s01Var = this.d;
        if (s01Var != null) {
            try {
                int v0 = aje.v0(null, aje.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    s01Var.setOuterColor(v0);
                    s01Var.invalidate();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }
}
