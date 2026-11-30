package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class gu extends db9 {
    public final mu a;

    public gu(mu muVar) {
        this.a = muVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        s67 s67Var;
        float[] fArr;
        lu luVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof cv) {
            s67Var = (s67) luVar.b.get(((cv) view).O);
        } else if (view instanceof xv) {
            s67Var = (s67) luVar.b.get(((xv) view).M);
        } else {
            s67Var = null;
        }
        if (s67Var != null && s67Var.m != null) {
            Point point = hl.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= s67Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (hl.N(11.0f) * (s67Var.d - s67Var.c)) + i3;
            int size = luVar.a.size();
            while (true) {
                if (i < size) {
                    s67 s67Var2 = (s67) luVar.a.get(i);
                    byte b = s67Var2.c;
                    byte b2 = s67Var.c;
                    if (b == b2 && ((s67Var2.a != s67Var.a || s67Var2.b != s67Var.b || b != b2 || s67Var2.d != s67Var.d) && b == b2)) {
                        N = jl9.f(4.0f, (int) Math.ceil(max * s67Var2.f), N);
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
