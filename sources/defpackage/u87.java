package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class u87 extends zo9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final v87 r;

    public u87(v87 v87Var) {
        this.r = v87Var;
        Context context = v87Var.n;
        this.d = LayoutInflater.from(context);
        this.e = aif.d(context, 2130968868);
        this.f = aif.d(context, 2130968877);
        this.h = aif.d(context, 2130968874);
        this.n = aif.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        v87 v87Var = this.r;
        arrayList.add(new s87(v87Var.n.getString(2131689641)));
        ArrayList arrayList2 = v87Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new s87((t97) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((s87) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.vp9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u87.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new t87(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            w5c.e();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? vp9Var = new vp9(inflate);
        vp9Var.v = (TextView) inflate.findViewById(2131296568);
        return vp9Var;
    }
}
