package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class e04 extends dp9 {
    public final d04[] a = new d04[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        d04[] d04VarArr = this.a;
        d04 d04Var = d04VarArr[i];
        if (d04Var != null) {
            d04Var.c.removeCallbacks(d04Var.d);
            if (d04Var.e) {
                d04Var.e = false;
                c04 c04Var = d04Var.b;
                if (c04Var != null) {
                    c04Var.a(d04Var.a, false);
                }
            }
            d04Var.f = true;
        }
        d04 d04Var2 = new d04(recyclerView, i, new c04(this, (byte) 0));
        d04VarArr[i] = d04Var2;
        return d04Var2;
    }

    public final float b(int i) {
        d04 d04Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && d04Var != null && !d04Var.isFinished()) {
            return d04Var.getDistance();
        }
        return 0.0f;
    }
}
