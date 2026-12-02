package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class hz6 extends sc9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final iz6 r;

    public hz6(iz6 iz6Var) {
        this.r = iz6Var;
        Context context = iz6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = j0f.d(context, 2130968868);
        this.f = j0f.d(context, 2130968877);
        this.h = j0f.d(context, 2130968874);
        this.n = j0f.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        iz6 iz6Var = this.r;
        arrayList.add(new fz6(iz6Var.n.getString(2131689641)));
        ArrayList arrayList2 = iz6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new fz6((g07) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((fz6) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.pd9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz6.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new gz6(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            knb.c();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? pd9Var = new pd9(inflate);
        pd9Var.v = (TextView) inflate.findViewById(2131296568);
        return pd9Var;
    }
}
