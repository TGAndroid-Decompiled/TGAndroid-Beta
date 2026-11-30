package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class f4c extends kb9 {
    public final int a;
    public final long b;
    public final l4c c;

    public f4c(l4c l4cVar, int i, long j) {
        this.c = l4cVar;
        this.a = i;
        this.b = j;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            hl.u1(editText);
            editText.clearFocus();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        l4c l4cVar = this.c;
        l4cVar.o();
        e76 e76Var = (e76) recyclerView.getLayoutManager();
        if (e76Var != null && e76Var.M0() >= l4cVar.s.c.size() - 3) {
            if (l4cVar.i()) {
                l4cVar.j();
                return;
            }
            boolean z = l4cVar.d;
            int i3 = this.a;
            if (z) {
                ef7.s1(i3).F1().g(false);
                return;
            }
            p2c p2cVar = ef7.s1(i3).h4;
            long j = -this.b;
            if (!p2cVar.e(j)) {
                p2cVar.o(j);
            }
        }
    }
}
