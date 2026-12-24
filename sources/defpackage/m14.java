package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class m14 extends j76 {
    public boolean e;
    public final o14 f;

    public m14(o14 o14Var) {
        this.f = o14Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, vp9 vp9Var) {
        super.a(recyclerView, vp9Var);
        vp9Var.a.setPressed(false);
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2) {
        boolean z;
        boolean z2 = false;
        if (vp9Var.f != vp9Var2.f) {
            return false;
        }
        int b = vp9Var.b();
        int b2 = vp9Var2.b();
        o14 o14Var = this.f;
        l14 l14Var = o14Var.a;
        o14 o14Var2 = l14Var.f;
        int i = o14Var2.n;
        ArrayList arrayList = o14Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = o14Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, (Long) arrayList.get(i2));
            l14Var.j(b, b2);
            mp5 mp5Var = (mp5) vp9Var.a;
            if (b2 != o14Var.r - 1) {
                z = true;
            } else {
                z = false;
            }
            mp5Var.setDrawDivider(z);
            mp5 mp5Var2 = (mp5) vp9Var2.a;
            if (b != o14Var.r - 1) {
                z2 = true;
            }
            mp5Var2.setDrawDivider(z2);
            this.e = true;
        }
        return true;
    }

    @Override
    public final void q(vp9 vp9Var, int i) {
        o14 o14Var = this.f;
        if (i != 0) {
            o14Var.b.P0(false);
            vp9Var.a.setPressed(true);
        } else if (this.e) {
            n14 n14Var = o14Var.f;
            if (n14Var != null) {
                n14Var.a();
            }
            this.e = false;
        }
    }
}
