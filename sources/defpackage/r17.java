package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class r17 extends lg9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final s17 r;

    public r17(s17 s17Var) {
        this.r = s17Var;
        Context context = s17Var.n;
        this.d = LayoutInflater.from(context);
        this.e = x4f.d(context, 2130968868);
        this.f = x4f.d(context, 2130968877);
        this.h = x4f.d(context, 2130968874);
        this.n = x4f.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        s17 s17Var = this.r;
        arrayList.add(new p17(s17Var.n.getString(2131689641)));
        ArrayList arrayList2 = s17Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new p17((p27) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((p17) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.hh9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r17.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new q17(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            vrb.a();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? hh9Var = new hh9(inflate);
        hh9Var.v = (TextView) inflate.findViewById(2131296568);
        return hh9Var;
    }
}
