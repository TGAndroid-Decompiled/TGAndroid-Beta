package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class f3c extends kb9 {
    public final byte a;
    public final r3c b;

    public f3c(r3c r3cVar, byte b) {
        this.a = b;
        this.b = r3cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        gr3 gr3Var;
        byte b = this.a;
        r3c r3cVar = this.b;
        switch (b) {
            case 0:
                r3cVar.y0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (gr3Var = r3cVar.i1) != null) {
                    gr3Var.f(i, i2);
                    r3cVar.x0();
                    return;
                }
                return;
        }
    }
}
