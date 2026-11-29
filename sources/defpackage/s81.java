package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class s81 extends j81 {
    public je4 n;
    public final ArrayList r;
    public go2 s;
    public final x81 w;

    public s81(x81 x81Var) {
        super(x81Var, 1);
        this.w = x81Var;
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
                String path = ((q81) arrayList2.get(i)).d.a.getPath();
                if (((q81) arrayList2.get(i)).d.d == 1) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(new lq6(0, path, 0, z, 0, 0));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        if (this.s == null) {
            go2 go2Var = new go2(new ColorDrawable(brb.w0(null, brb.X9, false)), brb.R4);
            this.s = go2Var;
            go2Var.x = true;
        }
        dma dmaVar = (dma) xa9Var.a;
        c81 c81Var = ((q81) this.e.get(i)).d;
        Object tag = dmaVar.getTag();
        ImageReceiver imageReceiver = dmaVar.c;
        if (c81Var == tag) {
            z = true;
        } else {
            z = false;
        }
        dmaVar.setTag(c81Var);
        int max = (int) Math.max(100.0f, hm.b1().x / hm.p);
        byte b = c81Var.d;
        File file = c81Var.a;
        if (b == 1) {
            imageReceiver.d0(ep5.g("vthumb://0:" + file.getAbsolutePath()), te4.m(max, max, "_"), this.s, null, null, 0);
            dmaVar.m(hm.i0(c81Var.c, false, false), true);
        } else {
            imageReceiver.d0(ep5.g("thumb://0:" + file.getAbsolutePath()), te4.m(max, max, "_"), this.s, null, null, 0);
            dmaVar.m(hm.i0(c81Var.c, false, false), false);
        }
        dmaVar.i(this.w.h.j.contains(c81Var), z);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = new je4(viewGroup.getContext(), null);
        }
        r81 r81Var = new r81(this, viewGroup.getContext(), this.n, this.w.e.getCurrentAccount());
        r81Var.setStyle(1);
        return new xa9(r81Var);
    }
}
