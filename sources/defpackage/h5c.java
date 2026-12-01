package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class h5c extends lc9 {
    public final int a;
    public final long b;
    public final n5c c;

    public h5c(n5c n5cVar, int i, long j) {
        this.c = n5cVar;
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
        n5c n5cVar = this.c;
        n5cVar.o();
        a86 a86Var = (a86) recyclerView.getLayoutManager();
        if (a86Var != null && a86Var.M0() >= n5cVar.s.c.size() - 3) {
            if (n5cVar.i()) {
                n5cVar.j();
                return;
            }
            boolean z = n5cVar.d;
            int i3 = this.a;
            if (z) {
                fg7.s1(i3).F1().g(false);
                return;
            }
            s3c s3cVar = fg7.s1(i3).h4;
            long j = -this.b;
            if (!s3cVar.e(j)) {
                s3cVar.o(j);
            }
        }
    }
}
