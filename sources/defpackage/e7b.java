package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLMethod;
public final class e7b extends by5 {
    public int f;
    public final l7b g;

    public e7b(l7b l7bVar) {
        this.g = l7bVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2) {
        int i = rc9Var.f;
        if (i != 3 && i == rc9Var2.f) {
            l7b l7bVar = this.g;
            if (l7bVar.L1 == null) {
                return false;
            }
            int b = rc9Var.b();
            int b2 = rc9Var2.b();
            l7bVar.L1.documents.add(b2, l7bVar.L1.documents.remove(b));
            l7bVar.m1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(rc9 rc9Var, int i) {
        l7b l7bVar = this.g;
        if (i == 0 && l7bVar.o1 != null && this.f > 0) {
            ?? tLMethod = new TLMethod();
            tLMethod.position = this.f;
            tLMethod.sticker = cw6.d0(l7bVar.o1, "").document;
            this.f = -1;
            l7bVar.o1 = null;
        } else if (i == 2) {
            l7bVar.o1 = ((p5b) rc9Var.a).getSticker();
        }
    }

    @Override
    public final void r(rc9 rc9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2, int i, int i2, int i3) {
    }
}
