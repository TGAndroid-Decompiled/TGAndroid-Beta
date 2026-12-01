package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class ny6 extends yb9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final oy6 r;

    public ny6(oy6 oy6Var) {
        this.r = oy6Var;
        Context context = oy6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = hze.d(context, 2130968868);
        this.f = hze.d(context, 2130968877);
        this.h = hze.d(context, 2130968874);
        this.n = hze.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        oy6 oy6Var = this.r;
        arrayList.add(new ly6(oy6Var.n.getString(2131689641)));
        ArrayList arrayList2 = oy6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new ly6((mz6) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((ly6) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.vc9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ny6.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new my6(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            nmb.c();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? vc9Var = new vc9(inflate);
        vc9Var.v = (TextView) inflate.findViewById(2131296568);
        return vc9Var;
    }
}
