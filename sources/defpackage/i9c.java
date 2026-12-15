package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class i9c extends rg9 {
    public final byte a;
    public final s9c b;

    public i9c(s9c s9cVar, byte b) {
        this.a = b;
        this.b = s9cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qt3 qt3Var;
        byte b = this.a;
        s9c s9cVar = this.b;
        switch (b) {
            case 0:
                s9cVar.A0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (qt3Var = s9cVar.i1) != null) {
                    qt3Var.f(i, i2);
                    s9cVar.z0();
                    return;
                }
                return;
        }
    }
}
