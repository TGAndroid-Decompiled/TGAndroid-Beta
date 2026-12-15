package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class dv extends lg9 {
    public final jv a;

    public dv(jv jvVar) {
        this.a = jvVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        pa7 pa7Var;
        float[] fArr;
        iv ivVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof zv) {
            pa7Var = (pa7) ivVar.b.get(((zv) view).O);
        } else if (view instanceof uw) {
            pa7Var = (pa7) ivVar.b.get(((uw) view).M);
        } else {
            pa7Var = null;
        }
        if (pa7Var != null && pa7Var.m != null) {
            Point point = bm.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= pa7Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (bm.N(11.0f) * (pa7Var.d - pa7Var.c)) + i3;
            int size = ivVar.a.size();
            while (true) {
                if (i < size) {
                    pa7 pa7Var2 = (pa7) ivVar.a.get(i);
                    byte b = pa7Var2.c;
                    byte b2 = pa7Var.c;
                    if (b == b2 && ((pa7Var2.a != pa7Var.a || pa7Var2.b != pa7Var.b || b != b2 || pa7Var2.d != pa7Var.d) && b == b2)) {
                        N = ms9.f(4.0f, (int) Math.ceil(max * pa7Var2.f), N);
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
