package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class f6f extends hc9 {
    public final byte a;
    public final l6f b;

    public f6f(l6f l6fVar, byte b) {
        this.a = b;
        this.b = l6fVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ts3 ts3Var;
        byte b = this.a;
        l6f l6fVar = this.b;
        switch (b) {
            case 0:
                l6fVar.H0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (ts3Var = l6fVar.l1) != null) {
                    ts3Var.f(i, i2);
                    l6fVar.F0();
                    return;
                }
                return;
        }
    }
}
