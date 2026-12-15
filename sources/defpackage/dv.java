package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class dv extends pg9 {
    public final jv a;

    public dv(jv jvVar) {
        this.a = jvVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        ta7 ta7Var;
        float[] fArr;
        iv ivVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof zv) {
            ta7Var = (ta7) ivVar.b.get(((zv) view).O);
        } else if (view instanceof uw) {
            ta7Var = (ta7) ivVar.b.get(((uw) view).M);
        } else {
            ta7Var = null;
        }
        if (ta7Var != null && ta7Var.m != null) {
            Point point = bm.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= ta7Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (bm.N(11.0f) * (ta7Var.d - ta7Var.c)) + i3;
            int size = ivVar.a.size();
            while (true) {
                if (i < size) {
                    ta7 ta7Var2 = (ta7) ivVar.a.get(i);
                    byte b = ta7Var2.c;
                    byte b2 = ta7Var.c;
                    if (b == b2 && ((ta7Var2.a != ta7Var.a || ta7Var2.b != ta7Var.b || b != b2 || ta7Var2.d != ta7Var.d) && b == b2)) {
                        N = qs9.f(4.0f, (int) Math.ceil(max * ta7Var2.f), N);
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
