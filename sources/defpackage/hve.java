package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class hve extends ag9 {
    public final int a;
    public final long b;
    public final nve c;

    public hve(nve nveVar, int i, long j) {
        this.c = nveVar;
        this.a = i;
        this.b = j;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            nm.x1(editText);
            editText.clearFocus();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        nve nveVar = this.c;
        nveVar.o();
        tb6 tb6Var = (tb6) recyclerView.getLayoutManager();
        if (tb6Var != null && tb6Var.M0() >= nveVar.s.c.size() - 3) {
            if (nveVar.i()) {
                nveVar.j();
                return;
            }
            boolean z = nveVar.d;
            int i3 = this.a;
            if (z) {
                gj7.w1(i3).J1().g(false);
                return;
            }
            tte tteVar = gj7.w1(i3).m4;
            long j = -this.b;
            if (!tteVar.f(j)) {
                tteVar.p(j);
            }
        }
    }
}
