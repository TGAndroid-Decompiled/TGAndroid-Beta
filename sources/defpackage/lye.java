package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class lye extends sh9 {
    public final int a;
    public final long b;
    public final rye c;

    public lye(rye ryeVar, int i, long j) {
        this.c = ryeVar;
        this.a = i;
        this.b = j;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            nm.x1(editText);
            editText.clearFocus();
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        rye ryeVar = this.c;
        ryeVar.o();
        xb6 xb6Var = (xb6) recyclerView.getLayoutManager();
        if (xb6Var != null && xb6Var.M0() >= ryeVar.s.c.size() - 3) {
            if (ryeVar.i()) {
                ryeVar.j();
                return;
            }
            boolean z = ryeVar.d;
            int i3 = this.a;
            if (z) {
                mk7.w1(i3).J1().g(false);
                return;
            }
            wwe wweVar = mk7.w1(i3).m4;
            long j = -this.b;
            if (!wweVar.f(j)) {
                wweVar.p(j);
            }
        }
    }
}
