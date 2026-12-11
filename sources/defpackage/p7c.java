package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class p7c extends pf9 {
    public final byte a;
    public final z7c b;

    public p7c(z7c z7cVar, byte b) {
        this.a = b;
        this.b = z7cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ct3 ct3Var;
        byte b = this.a;
        z7c z7cVar = this.b;
        switch (b) {
            case 0:
                z7cVar.A0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (ct3Var = z7cVar.i1) != null) {
                    ct3Var.f(i, i2);
                    z7cVar.z0();
                    return;
                }
                return;
        }
    }
}
