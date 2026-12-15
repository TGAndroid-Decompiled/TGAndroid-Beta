package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class l17 extends fg9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final m17 r;

    public l17(m17 m17Var) {
        this.r = m17Var;
        Context context = m17Var.n;
        this.d = LayoutInflater.from(context);
        this.e = j4f.d(context, 2130968868);
        this.f = j4f.d(context, 2130968877);
        this.h = j4f.d(context, 2130968874);
        this.n = j4f.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        m17 m17Var = this.r;
        arrayList.add(new j17(m17Var.n.getString(2131689641)));
        ArrayList arrayList2 = m17Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new j17((j27) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((j17) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.bh9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l17.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new k17(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            irb.a();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? bh9Var = new bh9(inflate);
        bh9Var.v = (TextView) inflate.findViewById(2131296568);
        return bh9Var;
    }
}
