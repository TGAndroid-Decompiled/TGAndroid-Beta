package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ru3 extends ea9 {
    public final qu3[] a = new qu3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        qu3 qu3Var = new qu3(recyclerView, i, new pu3(this, (byte) 0));
        this.a[i] = qu3Var;
        return qu3Var;
    }

    public final float b(int i) {
        qu3 qu3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && qu3Var != null && !qu3Var.isFinished()) {
            return qu3Var.getDistance();
        }
        return 0.0f;
    }
}
