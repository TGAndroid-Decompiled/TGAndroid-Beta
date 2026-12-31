package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class iv3 extends zb9 {
    public final hv3[] a = new hv3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        hv3[] hv3VarArr = this.a;
        hv3 hv3Var = hv3VarArr[i];
        if (hv3Var != null) {
            hv3Var.c.removeCallbacks(hv3Var.d);
            if (hv3Var.e) {
                hv3Var.e = false;
                gv3 gv3Var = hv3Var.b;
                if (gv3Var != null) {
                    gv3Var.a(hv3Var.a, false);
                }
            }
            hv3Var.f = true;
        }
        hv3 hv3Var2 = new hv3(recyclerView, i, new gv3(this, (byte) 0));
        hv3VarArr[i] = hv3Var2;
        return hv3Var2;
    }

    public final float b(int i) {
        hv3 hv3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && hv3Var != null && !hv3Var.isFinished()) {
            return hv3Var.getDistance();
        }
        return 0.0f;
    }
}
