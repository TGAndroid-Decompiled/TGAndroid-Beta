package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class bic extends sn9 {
    public final byte a;
    public final lic b;

    public bic(lic licVar, byte b) {
        this.a = b;
        this.b = licVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jw3 jw3Var;
        byte b = this.a;
        lic licVar = this.b;
        switch (b) {
            case 0:
                licVar.H0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (jw3Var = licVar.l1) != null) {
                    jw3Var.f(i, i2);
                    licVar.G0();
                    return;
                }
                return;
        }
    }
}
