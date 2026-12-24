package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class dv extends mi9 {
    public final jv a;

    public dv(jv jvVar) {
        this.a = jvVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        xb7 xb7Var;
        float[] fArr;
        iv ivVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof zv) {
            xb7Var = (xb7) ivVar.b.get(((zv) view).O);
        } else if (view instanceof uw) {
            xb7Var = (xb7) ivVar.b.get(((uw) view).M);
        } else {
            xb7Var = null;
        }
        if (xb7Var != null && xb7Var.m != null) {
            Point point = bm.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= xb7Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (bm.N(11.0f) * (xb7Var.d - xb7Var.c)) + i3;
            int size = ivVar.a.size();
            while (true) {
                if (i < size) {
                    xb7 xb7Var2 = (xb7) ivVar.a.get(i);
                    byte b = xb7Var2.c;
                    byte b2 = xb7Var.c;
                    if (b == b2 && ((xb7Var2.a != xb7Var.a || xb7Var2.b != xb7Var.b || b != b2 || xb7Var2.d != xb7Var.d) && b == b2)) {
                        N = nu9.f(4.0f, (int) Math.ceil(max * xb7Var2.f), N);
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
            rect.bottom = -N;
        }
    }
}
