package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class fv extends mn9 {
    public final lv a;

    public fv(lv lvVar) {
        this.a = lvVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        mg7 mg7Var;
        float[] fArr;
        kv kvVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof bw) {
            mg7Var = (mg7) kvVar.b.get(((bw) view).R);
        } else if (view instanceof ww) {
            mg7Var = (mg7) kvVar.b.get(((ww) view).P);
        } else {
            mg7Var = null;
        }
        if (mg7Var != null && mg7Var.m != null) {
            Point point = cm.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= mg7Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (cm.N(11.0f) * (mg7Var.d - mg7Var.c)) + i3;
            int size = kvVar.a.size();
            while (true) {
                if (i < size) {
                    mg7 mg7Var2 = (mg7) kvVar.a.get(i);
                    byte b = mg7Var2.c;
                    byte b2 = mg7Var.c;
                    if (b == b2 && ((mg7Var2.a != mg7Var.a || mg7Var2.b != mg7Var.b || b != b2 || mg7Var2.d != mg7Var.d) && b == b2)) {
                        N = le9.g(4.0f, (int) Math.ceil(max * mg7Var2.f), N);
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
