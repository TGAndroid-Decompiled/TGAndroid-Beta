package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class kv3 extends wc9 {
    public final jv3[] a = new jv3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        jv3[] jv3VarArr = this.a;
        jv3 jv3Var = jv3VarArr[i];
        if (jv3Var != null) {
            jv3Var.c.removeCallbacks(jv3Var.d);
            if (jv3Var.e) {
                jv3Var.e = false;
                iv3 iv3Var = jv3Var.b;
                if (iv3Var != null) {
                    iv3Var.a(jv3Var.a, false);
                }
            }
            jv3Var.f = true;
        }
        jv3 jv3Var2 = new jv3(recyclerView, i, new iv3(this, (byte) 0));
        jv3VarArr[i] = jv3Var2;
        return jv3Var2;
    }

    public final float b(int i) {
        jv3 jv3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && jv3Var != null && !jv3Var.isFinished()) {
            return jv3Var.getDistance();
        }
        return 0.0f;
    }
}
