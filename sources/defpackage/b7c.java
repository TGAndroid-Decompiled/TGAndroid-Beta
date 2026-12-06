package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class b7c extends ue9 {
    public final byte a;
    public final l7c b;

    public b7c(l7c l7cVar, byte b) {
        this.a = b;
        this.b = l7cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        at3 at3Var;
        byte b = this.a;
        l7c l7cVar = this.b;
        switch (b) {
            case 0:
                l7cVar.z0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (at3Var = l7cVar.i1) != null) {
                    at3Var.f(i, i2);
                    l7cVar.y0();
                    return;
                }
                return;
        }
    }
}
