package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class st3 extends v99 {
    public final rt3[] a = new rt3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        rt3 rt3Var = new rt3(recyclerView, i, new qt3(this, (byte) 0));
        this.a[i] = rt3Var;
        return rt3Var;
    }

    public final float b(int i) {
        rt3 rt3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && rt3Var != null && !rt3Var.isFinished()) {
            return rt3Var.getDistance();
        }
        return 0.0f;
    }
}
