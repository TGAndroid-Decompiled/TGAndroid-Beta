package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class aq4 extends ArrayAdapter {
    public final gq4 a;

    public aq4(gq4 gq4Var, Context context) {
        super(context, 0);
        this.a = gq4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        gq4 gq4Var = this.a;
        fq4 fq4Var = gq4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = gq4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = fq4Var.b;
            if (fq4Var.e.Q.j != null) {
                z = true;
            }
            iq4.e(view, menuItem, z);
        } else {
            iq4 iq4Var = fq4Var.e.Q;
            Context context = fq4Var.d;
            up4 up4Var = iq4.p;
            view = iq4Var.b(context, menuItem, true, false, false);
            int i3 = fq4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
