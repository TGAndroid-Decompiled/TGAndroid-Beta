package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class gz6 extends rc9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final hz6 r;

    public gz6(hz6 hz6Var) {
        this.r = hz6Var;
        Context context = hz6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = i0f.d(context, 2130968868);
        this.f = i0f.d(context, 2130968877);
        this.h = i0f.d(context, 2130968874);
        this.n = i0f.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        hz6 hz6Var = this.r;
        arrayList.add(new ez6(hz6Var.n.getString(2131689641)));
        ArrayList arrayList2 = hz6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new ez6((f07) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((ez6) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.od9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gz6.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new fz6(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            jnb.c();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? od9Var = new od9(inflate);
        od9Var.v = (TextView) inflate.findViewById(2131296568);
        return od9Var;
    }
}
