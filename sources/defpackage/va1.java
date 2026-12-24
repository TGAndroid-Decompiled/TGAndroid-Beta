package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class va1 extends na1 {
    public qv2 n;
    public final ArrayList r;
    public sr2 s;
    public final ab1 w;

    public va1(ab1 ab1Var) {
        super(ab1Var, 1);
        this.w = ab1Var;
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
                String path = ((ta1) arrayList2.get(i)).d.a.getPath();
                if (((ta1) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new a27(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        if (this.s == null) {
            sr2 sr2Var = new sr2(new ColorDrawable(l8c.v0(null, l8c.R9, false)), l8c.L4);
            this.s = sr2Var;
            sr2Var.x = true;
        }
        d2b d2bVar = (d2b) vp9Var.a;
        ga1 ga1Var = ((ta1) this.e.get(i)).d;
        Object tag = d2bVar.getTag();
        ImageReceiver imageReceiver = d2bVar.c;
        if (ga1Var == tag) {
            z = true;
        } else {
            z = false;
        }
        d2bVar.setTag(ga1Var);
        int max = (int) Math.max(100.0f, cn.f1().x / cn.p);
        byte b = ga1Var.d;
        File file = ga1Var.a;
        if (b == 1) {
            imageReceiver.c0(xz5.g("vthumb://0:" + file.getAbsolutePath()), rl4.o(max, max, "_"), this.s, null, null, 0);
            d2bVar.m(cn.j0(ga1Var.c, false, false), true);
        } else {
            imageReceiver.c0(xz5.g("thumb://0:" + file.getAbsolutePath()), rl4.o(max, max, "_"), this.s, null, null, 0);
            d2bVar.m(cn.j0(ga1Var.c, false, false), false);
        }
        d2bVar.j(this.w.h.j.contains(ga1Var), z);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new qv2(viewGroup.getContext(), (h8c) null);
        }
        ua1 ua1Var = new ua1(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        ua1Var.setStyle(1);
        return new vp9(ua1Var);
    }
}
