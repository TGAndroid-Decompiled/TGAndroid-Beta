package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class jw3 extends pg9 {
    public final iw3[] a = new iw3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        iw3[] iw3VarArr = this.a;
        iw3 iw3Var = iw3VarArr[i];
        if (iw3Var != null) {
            iw3Var.c.removeCallbacks(iw3Var.d);
            if (iw3Var.e) {
                iw3Var.e = false;
                hw3 hw3Var = iw3Var.b;
                if (hw3Var != null) {
                    hw3Var.a(iw3Var.a, false);
                }
            }
            iw3Var.f = true;
        }
        iw3 iw3Var2 = new iw3(recyclerView, i, new hw3(this, (byte) 0));
        iw3VarArr[i] = iw3Var2;
        return iw3Var2;
    }

    public final float b(int i) {
        iw3 iw3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && iw3Var != null && !iw3Var.isFinished()) {
            return iw3Var.getDistance();
        }
        return 0.0f;
    }
}
