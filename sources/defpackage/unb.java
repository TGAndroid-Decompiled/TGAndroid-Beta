package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLMethod;
public final class unb extends d76 {
    public int f;
    public final bob g;

    public unb(bob bobVar) {
        this.g = bobVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2) {
        int i = pp9Var.f;
        if (i != 3 && i == pp9Var2.f) {
            bob bobVar = this.g;
            if (bobVar.L1 == null) {
                return false;
            }
            int b = pp9Var.b();
            int b2 = pp9Var2.b();
            bobVar.L1.documents.add(b2, bobVar.L1.documents.remove(b));
            bobVar.m1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(pp9 pp9Var, int i) {
        bob bobVar = this.g;
        if (i == 0 && bobVar.o1 != null && this.f > 0) {
            ?? tLMethod = new TLMethod();
            tLMethod.position = this.f;
            tLMethod.sticker = q57.d0(bobVar.o1, "").document;
            this.f = -1;
            bobVar.o1 = null;
        } else if (i == 2) {
            bobVar.o1 = ((fmb) pp9Var.a).getSticker();
        }
    }

    @Override
    public final void r(pp9 pp9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, pp9 pp9Var, pp9 pp9Var2, int i, int i2, int i3) {
    }
}
