package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class l4c extends oc9 {
    public final byte a;
    public final w4c b;

    public l4c(w4c w4cVar, byte b) {
        this.a = b;
        this.b = w4cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bs3 bs3Var;
        byte b = this.a;
        w4c w4cVar = this.b;
        switch (b) {
            case 0:
                w4cVar.y0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (bs3Var = w4cVar.i1) != null) {
                    bs3Var.f(i, i2);
                    w4cVar.x0();
                    return;
                }
                return;
        }
    }
}
