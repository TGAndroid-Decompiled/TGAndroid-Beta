package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class q81 extends i81 {
    public os2 n;
    public final ArrayList r;
    public qo2 s;
    public final v81 w;

    public q81(v81 v81Var) {
        super(v81Var, 1);
        this.w = v81Var;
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
                String path = ((o81) arrayList2.get(i)).d.a.getPath();
                if (((o81) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new ms6(0, path, 0, z, 0, 0));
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
            qo2 qo2Var = new qo2(new ColorDrawable(wtb.w0(null, wtb.X9, false)), wtb.R4);
            this.s = qo2Var;
            qo2Var.x = true;
        }
        yoa yoaVar = (yoa) pd9Var.a;
        b81 b81Var = ((o81) this.e.get(i)).d;
        Object tag = yoaVar.getTag();
        ImageReceiver imageReceiver = yoaVar.c;
        if (b81Var == tag) {
            z = true;
        } else {
            z = false;
        }
        yoaVar.setTag(b81Var);
        int max = (int) Math.max(100.0f, pl.d1().x / pl.p);
        byte b = b81Var.d;
        File file = b81Var.a;
        if (b == 1) {
            imageReceiver.d0(er5.g("vthumb://0:" + file.getAbsolutePath()), en4.m(max, max, "_"), this.s, null, null, 0);
            yoaVar.m(pl.j0(b81Var.c, false, false), true);
        } else {
            imageReceiver.d0(er5.g("thumb://0:" + file.getAbsolutePath()), en4.m(max, max, "_"), this.s, null, null, 0);
            yoaVar.m(pl.j0(b81Var.c, false, false), false);
        }
        yoaVar.i(this.w.h.j.contains(b81Var), z);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new os2(viewGroup.getContext(), null);
        }
        p81 p81Var = new p81(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        p81Var.setStyle(1);
        return new pd9(p81Var);
    }
}
