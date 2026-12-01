package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class qu3 extends gc9 {
    public final pu3[] a = new pu3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        pu3[] pu3VarArr = this.a;
        pu3 pu3Var = pu3VarArr[i];
        if (pu3Var != null) {
            pu3Var.c.removeCallbacks(pu3Var.d);
            if (pu3Var.e) {
                pu3Var.e = false;
                ou3 ou3Var = pu3Var.b;
                if (ou3Var != null) {
                    ou3Var.a(pu3Var.a, false);
                }
            }
            pu3Var.f = true;
        }
        pu3 pu3Var2 = new pu3(recyclerView, i, new ou3(this, (byte) 0));
        pu3VarArr[i] = pu3Var2;
        return pu3Var2;
    }

    public final float b(int i) {
        pu3 pu3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && pu3Var != null && !pu3Var.isFinished()) {
            return pu3Var.getDistance();
        }
        return 0.0f;
    }
}
