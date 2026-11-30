package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class an4 extends ArrayAdapter {
    public final gn4 a;

    public an4(gn4 gn4Var, Context context) {
        super(context, 0);
        this.a = gn4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        gn4 gn4Var = this.a;
        fn4 fn4Var = gn4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = gn4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = fn4Var.b;
            if (fn4Var.e.Q.j != null) {
                z = true;
            }
            in4.e(view, menuItem, z);
        } else {
            in4 in4Var = fn4Var.e.Q;
            Context context = fn4Var.d;
            vm4 vm4Var = in4.p;
            view = in4Var.b(context, menuItem, true, false, false);
            int i3 = fn4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
