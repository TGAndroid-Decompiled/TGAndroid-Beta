package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class j77 extends gn9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final k77 r;

    public j77(k77 k77Var) {
        this.r = k77Var;
        Context context = k77Var.n;
        this.d = LayoutInflater.from(context);
        this.e = nff.d(context, 2130968868);
        this.f = nff.d(context, 2130968877);
        this.h = nff.d(context, 2130968874);
        this.n = nff.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        k77 k77Var = this.r;
        arrayList.add(new h77(k77Var.n.getString(2131689641)));
        ArrayList arrayList2 = k77Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new h77((h87) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((h77) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.co9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j77.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new i77(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            wzb.a();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? co9Var = new co9(inflate);
        co9Var.v = (TextView) inflate.findViewById(2131296568);
        return co9Var;
    }
}
