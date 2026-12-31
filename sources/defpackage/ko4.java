package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class ko4 extends ArrayAdapter {
    public final qo4 a;

    public ko4(qo4 qo4Var, Context context) {
        super(context, 0);
        this.a = qo4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        qo4 qo4Var = this.a;
        po4 po4Var = qo4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = qo4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = po4Var.b;
            if (po4Var.e.Q.j != null) {
                z = true;
            }
            so4.e(view, menuItem, z);
        } else {
            so4 so4Var = po4Var.e.Q;
            Context context = po4Var.d;
            eo4 eo4Var = so4.p;
            view = so4Var.b(context, menuItem, true, false, false);
            int i3 = po4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
