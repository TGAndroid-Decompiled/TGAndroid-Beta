package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class p9c extends ug9 {
    public final byte a;
    public final z9c b;

    public p9c(z9c z9cVar, byte b) {
        this.a = b;
        this.b = z9cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        st3 st3Var;
        byte b = this.a;
        z9c z9cVar = this.b;
        switch (b) {
            case 0:
                z9cVar.A0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (st3Var = z9cVar.i1) != null) {
                    st3Var.f(i, i2);
                    z9cVar.z0();
                    return;
                }
                return;
        }
    }
}
