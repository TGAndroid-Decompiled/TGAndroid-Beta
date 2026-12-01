package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class oy6 extends bc9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final py6 r;

    public oy6(py6 py6Var) {
        this.r = py6Var;
        Context context = py6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = kze.d(context, 2130968868);
        this.f = kze.d(context, 2130968877);
        this.h = kze.d(context, 2130968874);
        this.n = kze.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        py6 py6Var = this.r;
        arrayList.add(new my6(py6Var.n.getString(2131689641)));
        ArrayList arrayList2 = py6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new my6((nz6) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((my6) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.yc9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy6.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new ny6(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            qmb.c();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? yc9Var = new yc9(inflate);
        yc9Var.v = (TextView) inflate.findViewById(2131296568);
        return yc9Var;
    }
}
