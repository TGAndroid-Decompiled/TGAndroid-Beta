package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class p81 extends h81 {
    public ns2 n;
    public final ArrayList r;
    public po2 s;
    public final u81 w;

    public p81(u81 u81Var) {
        super(u81Var, 1);
        this.w = u81Var;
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
                String path = ((n81) arrayList2.get(i)).d.a.getPath();
                if (((n81) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new ls6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        if (this.s == null) {
            po2 po2Var = new po2(new ColorDrawable(xtb.w0(null, xtb.X9, false)), xtb.R4);
            this.s = po2Var;
            po2Var.x = true;
        }
        yoa yoaVar = (yoa) pd9Var.a;
        a81 a81Var = ((n81) this.e.get(i)).d;
        Object tag = yoaVar.getTag();
        ImageReceiver imageReceiver = yoaVar.c;
        if (a81Var == tag) {
            z = true;
        } else {
            z = false;
        }
        yoaVar.setTag(a81Var);
        int max = (int) Math.max(100.0f, ol.c1().x / ol.p);
        byte b = a81Var.d;
        File file = a81Var.a;
        if (b == 1) {
            imageReceiver.d0(dr5.g("vthumb://0:" + file.getAbsolutePath()), jg4.m(max, max, "_"), this.s, null, null, 0);
            yoaVar.m(ol.j0(a81Var.c, false, false), true);
        } else {
            imageReceiver.d0(dr5.g("thumb://0:" + file.getAbsolutePath()), jg4.m(max, max, "_"), this.s, null, null, 0);
            yoaVar.m(ol.j0(a81Var.c, false, false), false);
        }
        yoaVar.i(this.w.h.j.contains(a81Var), z);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new ns2(viewGroup.getContext(), null);
        }
        o81 o81Var = new o81(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        o81Var.setStyle(1);
        return new pd9(o81Var);
    }
}
