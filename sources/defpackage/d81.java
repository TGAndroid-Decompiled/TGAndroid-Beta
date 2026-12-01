package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class d81 extends v71 {
    public as2 n;
    public final ArrayList r;
    public co2 s;
    public final i81 w;

    public d81(i81 i81Var) {
        super(i81Var, 1);
        this.w = i81Var;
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
                String path = ((b81) arrayList2.get(i)).d.a.getPath();
                if (((b81) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new rr6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        boolean z;
        if (this.s == null) {
            co2 co2Var = new co2(new ColorDrawable(zsb.w0(null, zsb.X9, false)), zsb.R4);
            this.s = co2Var;
            co2Var.x = true;
        }
        foa foaVar = (foa) vc9Var.a;
        o71 o71Var = ((b81) this.e.get(i)).d;
        Object tag = foaVar.getTag();
        ImageReceiver imageReceiver = foaVar.c;
        if (o71Var == tag) {
            z = true;
        } else {
            z = false;
        }
        foaVar.setTag(o71Var);
        int max = (int) Math.max(100.0f, gl.c1().x / gl.p);
        byte b = o71Var.d;
        File file = o71Var.a;
        if (b == 1) {
            imageReceiver.d0(iq5.g("vthumb://0:" + file.getAbsolutePath()), nf4.n(max, max, "_"), this.s, null, null, 0);
            foaVar.m(gl.j0(o71Var.c, false, false), true);
        } else {
            imageReceiver.d0(iq5.g("thumb://0:" + file.getAbsolutePath()), nf4.n(max, max, "_"), this.s, null, null, 0);
            foaVar.m(gl.j0(o71Var.c, false, false), false);
        }
        foaVar.i(this.w.h.j.contains(o71Var), z);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new as2(viewGroup.getContext(), null);
        }
        c81 c81Var = new c81(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        c81Var.setStyle(1);
        return new vc9(c81Var);
    }
}
