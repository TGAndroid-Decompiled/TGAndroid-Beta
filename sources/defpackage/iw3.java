package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class iw3 extends mg9 {
    public final hw3[] a = new hw3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        hw3[] hw3VarArr = this.a;
        hw3 hw3Var = hw3VarArr[i];
        if (hw3Var != null) {
            hw3Var.c.removeCallbacks(hw3Var.d);
            if (hw3Var.e) {
                hw3Var.e = false;
                gw3 gw3Var = hw3Var.b;
                if (gw3Var != null) {
                    gw3Var.a(hw3Var.a, false);
                }
            }
            hw3Var.f = true;
        }
        hw3 hw3Var2 = new hw3(recyclerView, i, new gw3(this, (byte) 0));
        hw3VarArr[i] = hw3Var2;
        return hw3Var2;
    }

    public final float b(int i) {
        hw3 hw3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && hw3Var != null && !hw3Var.isFinished()) {
            return hw3Var.getDistance();
        }
        return 0.0f;
    }
}
