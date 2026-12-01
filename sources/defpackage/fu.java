package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class fu extends hc9 {
    public final lu a;

    public fu(lu luVar) {
        this.a = luVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        s77 s77Var;
        float[] fArr;
        ku kuVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof bv) {
            s77Var = (s77) kuVar.b.get(((bv) view).O);
        } else if (view instanceof wv) {
            s77Var = (s77) kuVar.b.get(((wv) view).M);
        } else {
            s77Var = null;
        }
        if (s77Var != null && s77Var.m != null) {
            Point point = gl.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= s77Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (gl.N(11.0f) * (s77Var.d - s77Var.c)) + i3;
            int size = kuVar.a.size();
            while (true) {
                if (i < size) {
                    s77 s77Var2 = (s77) kuVar.a.get(i);
                    byte b = s77Var2.c;
                    byte b2 = s77Var.c;
                    if (b == b2 && ((s77Var2.a != s77Var.a || s77Var2.b != s77Var.b || b != b2 || s77Var2.d != s77Var.d) && b == b2)) {
                        N = mm9.f(4.0f, (int) Math.ceil(max * s77Var2.f), N);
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
