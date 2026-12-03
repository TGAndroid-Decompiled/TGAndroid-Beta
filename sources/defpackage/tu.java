package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class tu extends zc9 {
    public final zu a;

    public tu(zu zuVar) {
        this.a = zuVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        m87 m87Var;
        float[] fArr;
        yu yuVar = this.a.w;
        int i = 0;
        rect.bottom = 0;
        if (view instanceof pv) {
            m87Var = (m87) yuVar.b.get(((pv) view).O);
        } else if (view instanceof kw) {
            m87Var = (m87) yuVar.b.get(((kw) view).M);
        } else {
            m87Var = null;
        }
        if (m87Var != null && m87Var.m != null) {
            Point point = pl.q;
            float max = Math.max(point.x, point.y) * 0.5f;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= m87Var.m.length) {
                    break;
                }
                i3 += (int) Math.ceil(fArr[i2] * max);
                i2++;
            }
            int N = (pl.N(11.0f) * (m87Var.d - m87Var.c)) + i3;
            int size = yuVar.a.size();
            while (true) {
                if (i < size) {
                    m87 m87Var2 = (m87) yuVar.a.get(i);
                    byte b = m87Var2.c;
                    byte b2 = m87Var.c;
                    if (b == b2 && ((m87Var2.a != m87Var.a || m87Var2.b != m87Var.b || b != b2 || m87Var2.d != m87Var.d) && b == b2)) {
                        N = ep9.f(4.0f, (int) Math.ceil(max * m87Var2.f), N);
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
