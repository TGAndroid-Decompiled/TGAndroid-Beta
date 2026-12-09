package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class v7c extends yf9 {
    public final byte a;
    public final f8c b;

    public v7c(f8c f8cVar, byte b) {
        this.a = b;
        this.b = f8cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        et3 et3Var;
        byte b = this.a;
        f8c f8cVar = this.b;
        switch (b) {
            case 0:
                f8cVar.z0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (et3Var = f8cVar.i1) != null) {
                    et3Var.f(i, i2);
                    f8cVar.y0();
                    return;
                }
                return;
        }
    }
}
