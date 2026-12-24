package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class b91 extends s81 {
    public gt2 n;
    public final ArrayList r;
    public jp2 s;
    public final g91 w;

    public b91(g91 g91Var) {
        super(g91Var, 1);
        this.w = g91Var;
        this.r = new ArrayList();
    }

    @Override
    public final void F() {
        boolean z;
        super.F();
        ArrayList arrayList = this.r;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i < arrayList2.size()) {
                String path = ((z81) arrayList2.get(i)).d.a.getPath();
                if (((z81) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new xv6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        if (this.s == null) {
            jp2 jp2Var = new jp2(new ColorDrawable(p0c.v0(null, p0c.R9, false)), p0c.L4);
            this.s = jp2Var;
            jp2Var.x = true;
        }
        nua nuaVar = (nua) cj9Var.a;
        l81 l81Var = ((z81) this.e.get(i)).d;
        Object tag = nuaVar.getTag();
        ImageReceiver imageReceiver = nuaVar.c;
        if (l81Var == tag) {
            z = true;
        } else {
            z = false;
        }
        nuaVar.setTag(l81Var);
        int max = (int) Math.max(100.0f, bm.f1().x / bm.p);
        byte b = l81Var.d;
        File file = l81Var.a;
        if (b == 1) {
            imageReceiver.b0(gu5.g("vthumb://0:" + file.getAbsolutePath()), ho4.m(max, max, "_"), this.s, null, null, 0);
            nuaVar.m(bm.j0(l81Var.c, false, false), true);
        } else {
            imageReceiver.b0(gu5.g("thumb://0:" + file.getAbsolutePath()), ho4.m(max, max, "_"), this.s, null, null, 0);
            nuaVar.m(bm.j0(l81Var.c, false, false), false);
        }
        nuaVar.j(this.w.h.j.contains(l81Var), z);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new gt2(viewGroup.getContext(), (k0c) null);
        }
        a91 a91Var = new a91(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        a91Var.setStyle(1);
        return new cj9(a91Var);
    }
}
