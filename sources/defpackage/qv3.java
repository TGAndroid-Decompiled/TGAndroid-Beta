package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class qv3 extends me9 {
    public final pv3[] a = new pv3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        pv3[] pv3VarArr = this.a;
        pv3 pv3Var = pv3VarArr[i];
        if (pv3Var != null) {
            pv3Var.c.removeCallbacks(pv3Var.d);
            if (pv3Var.e) {
                pv3Var.e = false;
                ov3 ov3Var = pv3Var.b;
                if (ov3Var != null) {
                    ov3Var.a(pv3Var.a, false);
                }
            }
            pv3Var.f = true;
        }
        pv3 pv3Var2 = new pv3(recyclerView, i, new ov3(this, (byte) 0));
        pv3VarArr[i] = pv3Var2;
        return pv3Var2;
    }

    public final float b(int i) {
        pv3 pv3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && pv3Var != null && !pv3Var.isFinished()) {
            return pv3Var.getDistance();
        }
        return 0.0f;
    }
}
