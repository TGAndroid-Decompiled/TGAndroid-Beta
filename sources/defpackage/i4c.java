package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class i4c extends lc9 {
    public final byte a;
    public final t4c b;

    public i4c(t4c t4cVar, byte b) {
        this.a = b;
        this.b = t4cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        as3 as3Var;
        byte b = this.a;
        t4c t4cVar = this.b;
        switch (b) {
            case 0:
                t4cVar.y0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (as3Var = t4cVar.i1) != null) {
                    as3Var.f(i, i2);
                    t4cVar.x0();
                    return;
                }
                return;
        }
    }
}
