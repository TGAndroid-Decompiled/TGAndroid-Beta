package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class gn4 extends ArrayAdapter {
    public final mn4 a;

    public gn4(mn4 mn4Var, Context context) {
        super(context, 0);
        this.a = mn4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        mn4 mn4Var = this.a;
        ln4 ln4Var = mn4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = mn4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = ln4Var.b;
            if (ln4Var.e.Q.j != null) {
                z = true;
            }
            on4.e(view, menuItem, z);
        } else {
            on4 on4Var = ln4Var.e.Q;
            Context context = ln4Var.d;
            bn4 bn4Var = on4.p;
            view = on4Var.b(context, menuItem, true, false, false);
            int i3 = ln4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
