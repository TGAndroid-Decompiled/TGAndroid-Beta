package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class su extends zc9 {
    public final yu a;

    public su(yu yuVar) {
        this.a = yuVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        l87 l87Var;
        float[] fArr;
        xu xuVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof ov) {
            l87Var = (l87) xuVar.b.get(((ov) view).O);
        } else if (view instanceof jw) {
            l87Var = (l87) xuVar.b.get(((jw) view).M);
        } else {
            l87Var = null;
        }
        if (l87Var != null && l87Var.m != null) {
            Point point = ol.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= l87Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (ol.N(11.0f) * (l87Var.d - l87Var.c)) + i3;
            int size = xuVar.a.size();
            while (true) {
                if (i < size) {
                    l87 l87Var2 = (l87) xuVar.a.get(i);
                    byte b = l87Var2.c;
                    byte b2 = l87Var.c;
                    if (b == b2 && ((l87Var2.a != l87Var.a || l87Var2.b != l87Var.b || b != b2 || l87Var2.d != l87Var.d) && b == b2)) {
                        N = dn9.f(4.0f, (int) Math.ceil(max * l87Var2.f), N);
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
