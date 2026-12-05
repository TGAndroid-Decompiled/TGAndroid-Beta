package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class tu extends ee9 {
    public final zu a;

    public tu(zu zuVar) {
        this.a = zuVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        w87 w87Var;
        float[] fArr;
        yu yuVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof pv) {
            w87Var = (w87) yuVar.b.get(((pv) view).O);
        } else if (view instanceof kw) {
            w87Var = (w87) yuVar.b.get(((kw) view).M);
        } else {
            w87Var = null;
        }
        if (w87Var != null && w87Var.m != null) {
            Point point = pl.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= w87Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (pl.N(11.0f) * (w87Var.d - w87Var.c)) + i3;
            int size = yuVar.a.size();
            while (true) {
                if (i < size) {
                    w87 w87Var2 = (w87) yuVar.a.get(i);
                    byte b = w87Var2.c;
                    byte b2 = w87Var.c;
                    if (b == b2 && ((w87Var2.a != w87Var.a || w87Var2.b != w87Var.b || b != b2 || w87Var2.d != w87Var.d) && b == b2)) {
                        N = io9.f(4.0f, (int) Math.ceil(max * w87Var2.f), N);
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
