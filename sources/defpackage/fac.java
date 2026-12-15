package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class fac extends rg9 {
    public final int a;
    public final long b;
    public final lac c;

    public fac(lac lacVar, int i, long j) {
        this.c = lacVar;
        this.a = i;
        this.b = j;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            bm.w1(editText);
            editText.clearFocus();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        lac lacVar = this.c;
        lacVar.o();
        lb6 lb6Var = (lb6) recyclerView.getLayoutManager();
        if (lb6Var != null && lb6Var.M0() >= lacVar.s.c.size() - 3) {
            if (lacVar.i()) {
                lacVar.j();
                return;
            }
            boolean z = lacVar.d;
            int i3 = this.a;
            if (z) {
                ij7.s1(i3).F1().g(false);
                return;
            }
            s8c s8cVar = ij7.s1(i3).j4;
            long j = -this.b;
            if (!s8cVar.e(j)) {
                s8cVar.o(j);
            }
        }
    }
}
