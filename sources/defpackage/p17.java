package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class p17 extends jg9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final q17 r;

    public p17(q17 q17Var) {
        this.r = q17Var;
        Context context = q17Var.n;
        this.d = LayoutInflater.from(context);
        this.e = v4f.d(context, 2130968868);
        this.f = v4f.d(context, 2130968877);
        this.h = v4f.d(context, 2130968874);
        this.n = v4f.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        q17 q17Var = this.r;
        arrayList.add(new n17(q17Var.n.getString(2131689641)));
        ArrayList arrayList2 = q17Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new n17((n27) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((n17) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.fh9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p17.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new o17(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            trb.a();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? fh9Var = new fh9(inflate);
        fh9Var.v = (TextView) inflate.findViewById(2131296568);
        return fh9Var;
    }
}
