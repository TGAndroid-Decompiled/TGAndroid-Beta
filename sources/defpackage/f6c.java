package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class f6c extends fd9 {
    public final int a;
    public final long b;
    public final l6c c;

    public f6c(l6c l6cVar, int i, long j) {
        this.c = l6cVar;
        this.a = i;
        this.b = j;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            ol.u1(editText);
            editText.clearFocus();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        l6c l6cVar = this.c;
        l6cVar.o();
        v86 v86Var = (v86) recyclerView.getLayoutManager();
        if (v86Var != null && v86Var.M0() >= l6cVar.s.c.size() - 3) {
            if (l6cVar.i()) {
                l6cVar.j();
                return;
            }
            boolean z = l6cVar.d;
            int i3 = this.a;
            if (z) {
                zg7.s1(i3).F1().g(false);
                return;
            }
            q4c q4cVar = zg7.s1(i3).h4;
            long j = -this.b;
            if (!q4cVar.e(j)) {
                q4cVar.o(j);
            }
        }
    }
}
