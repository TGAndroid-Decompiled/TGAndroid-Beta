package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class tjc extends lo9 {
    public final int a;
    public final long b;
    public final zjc c;

    public tjc(zjc zjcVar, int i, long j) {
        this.c = zjcVar;
        this.a = i;
        this.b = j;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            cn.x1(editText);
            editText.clearFocus();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        zjc zjcVar = this.c;
        zjcVar.o();
        bi6 bi6Var = (bi6) recyclerView.getLayoutManager();
        if (bi6Var != null && bi6Var.M0() >= zjcVar.s.c.size() - 3) {
            if (zjcVar.i()) {
                zjcVar.j();
                return;
            }
            boolean z = zjcVar.d;
            int i3 = this.a;
            if (z) {
                cq7.w1(i3).J1().g(false);
                return;
            }
            gic gicVar = cq7.w1(i3).m4;
            long j = -this.b;
            if (!gicVar.f(j)) {
                gicVar.p(j);
            }
        }
    }
}
