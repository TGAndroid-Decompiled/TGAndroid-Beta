package defpackage;

import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
public final class f5c extends ed9 {
    public final byte a;
    public final q5c b;

    public f5c(q5c q5cVar, byte b) {
        this.a = b;
        this.b = q5cVar;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        us3 us3Var;
        byte b = this.a;
        q5c q5cVar = this.b;
        switch (b) {
            case 0:
                q5cVar.z0();
                return;
            default:
                if (Build.VERSION.SDK_INT >= 31 && (us3Var = q5cVar.i1) != null) {
                    us3Var.f(i, i2);
                    q5cVar.y0();
                    return;
                }
                return;
        }
    }
}
