package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class v91 extends m91 {
    public nu2 n;
    public final ArrayList r;
    public pq2 s;
    public final aa1 w;

    public v91(aa1 aa1Var) {
        super(aa1Var, 1);
        this.w = aa1Var;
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
                String path = ((t91) arrayList2.get(i)).d.a.getPath();
                if (((t91) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new p07(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        if (this.s == null) {
            pq2 pq2Var = new pq2(new ColorDrawable(j6c.v0(null, j6c.R9, false)), j6c.L4);
            this.s = pq2Var;
            pq2Var.x = true;
        }
        p0b p0bVar = (p0b) co9Var.a;
        f91 f91Var = ((t91) this.e.get(i)).d;
        Object tag = p0bVar.getTag();
        ImageReceiver imageReceiver = p0bVar.c;
        if (f91Var == tag) {
            z = true;
        } else {
            z = false;
        }
        p0bVar.setTag(f91Var);
        int max = (int) Math.max(100.0f, cm.e1().x / cm.p);
        byte b = f91Var.d;
        File file = f91Var.a;
        if (b == 1) {
            imageReceiver.c0(qy5.g("vthumb://0:" + file.getAbsolutePath()), nk4.o(max, max, "_"), this.s, null, null, 0);
            p0bVar.m(cm.j0(f91Var.c, false, false), true);
        } else {
            imageReceiver.c0(qy5.g("thumb://0:" + file.getAbsolutePath()), nk4.o(max, max, "_"), this.s, null, null, 0);
            p0bVar.m(cm.j0(f91Var.c, false, false), false);
        }
        p0bVar.j(this.w.h.j.contains(f91Var), z);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new nu2(viewGroup.getContext(), null);
        }
        u91 u91Var = new u91(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        u91Var.setStyle(1);
        return new co9(u91Var);
    }
}
