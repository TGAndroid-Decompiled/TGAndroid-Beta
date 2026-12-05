package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class mv3 extends ce9 {
    public final lv3[] a = new lv3[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        lv3[] lv3VarArr = this.a;
        lv3 lv3Var = lv3VarArr[i];
        if (lv3Var != null) {
            lv3Var.c.removeCallbacks(lv3Var.d);
            if (lv3Var.e) {
                lv3Var.e = false;
                kv3 kv3Var = lv3Var.b;
                if (kv3Var != null) {
                    kv3Var.a(lv3Var.a, false);
                }
            }
            lv3Var.f = true;
        }
        lv3 lv3Var2 = new lv3(recyclerView, i, new kv3(this, (byte) 0));
        lv3VarArr[i] = lv3Var2;
        return lv3Var2;
    }

    public final float b(int i) {
        lv3 lv3Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && lv3Var != null && !lv3Var.isFinished()) {
            return lv3Var.getDistance();
        }
        return 0.0f;
    }
}
