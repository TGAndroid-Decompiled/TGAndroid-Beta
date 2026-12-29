package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLMethod;
public final class feb extends m16 {
    public int f;
    public final meb g;

    public feb(meb mebVar) {
        this.g = mebVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ci9 ci9Var, ci9 ci9Var2) {
        int i = ci9Var.f;
        if (i != 3 && i == ci9Var2.f) {
            meb mebVar = this.g;
            if (mebVar.L1 == null) {
                return false;
            }
            int b = ci9Var.b();
            int b2 = ci9Var2.b();
            mebVar.L1.documents.add(b2, mebVar.L1.documents.remove(b));
            mebVar.m1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(ci9 ci9Var, int i) {
        meb mebVar = this.g;
        if (i == 0 && mebVar.o1 != null && this.f > 0) {
            ?? tLMethod = new TLMethod();
            tLMethod.position = this.f;
            tLMethod.sticker = zz6.d0(mebVar.o1, "").document;
            this.f = -1;
            mebVar.o1 = null;
        } else if (i == 2) {
            mebVar.o1 = ((qcb) ci9Var.a).getSticker();
        }
    }

    @Override
    public final void r(ci9 ci9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, ci9 ci9Var, ci9 ci9Var2, int i, int i2, int i3) {
    }
}
