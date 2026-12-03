package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class su extends yc9 {
    public final yu a;

    public su(yu yuVar) {
        this.a = yuVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        k87 k87Var;
        float[] fArr;
        xu xuVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof ov) {
            k87Var = (k87) xuVar.b.get(((ov) view).O);
        } else if (view instanceof jw) {
            k87Var = (k87) xuVar.b.get(((jw) view).M);
        } else {
            k87Var = null;
        }
        if (k87Var != null && k87Var.m != null) {
            Point point = ol.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= k87Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (ol.N(11.0f) * (k87Var.d - k87Var.c)) + i3;
            int size = xuVar.a.size();
            while (true) {
                if (i < size) {
                    k87 k87Var2 = (k87) xuVar.a.get(i);
                    byte b = k87Var2.c;
                    byte b2 = k87Var.c;
                    if (b == b2 && ((k87Var2.a != k87Var.a || k87Var2.b != k87Var.b || b != b2 || k87Var2.d != k87Var.d) && b == b2)) {
                        N = cn9.f(4.0f, (int) Math.ceil(max * k87Var2.f), N);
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
