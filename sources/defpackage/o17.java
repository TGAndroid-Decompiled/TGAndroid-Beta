package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class o17 extends ig9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final p17 r;

    public o17(p17 p17Var) {
        this.r = p17Var;
        Context context = p17Var.n;
        this.d = LayoutInflater.from(context);
        this.e = t4f.d(context, 2130968868);
        this.f = t4f.d(context, 2130968877);
        this.h = t4f.d(context, 2130968874);
        this.n = t4f.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        p17 p17Var = this.r;
        arrayList.add(new m17(p17Var.n.getString(2131689641)));
        ArrayList arrayList2 = p17Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new m17((m27) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((m17) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.eh9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o17.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new n17(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            prb.a();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? eh9Var = new eh9(inflate);
        eh9Var.v = (TextView) inflate.findViewById(2131296568);
        return eh9Var;
    }
}
