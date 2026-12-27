package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class h4e extends fp9 {
    public final int a;
    public final long b;
    public final n4e c;

    public h4e(n4e n4eVar, int i, long j) {
        this.c = n4eVar;
        this.a = i;
        this.b = j;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            an.x1(editText);
            editText.clearFocus();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        n4e n4eVar = this.c;
        n4eVar.o();
        xh6 xh6Var = (xh6) recyclerView.getLayoutManager();
        if (xh6Var != null && xh6Var.M0() >= n4eVar.s.c.size() - 3) {
            if (n4eVar.i()) {
                n4eVar.j();
                return;
            }
            boolean z = n4eVar.d;
            int i3 = this.a;
            if (z) {
                kq7.w1(i3).J1().g(false);
                return;
            }
            u2e u2eVar = kq7.w1(i3).m4;
            long j = -this.b;
            if (!u2eVar.f(j)) {
                u2eVar.p(j);
            }
        }
    }
}
