package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ru3 extends fc9 {
    public final qu3[] a = new qu3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        qu3[] qu3VarArr = this.a;
        qu3 qu3Var = qu3VarArr[i];
        if (qu3Var != null) {
            qu3Var.c.removeCallbacks(qu3Var.d);
            if (qu3Var.e) {
                qu3Var.e = false;
                pu3 pu3Var = qu3Var.b;
                if (pu3Var != null) {
                    pu3Var.a(qu3Var.a, false);
                }
            }
            qu3Var.f = true;
        }
        qu3 qu3Var2 = new qu3(recyclerView, i, new pu3(this, (byte) 0));
        qu3VarArr[i] = qu3Var2;
        return qu3Var2;
    }

    public final float b(int i) {
        qu3 qu3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && qu3Var != null && !qu3Var.isFinished()) {
            return qu3Var.getDistance();
        }
        return 0.0f;
    }
}
