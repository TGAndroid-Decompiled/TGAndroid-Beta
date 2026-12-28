package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class k91 extends c91 {
    public ts2 n;
    public final ArrayList r;
    public vo2 s;
    public final p91 w;

    public k91(p91 p91Var) {
        super(p91Var, 1);
        this.w = p91Var;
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
                String path = ((i91) arrayList2.get(i)).d.a.getPath();
                if (((i91) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new uu6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        if (this.s == null) {
            vo2 vo2Var = new vo2(new ColorDrawable(aje.v0(null, aje.R9, false)), aje.L4);
            this.s = vo2Var;
            vo2Var.x = true;
        }
        xqa xqaVar = (xqa) kg9Var.a;
        v81 v81Var = ((i91) this.e.get(i)).d;
        Object tag = xqaVar.getTag();
        ImageReceiver imageReceiver = xqaVar.c;
        if (v81Var == tag) {
            z = true;
        } else {
            z = false;
        }
        xqaVar.setTag(v81Var);
        int max = (int) Math.max(100.0f, nm.f1().x / nm.p);
        byte b = v81Var.d;
        File file = v81Var.a;
        if (b == 1) {
            imageReceiver.b0(yt5.g("vthumb://0:" + file.getAbsolutePath()), rh4.o(max, max, "_"), this.s, null, null, 0);
            xqaVar.m(nm.j0(v81Var.c, false, false), true);
        } else {
            imageReceiver.b0(yt5.g("thumb://0:" + file.getAbsolutePath()), rh4.o(max, max, "_"), this.s, null, null, 0);
            xqaVar.m(nm.j0(v81Var.c, false, false), false);
        }
        xqaVar.j(this.w.h.j.contains(v81Var), z);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new ts2(viewGroup.getContext(), (wie) null);
        }
        j91 j91Var = new j91(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        j91Var.setStyle(1);
        return new kg9(j91Var);
    }
}
