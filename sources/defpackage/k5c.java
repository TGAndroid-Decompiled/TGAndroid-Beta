package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class k5c extends oc9 {
    public final int a;
    public final long b;
    public final q5c c;

    public k5c(q5c q5cVar, int i, long j) {
        this.c = q5cVar;
        this.a = i;
        this.b = j;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            gl.u1(editText);
            editText.clearFocus();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        q5c q5cVar = this.c;
        q5cVar.o();
        b86 b86Var = (b86) recyclerView.getLayoutManager();
        if (b86Var != null && b86Var.M0() >= q5cVar.s.c.size() - 3) {
            if (q5cVar.i()) {
                q5cVar.j();
                return;
            }
            boolean z = q5cVar.d;
            int i3 = this.a;
            if (z) {
                fg7.s1(i3).F1().g(false);
                return;
            }
            v3c v3cVar = fg7.s1(i3).h4;
            long j = -this.b;
            if (!v3cVar.e(j)) {
                v3cVar.o(j);
            }
        }
    }
}
