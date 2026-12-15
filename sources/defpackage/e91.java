package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class e91 extends v81 {
    public it2 n;
    public final ArrayList r;
    public lp2 s;
    public final j91 w;

    public e91(j91 j91Var) {
        super(j91Var, 1);
        this.w = j91Var;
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
                String path = ((c91) arrayList2.get(i)).d.a.getPath();
                if (((c91) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new wu6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        if (this.s == null) {
            lp2 lp2Var = new lp2(new ColorDrawable(gyb.v0(null, gyb.R9, false)), gyb.L4);
            this.s = lp2Var;
            lp2Var.x = true;
        }
        wsa wsaVar = (wsa) hh9Var.a;
        o81 o81Var = ((c91) this.e.get(i)).d;
        Object tag = wsaVar.getTag();
        ImageReceiver imageReceiver = wsaVar.c;
        if (o81Var == tag) {
            z = true;
        } else {
            z = false;
        }
        wsaVar.setTag(o81Var);
        int max = (int) Math.max(100.0f, bm.e1().x / bm.p);
        byte b = o81Var.d;
        File file = o81Var.a;
        if (b == 1) {
            imageReceiver.d0(vt5.g("vthumb://0:" + file.getAbsolutePath()), jo4.m(max, max, "_"), this.s, null, null, 0);
            wsaVar.m(bm.j0(o81Var.c, false, false), true);
        } else {
            imageReceiver.d0(vt5.g("thumb://0:" + file.getAbsolutePath()), jo4.m(max, max, "_"), this.s, null, null, 0);
            wsaVar.m(bm.j0(o81Var.c, false, false), false);
        }
        wsaVar.i(this.w.h.j.contains(o81Var), z);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new it2(viewGroup.getContext(), null);
        }
        d91 d91Var = new d91(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        d91Var.setStyle(1);
        return new hh9(d91Var);
    }
}
