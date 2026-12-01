package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class do4 extends ArrayAdapter {
    public final jo4 a;

    public do4(jo4 jo4Var, Context context) {
        super(context, 0);
        this.a = jo4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        jo4 jo4Var = this.a;
        io4 io4Var = jo4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = jo4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = io4Var.b;
            if (io4Var.e.Q.j != null) {
                z = true;
            }
            lo4.e(view, menuItem, z);
        } else {
            lo4 lo4Var = io4Var.e.Q;
            Context context = io4Var.d;
            yn4 yn4Var = lo4.p;
            view = lo4Var.b(context, menuItem, true, false, false);
            int i3 = io4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
