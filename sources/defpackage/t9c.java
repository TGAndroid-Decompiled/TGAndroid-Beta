package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class t9c extends xg9 {
    public final byte a;
    public final dac b;

    public t9c(dac dacVar, byte b) {
        this.a = b;
        this.b = dacVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        tt3 tt3Var;
        byte b = this.a;
        dac dacVar = this.b;
        switch (b) {
            case 0:
                dacVar.A0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (tt3Var = dacVar.i1) != null) {
                    tt3Var.f(i, i2);
                    dacVar.z0();
                    return;
                }
                return;
        }
    }
}
