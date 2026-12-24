package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class icc extends si9 {
    public final byte a;
    public final scc b;

    public icc(scc sccVar, byte b) {
        this.a = b;
        this.b = sccVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wt3 wt3Var;
        byte b = this.a;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                sccVar.A0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (wt3Var = sccVar.i1) != null) {
                    wt3Var.f(i, i2);
                    sccVar.z0();
                    return;
                }
                return;
        }
    }
}
