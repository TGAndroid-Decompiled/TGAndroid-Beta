package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class b91 extends s81 {
    public xs2 n;
    public final ArrayList r;
    public zo2 s;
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
                arrayList.add(new hu6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        if (this.s == null) {
            zo2 zo2Var = new zo2(new ColorDrawable(nwb.x0(null, nwb.X9, false)), nwb.R4);
            this.s = zo2Var;
            zo2Var.x = true;
        }
        ora oraVar = (ora) ig9Var.a;
        l81 l81Var = ((z81) this.e.get(i)).d;
        Object tag = oraVar.getTag();
        ImageReceiver imageReceiver = oraVar.c;
        if (l81Var == tag) {
            z = true;
        } else {
            z = false;
        }
        oraVar.setTag(l81Var);
        int max = (int) Math.max(100.0f, bm.e1().x / bm.p);
        byte b = l81Var.d;
        File file = l81Var.a;
        if (b == 1) {
            imageReceiver.d0(ws5.g("vthumb://0:" + file.getAbsolutePath()), bh4.m(max, max, "_"), this.s, null, null, 0);
            oraVar.m(bm.j0(l81Var.c, false, false), true);
        } else {
            imageReceiver.d0(ws5.g("thumb://0:" + file.getAbsolutePath()), bh4.m(max, max, "_"), this.s, null, null, 0);
            oraVar.m(bm.j0(l81Var.c, false, false), false);
        }
        oraVar.i(this.w.h.j.contains(l81Var), z);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new xs2(viewGroup.getContext(), null);
        }
        a91 a91Var = new a91(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        a91Var.setStyle(1);
        return new ig9(a91Var);
    }
}
