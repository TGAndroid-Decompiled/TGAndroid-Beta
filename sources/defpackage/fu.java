package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class fu extends ic9 {
    public final lu a;

    public fu(lu luVar) {
        this.a = luVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        r77 r77Var;
        float[] fArr;
        ku kuVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof bv) {
            r77Var = (r77) kuVar.b.get(((bv) view).O);
        } else if (view instanceof wv) {
            r77Var = (r77) kuVar.b.get(((wv) view).M);
        } else {
            r77Var = null;
        }
        if (r77Var != null && r77Var.m != null) {
            Point point = gl.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= r77Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (gl.N(11.0f) * (r77Var.d - r77Var.c)) + i3;
            int size = kuVar.a.size();
            while (true) {
                if (i < size) {
                    r77 r77Var2 = (r77) kuVar.a.get(i);
                    byte b = r77Var2.c;
                    byte b2 = r77Var.c;
                    if (b == b2 && ((r77Var2.a != r77Var.a || r77Var2.b != r77Var.b || b != b2 || r77Var2.d != r77Var.d) && b == b2)) {
                        N = nm9.f(4.0f, (int) Math.ceil(max * r77Var2.f), N);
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
