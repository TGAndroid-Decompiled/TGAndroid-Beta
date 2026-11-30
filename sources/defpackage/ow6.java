package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class ow6 extends r99 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final pw6 r;

    public ow6(pw6 pw6Var) {
        this.r = pw6Var;
        Context context = pw6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = kwe.d(context, 2130968868);
        this.f = kwe.d(context, 2130968877);
        this.h = kwe.d(context, 2130968874);
        this.n = kwe.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        pw6 pw6Var = this.r;
        arrayList.add(new mw6(pw6Var.n.getString(2131689641)));
        ArrayList arrayList2 = pw6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new mw6((nx6) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((mw6) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.na9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow6.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new nw6(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            wtb.g();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? na9Var = new na9(inflate);
        na9Var.v = (TextView) inflate.findViewById(2131296568);
        return na9Var;
    }
}
