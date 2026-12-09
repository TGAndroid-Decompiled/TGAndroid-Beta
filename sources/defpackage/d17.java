package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class d17 extends mf9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final e17 r;

    public d17(e17 e17Var) {
        this.r = e17Var;
        Context context = e17Var.n;
        this.d = LayoutInflater.from(context);
        this.e = y2f.d(context, 2130968868);
        this.f = y2f.d(context, 2130968877);
        this.h = y2f.d(context, 2130968874);
        this.n = y2f.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        e17 e17Var = this.r;
        arrayList.add(new b17(e17Var.n.getString(2131689641)));
        ArrayList arrayList2 = e17Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new b17((b27) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((b17) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.ig9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d17.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new c17(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            bqb.b();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? ig9Var = new ig9(inflate);
        ig9Var.v = (TextView) inflate.findViewById(2131296568);
        return ig9Var;
    }
}
