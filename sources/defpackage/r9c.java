package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class r9c extends vg9 {
    public final byte a;
    public final bac b;

    public r9c(bac bacVar, byte b) {
        this.a = b;
        this.b = bacVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        tt3 tt3Var;
        byte b = this.a;
        bac bacVar = this.b;
        switch (b) {
            case 0:
                bacVar.A0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (tt3Var = bacVar.i1) != null) {
                    tt3Var.f(i, i2);
                    bacVar.z0();
                    return;
                }
                return;
        }
    }
}
