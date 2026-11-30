package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class s71 extends k71 {
    public hr2 n;
    public final ArrayList r;
    public jn2 s;
    public final x71 w;

    public s71(x71 x71Var) {
        super(x71Var, 1);
        this.w = x71Var;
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
                String path = ((q71) arrayList2.get(i)).d.a.getPath();
                if (((q71) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new uq6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        if (this.s == null) {
            jn2 jn2Var = new jn2(new ColorDrawable(xrb.w0(null, xrb.X9, false)), xrb.R4);
            this.s = jn2Var;
            jn2Var.x = true;
        }
        cna cnaVar = (cna) ub9Var.a;
        d71 d71Var = ((q71) this.e.get(i)).d;
        Object tag = cnaVar.getTag();
        ImageReceiver imageReceiver = cnaVar.c;
        if (d71Var == tag) {
            z = true;
        } else {
            z = false;
        }
        cnaVar.setTag(d71Var);
        int max = (int) Math.max(100.0f, hl.c1().x / hl.p);
        byte b = d71Var.d;
        File file = d71Var.a;
        if (b == 1) {
            imageReceiver.d0(mp5.g("vthumb://0:" + file.getAbsolutePath()), se4.n(max, max, "_"), this.s, null, null, 0);
            cnaVar.m(hl.j0(d71Var.c, false, false), true);
        } else {
            imageReceiver.d0(mp5.g("thumb://0:" + file.getAbsolutePath()), se4.n(max, max, "_"), this.s, null, null, 0);
            cnaVar.m(hl.j0(d71Var.c, false, false), false);
        }
        cnaVar.i(this.w.h.j.contains(d71Var), z);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new hr2(viewGroup.getContext(), null);
        }
        r71 r71Var = new r71(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        r71Var.setStyle(1);
        return new ub9(r71Var);
    }
}
