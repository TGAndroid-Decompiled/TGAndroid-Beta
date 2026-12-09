package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class dv extends sf9 {
    public final jv a;

    public dv(jv jvVar) {
        this.a = jvVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        ha7 ha7Var;
        float[] fArr;
        iv ivVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof zv) {
            ha7Var = (ha7) ivVar.b.get(((zv) view).O);
        } else if (view instanceof uw) {
            ha7Var = (ha7) ivVar.b.get(((uw) view).M);
        } else {
            ha7Var = null;
        }
        if (ha7Var != null && ha7Var.m != null) {
            Point point = bm.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= ha7Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (bm.N(11.0f) * (ha7Var.d - ha7Var.c)) + i3;
            int size = ivVar.a.size();
            while (true) {
                if (i < size) {
                    ha7 ha7Var2 = (ha7) ivVar.a.get(i);
                    byte b = ha7Var2.c;
                    byte b2 = ha7Var.c;
                    if (b == b2 && ((ha7Var2.a != ha7Var.a || ha7Var2.b != ha7Var.b || b != b2 || ha7Var2.d != ha7Var.d) && b == b2)) {
                        N = op9.f(4.0f, (int) Math.ceil(max * ha7Var2.f), N);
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
