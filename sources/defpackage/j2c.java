package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class j2c extends na9 {
    public final byte a;
    public final u2c b;

    public j2c(u2c u2cVar, byte b) {
        this.a = b;
        this.b = u2cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        as3 as3Var;
        byte b = this.a;
        u2c u2cVar = this.b;
        switch (b) {
            case 0:
                u2cVar.z0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (as3Var = u2cVar.i1) != null) {
                    as3Var.f(i, i2);
                    u2cVar.y0();
                    return;
                }
                return;
        }
    }
}
