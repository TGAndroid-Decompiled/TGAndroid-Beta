package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class pa1 extends ha1 {
    public iv2 n;
    public final ArrayList r;
    public kr2 s;
    public final ua1 w;

    public pa1(ua1 ua1Var) {
        super(ua1Var, 1);
        this.w = ua1Var;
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
                String path = ((na1) arrayList2.get(i)).d.a.getPath();
                if (((na1) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new t17(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        if (this.s == null) {
            kr2 kr2Var = new kr2(new ColorDrawable(ord.v0(null, ord.R9, false)), ord.L4);
            this.s = kr2Var;
            kr2Var.x = true;
        }
        v1b v1bVar = (v1b) pp9Var.a;
        aa1 aa1Var = ((na1) this.e.get(i)).d;
        Object tag = v1bVar.getTag();
        ImageReceiver imageReceiver = v1bVar.c;
        if (aa1Var == tag) {
            z = true;
        } else {
            z = false;
        }
        v1bVar.setTag(aa1Var);
        int max = (int) Math.max(100.0f, an.f1().x / an.p);
        byte b = aa1Var.d;
        File file = aa1Var.a;
        if (b == 1) {
            imageReceiver.c0(oz5.g("vthumb://0:" + file.getAbsolutePath()), kl4.o(max, max, "_"), this.s, null, null, 0);
            v1bVar.m(an.j0(aa1Var.c, false, false), true);
        } else {
            imageReceiver.c0(oz5.g("thumb://0:" + file.getAbsolutePath()), kl4.o(max, max, "_"), this.s, null, null, 0);
            v1bVar.m(an.j0(aa1Var.c, false, false), false);
        }
        v1bVar.j(this.w.h.j.contains(aa1Var), z);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new iv2(viewGroup.getContext(), (krd) null);
        }
        oa1 oa1Var = new oa1(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        oa1Var.setStyle(1);
        return new pp9(oa1Var);
    }
}
