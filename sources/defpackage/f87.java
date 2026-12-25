package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class f87 extends zn9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final g87 r;

    public f87(g87 g87Var) {
        this.r = g87Var;
        Context context = g87Var.n;
        this.d = LayoutInflater.from(context);
        this.e = vgf.d(context, 2130968868);
        this.f = vgf.d(context, 2130968877);
        this.h = vgf.d(context, 2130968874);
        this.n = vgf.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        g87 g87Var = this.r;
        arrayList.add(new d87(g87Var.n.getString(2131689641)));
        ArrayList arrayList2 = g87Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new d87((e97) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((d87) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.vo9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f87.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new e87(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            qac.e();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? vo9Var = new vo9(inflate);
        vo9Var.v = (TextView) inflate.findViewById(2131296568);
        return vo9Var;
    }
}
