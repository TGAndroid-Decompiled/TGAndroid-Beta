package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class g5c extends fd9 {
    public final byte a;
    public final r5c b;

    public g5c(r5c r5cVar, byte b) {
        this.a = b;
        this.b = r5cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vs3 vs3Var;
        byte b = this.a;
        r5c r5cVar = this.b;
        switch (b) {
            case 0:
                r5cVar.z0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (vs3Var = r5cVar.i1) != null) {
                    vs3Var.f(i, i2);
                    r5cVar.y0();
                    return;
                }
                return;
        }
    }
}
