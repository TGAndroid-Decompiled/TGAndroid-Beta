package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class t7c extends ke9 {
    public final int a;
    public final long b;
    public final z7c c;

    public t7c(z7c z7cVar, int i, long j) {
        this.c = z7cVar;
        this.a = i;
        this.b = j;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            pl.v1(editText);
            editText.clearFocus();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        z7c z7cVar = this.c;
        z7cVar.o();
        g96 g96Var = (g96) recyclerView.getLayoutManager();
        if (g96Var != null && g96Var.M0() >= z7cVar.s.c.size() - 3) {
            if (z7cVar.i()) {
                z7cVar.j();
                return;
            }
            boolean z = z7cVar.d;
            int i3 = this.a;
            if (z) {
                kh7.s1(i3).F1().g(false);
                return;
            }
            e6c e6cVar = kh7.s1(i3).j4;
            long j = -this.b;
            if (!e6cVar.e(j)) {
                e6cVar.o(j);
            }
        }
    }
}
