package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class qx6 extends xa9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final rx6 r;

    public qx6(rx6 rx6Var) {
        this.r = rx6Var;
        Context context = rx6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = hye.d(context, 2130968868);
        this.f = hye.d(context, 2130968877);
        this.h = hye.d(context, 2130968874);
        this.n = hye.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        rx6 rx6Var = this.r;
        arrayList.add(new ox6(rx6Var.n.getString(2131689641)));
        ArrayList arrayList2 = rx6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new ox6((oy6) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((ox6) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.ub9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx6.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new px6(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            llb.c();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? ub9Var = new ub9(inflate);
        ub9Var.v = (TextView) inflate.findViewById(2131296568);
        return ub9Var;
    }
}
