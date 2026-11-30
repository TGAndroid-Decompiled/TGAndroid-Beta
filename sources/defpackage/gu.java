package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class gu extends x99 {
    public final mu a;

    public gu(mu muVar) {
        this.a = muVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        q57 q57Var;
        float[] fArr;
        lu luVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof cv) {
            q57Var = (q57) luVar.b.get(((cv) view).O);
        } else if (view instanceof xv) {
            q57Var = (q57) luVar.b.get(((xv) view).M);
        } else {
            q57Var = null;
        }
        if (q57Var != null && q57Var.m != null) {
            Point point = gl.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= q57Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (gl.N(11.0f) * (q57Var.d - q57Var.c)) + i3;
            int size = luVar.a.size();
            while (true) {
                if (i < size) {
                    q57 q57Var2 = (q57) luVar.a.get(i);
                    byte b = q57Var2.c;
                    byte b2 = q57Var.c;
                    if (b == b2 && ((q57Var2.a != q57Var.a || q57Var2.b != q57Var.b || b != b2 || q57Var2.d != q57Var.d) && b == b2)) {
                        N = ck9.f(4.0f, (int) Math.ceil(max * q57Var2.f), N);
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
