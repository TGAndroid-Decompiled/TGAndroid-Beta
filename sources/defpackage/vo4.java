package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class vo4 extends ArrayAdapter {
    public final bp4 a;

    public vo4(bp4 bp4Var, Context context) {
        super(context, 0);
        this.a = bp4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        bp4 bp4Var = this.a;
        ap4 ap4Var = bp4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = bp4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = ap4Var.b;
            if (ap4Var.e.Q.j != null) {
                z = true;
            }
            dp4.e(view, menuItem, z);
        } else {
            dp4 dp4Var = ap4Var.e.Q;
            Context context = ap4Var.d;
            qo4 qo4Var = dp4.p;
            view = dp4Var.b(context, menuItem, true, false, false);
            int i3 = ap4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
