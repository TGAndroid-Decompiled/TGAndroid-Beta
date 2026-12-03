package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class e6c extends ed9 {
    public final int a;
    public final long b;
    public final k6c c;

    public e6c(k6c k6cVar, int i, long j) {
        this.c = k6cVar;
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
        k6c k6cVar = this.c;
        k6cVar.o();
        u86 u86Var = (u86) recyclerView.getLayoutManager();
        if (u86Var != null && u86Var.M0() >= k6cVar.s.c.size() - 3) {
            if (k6cVar.i()) {
                k6cVar.j();
                return;
            }
            boolean z = k6cVar.d;
            int i3 = this.a;
            if (z) {
                yg7.s1(i3).F1().g(false);
                return;
            }
            p4c p4cVar = yg7.s1(i3).h4;
            long j = -this.b;
            if (!p4cVar.e(j)) {
                p4cVar.o(j);
            }
        }
    }
}
