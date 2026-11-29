package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class i3c extends na9 {
    public final int a;
    public final long b;
    public final o3c c;

    public i3c(o3c o3cVar, int i, long j) {
        this.c = o3cVar;
        this.a = i;
        this.b = j;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            hm.t1(editText);
            editText.clearFocus();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        o3c o3cVar = this.c;
        o3cVar.o();
        v66 v66Var = (v66) recyclerView.getLayoutManager();
        if (v66Var != null && v66Var.M0() >= o3cVar.s.c.size() - 3) {
            if (o3cVar.i()) {
                o3cVar.j();
                return;
            }
            boolean z = o3cVar.d;
            int i3 = this.a;
            if (z) {
                ye7.t1(i3).G1().g(false);
                return;
            }
            s1c s1cVar = ye7.t1(i3).h4;
            long j = -this.b;
            if (!s1cVar.e(j)) {
                s1cVar.o(j);
            }
        }
    }
}
