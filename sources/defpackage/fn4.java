package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class fn4 extends ArrayAdapter {
    public final ln4 a;

    public fn4(ln4 ln4Var, Context context) {
        super(context, 0);
        this.a = ln4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        ln4 ln4Var = this.a;
        kn4 kn4Var = ln4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = ln4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = kn4Var.b;
            if (kn4Var.e.Q.j != null) {
                z = true;
            }
            nn4.e(view, menuItem, z);
        } else {
            nn4 nn4Var = kn4Var.e.Q;
            Context context = kn4Var.d;
            an4 an4Var = nn4.p;
            view = nn4Var.b(context, menuItem, true, false, false);
            int i3 = kn4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
