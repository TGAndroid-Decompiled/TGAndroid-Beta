package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class co4 extends ArrayAdapter {
    public final io4 a;

    public co4(io4 io4Var, Context context) {
        super(context, 0);
        this.a = io4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        io4 io4Var = this.a;
        ho4 ho4Var = io4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = io4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = ho4Var.b;
            if (ho4Var.e.Q.j != null) {
                z = true;
            }
            ko4.e(view, menuItem, z);
        } else {
            ko4 ko4Var = ho4Var.e.Q;
            Context context = ho4Var.d;
            xn4 xn4Var = ko4.p;
            view = ko4Var.b(context, menuItem, true, false, false);
            int i3 = ho4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
