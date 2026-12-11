package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class cv extends jf9 {
    public final iv a;

    public cv(iv ivVar) {
        this.a = ivVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        u97 u97Var;
        float[] fArr;
        hv hvVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof yv) {
            u97Var = (u97) hvVar.b.get(((yv) view).O);
        } else if (view instanceof tw) {
            u97Var = (u97) hvVar.b.get(((tw) view).M);
        } else {
            u97Var = null;
        }
        if (u97Var != null && u97Var.m != null) {
            Point point = am.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= u97Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (am.N(11.0f) * (u97Var.d - u97Var.c)) + i3;
            int size = hvVar.a.size();
            while (true) {
                if (i < size) {
                    u97 u97Var2 = (u97) hvVar.a.get(i);
                    byte b = u97Var2.c;
                    byte b2 = u97Var.c;
                    if (b == b2 && ((u97Var2.a != u97Var.a || u97Var2.b != u97Var.b || b != b2 || u97Var2.d != u97Var.d) && b == b2)) {
                        N = gp9.f(4.0f, (int) Math.ceil(max * u97Var2.f), N);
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
