package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class n87 extends to9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final o87 r;

    public n87(o87 o87Var) {
        this.r = o87Var;
        Context context = o87Var.n;
        this.d = LayoutInflater.from(context);
        this.e = k1h.d(context, 2130968868);
        this.f = k1h.d(context, 2130968877);
        this.h = k1h.d(context, 2130968874);
        this.n = k1h.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        o87 o87Var = this.r;
        arrayList.add(new l87(o87Var.n.getString(2131689641)));
        ArrayList arrayList2 = o87Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new l87((l97) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((l87) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.pp9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n87.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new m87(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            dld.a();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? pp9Var = new pp9(inflate);
        pp9Var.v = (TextView) inflate.findViewById(2131296568);
        return pp9Var;
    }
}
