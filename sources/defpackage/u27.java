package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class u27 extends gi9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final v27 r;

    public u27(v27 v27Var) {
        this.r = v27Var;
        Context context = v27Var.n;
        this.d = LayoutInflater.from(context);
        this.e = d8f.d(context, 2130968868);
        this.f = d8f.d(context, 2130968877);
        this.h = d8f.d(context, 2130968874);
        this.n = d8f.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        v27 v27Var = this.r;
        arrayList.add(new s27(v27Var.n.getString(2131689641)));
        ArrayList arrayList2 = v27Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new s27((s37) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((s27) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.cj9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u27.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new t27(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            cub.a();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? cj9Var = new cj9(inflate);
        cj9Var.v = (TextView) inflate.findViewById(2131296568);
        return cj9Var;
    }
}
