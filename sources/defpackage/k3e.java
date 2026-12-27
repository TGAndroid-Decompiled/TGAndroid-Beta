package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class k3e extends fp9 {
    public final byte a;
    public final u3e b;

    public k3e(u3e u3eVar, byte b) {
        this.a = b;
        this.b = u3eVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        kx3 kx3Var;
        byte b = this.a;
        u3e u3eVar = this.b;
        switch (b) {
            case 0:
                u3eVar.H0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (kx3Var = u3eVar.l1) != null) {
                    kx3Var.f(i, i2);
                    u3eVar.G0();
                    return;
                }
                return;
        }
    }
}
