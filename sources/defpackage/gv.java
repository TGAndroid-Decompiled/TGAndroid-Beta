package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class gv extends ga9 {
    public final mv a;

    public gv(mv mvVar) {
        this.a = mvVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        k67 k67Var;
        float[] fArr;
        lv lvVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof cw) {
            k67Var = (k67) lvVar.b.get(((cw) view).O);
        } else if (view instanceof xw) {
            k67Var = (k67) lvVar.b.get(((xw) view).M);
        } else {
            k67Var = null;
        }
        if (k67Var != null && k67Var.m != null) {
            Point point = hm.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= k67Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int M = (hm.M(11.0f) * (k67Var.d - k67Var.c)) + i3;
            int size = lvVar.a.size();
            while (true) {
                if (i < size) {
                    k67 k67Var2 = (k67) lvVar.a.get(i);
                    byte b = k67Var2.c;
                    byte b2 = k67Var.c;
                    if (b == b2 && ((k67Var2.a != k67Var.a || k67Var2.b != k67Var.b || b != b2 || k67Var2.d != k67Var.d) && b == b2)) {
                        M = mk9.f(4.0f, (int) Math.ceil(max * k67Var2.f), M);
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
            rect.bottom = -M;
        }
    }
}
