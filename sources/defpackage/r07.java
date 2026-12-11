package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class r07 extends df9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final s07 r;

    public r07(s07 s07Var) {
        this.r = s07Var;
        Context context = s07Var.n;
        this.d = LayoutInflater.from(context);
        this.e = p2f.d(context, 2130968868);
        this.f = p2f.d(context, 2130968877);
        this.h = p2f.d(context, 2130968874);
        this.n = p2f.d(context, 2130968873);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        s07 s07Var = this.r;
        arrayList.add(new p07(s07Var.n.getString(2131689641)));
        ArrayList arrayList2 = s07Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new p07((p17) obj));
        }
        f();
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final int d(int i) {
        return ((p07) this.c.get(i)).b;
    }

    @Override
    public final void t(defpackage.zf9 r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r07.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new q07(this, layoutInflater.inflate(2131492934, viewGroup, false));
            }
            xpb.b();
            return null;
        }
        View inflate = layoutInflater.inflate(2131492933, viewGroup, false);
        ?? zf9Var = new zf9(inflate);
        zf9Var.v = (TextView) inflate.findViewById(2131296568);
        return zf9Var;
    }
}
