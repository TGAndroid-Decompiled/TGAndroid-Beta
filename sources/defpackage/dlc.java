package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class dlc extends lp9 {
    public final int a;
    public final long b;
    public final jlc c;

    public dlc(jlc jlcVar, int i, long j) {
        this.c = jlcVar;
        this.a = i;
        this.b = j;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            cn.x1(editText);
            editText.clearFocus();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jlc jlcVar = this.c;
        jlcVar.o();
        di6 di6Var = (di6) recyclerView.getLayoutManager();
        if (di6Var != null && di6Var.M0() >= jlcVar.s.c.size() - 3) {
            if (jlcVar.i()) {
                jlcVar.j();
                return;
            }
            boolean z = jlcVar.d;
            int i3 = this.a;
            if (z) {
                pq7.v1(i3).I1().g(false);
                return;
            }
            qjc qjcVar = pq7.v1(i3).m4;
            long j = -this.b;
            if (!qjcVar.f(j)) {
                qjcVar.p(j);
            }
        }
    }
}
