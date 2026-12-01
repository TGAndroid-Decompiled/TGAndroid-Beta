package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class n4c extends pc9 {
    public final byte a;
    public final y4c b;

    public n4c(y4c y4cVar, byte b) {
        this.a = b;
        this.b = y4cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        as3 as3Var;
        byte b = this.a;
        y4c y4cVar = this.b;
        switch (b) {
            case 0:
                y4cVar.z0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (as3Var = y4cVar.i1) != null) {
                    as3Var.f(i, i2);
                    y4cVar.y0();
                    return;
                }
                return;
        }
    }
}
