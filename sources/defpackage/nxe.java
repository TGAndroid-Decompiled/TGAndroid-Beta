package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class nxe extends sh9 {
    public final byte a;
    public final xxe b;

    public nxe(xxe xxeVar, byte b) {
        this.a = b;
        this.b = xxeVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ju3 ju3Var;
        byte b = this.a;
        xxe xxeVar = this.b;
        switch (b) {
            case 0:
                xxeVar.H0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (ju3Var = xxeVar.l1) != null) {
                    ju3Var.f(i, i2);
                    xxeVar.G0();
                    return;
                }
                return;
        }
    }
}
