package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class fdc extends si9 {
    public final int a;
    public final long b;
    public final ldc c;

    public fdc(ldc ldcVar, int i, long j) {
        this.c = ldcVar;
        this.a = i;
        this.b = j;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            bm.x1(editText);
            editText.clearFocus();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ldc ldcVar = this.c;
        ldcVar.o();
        cc6 cc6Var = (cc6) recyclerView.getLayoutManager();
        if (cc6Var != null && cc6Var.M0() >= ldcVar.s.c.size() - 3) {
            if (ldcVar.i()) {
                ldcVar.j();
                return;
            }
            boolean z = ldcVar.d;
            int i3 = this.a;
            if (z) {
                pk7.u1(i3).H1().g(false);
                return;
            }
            sbc sbcVar = pk7.u1(i3).j4;
            long j = -this.b;
            if (!sbcVar.f(j)) {
                sbcVar.p(j);
            }
        }
    }
}
