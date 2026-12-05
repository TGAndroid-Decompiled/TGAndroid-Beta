package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class sz6 extends yd9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final tz6 r;

    public sz6(tz6 tz6Var) {
        this.r = tz6Var;
        Context context = tz6Var.n;
        this.d = LayoutInflater.from(context);
        this.e = z1f.d(context, 2130968868);
        this.f = z1f.d(context, 2130968877);
        this.h = z1f.d(context, 2130968874);
        this.n = z1f.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        tz6 tz6Var = this.r;
        arrayList.add(new qz6(tz6Var.n.getString(2131689641)));
        ArrayList arrayList2 = tz6Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new qz6((r07) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((qz6) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.ue9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz6.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new rz6(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            xob.b();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? ue9Var = new ue9(inflate);
        ue9Var.v = (TextView) inflate.findViewById(2131296568);
        return ue9Var;
    }
}
