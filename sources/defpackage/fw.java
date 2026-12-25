package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class fw extends fo9 {
    public final lw a;

    public fw(lw lwVar) {
        this.a = lwVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        ih7 ih7Var;
        float[] fArr;
        kw kwVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof bx) {
            ih7Var = (ih7) kwVar.b.get(((bx) view).R);
        } else if (view instanceof wx) {
            ih7Var = (ih7) kwVar.b.get(((wx) view).P);
        } else {
            ih7Var = null;
        }
        if (ih7Var != null && ih7Var.m != null) {
            Point point = cn.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= ih7Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (cn.N(11.0f) * (ih7Var.d - ih7Var.c)) + i3;
            int size = kwVar.a.size();
            while (true) {
                if (i < size) {
                    ih7 ih7Var2 = (ih7) kwVar.a.get(i);
                    byte b = ih7Var2.c;
                    byte b2 = ih7Var.c;
                    if (b == b2 && ((ih7Var2.a != ih7Var.a || ih7Var2.b != ih7Var.b || b != b2 || ih7Var2.d != ih7Var.d) && b == b2)) {
                        N = hd9.f(4.0f, (int) Math.ceil(max * ih7Var2.f), N);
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
