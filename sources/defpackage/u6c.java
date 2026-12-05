package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class u6c extends ke9 {
    public final byte a;
    public final f7c b;

    public u6c(f7c f7cVar, byte b) {
        this.a = b;
        this.b = f7cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ws3 ws3Var;
        byte b = this.a;
        f7c f7cVar = this.b;
        switch (b) {
            case 0:
                f7cVar.z0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (ws3Var = f7cVar.i1) != null) {
                    ws3Var.f(i, i2);
                    f7cVar.y0();
                    return;
                }
                return;
        }
    }
}
