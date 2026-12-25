package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class c04 extends do9 {
    public final b04[] a = new b04[4];
    public final ArrayList b = new ArrayList();

    @Override
    public final EdgeEffect a(RecyclerView recyclerView, int i) {
        b04[] b04VarArr = this.a;
        b04 b04Var = b04VarArr[i];
        if (b04Var != null) {
            b04Var.c.removeCallbacks(b04Var.d);
            if (b04Var.e) {
                b04Var.e = false;
                a04 a04Var = b04Var.b;
                if (a04Var != null) {
                    a04Var.a(b04Var.a, false);
                }
            }
            b04Var.f = true;
        }
        b04 b04Var2 = new b04(recyclerView, i, new a04(this, (byte) 0));
        b04VarArr[i] = b04Var2;
        return b04Var2;
    }

    public final float b(int i) {
        b04 b04Var = this.a[i];
        if (Build.VERSION.SDK_INT >= 31 && b04Var != null && !b04Var.isFinished()) {
            return b04Var.getDistance();
        }
        return 0.0f;
    }
}
