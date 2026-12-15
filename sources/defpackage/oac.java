package defpackage;

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
public final class oac extends vg9 {
    public final int a;
    public final long b;
    public final uac c;

    public oac(uac uacVar, int i, long j) {
        this.c = uacVar;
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
        uac uacVar = this.c;
        uacVar.o();
        ob6 ob6Var = (ob6) recyclerView.getLayoutManager();
        if (ob6Var != null && ob6Var.M0() >= uacVar.s.c.size() - 3) {
            if (uacVar.i()) {
                uacVar.j();
                return;
            }
            boolean z = uacVar.d;
            int i3 = this.a;
            if (z) {
                mj7.s1(i3).F1().g(false);
                return;
            }
            b9c b9cVar = mj7.s1(i3).j4;
            long j = -this.b;
            if (!b9cVar.e(j)) {
                b9cVar.o(j);
            }
        }
    }
}
