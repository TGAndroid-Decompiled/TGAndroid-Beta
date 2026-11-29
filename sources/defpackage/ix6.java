package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class ix6 extends aa9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final jx6 r;

    public ix6(jx6 jx6Var) {
        this.r = jx6Var;
        Context context = jx6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = xwe.d(context, 2130968868);
        this.f = xwe.d(context, 2130968877);
        this.h = xwe.d(context, 2130968874);
        this.n = xwe.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        jx6 jx6Var = this.r;
        arrayList.add(new gx6(jx6Var.n.getString(2131689641)));
        ArrayList arrayList2 = jx6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new gx6((gy6) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((gx6) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.xa9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ix6.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new hx6(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            okb.c();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? xa9Var = new xa9(inflate);
        xa9Var.v = (TextView) inflate.findViewById(2131296568);
        return xa9Var;
    }
}
