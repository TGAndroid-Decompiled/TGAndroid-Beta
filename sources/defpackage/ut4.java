package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class ut4 extends ArrayAdapter {
    public final au4 a;

    public ut4(au4 au4Var, Context context) {
        super(context, 0);
        this.a = au4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        au4 au4Var = this.a;
        zt4 zt4Var = au4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = au4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = zt4Var.b;
            if (zt4Var.e.Q.j != null) {
                z = true;
            }
            cu4.e(view, menuItem, z);
        } else {
            cu4 cu4Var = zt4Var.e.Q;
            Context context = zt4Var.d;
            ot4 ot4Var = cu4.p;
            view = cu4Var.b(context, menuItem, true, false, false);
            int i3 = zt4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
