package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class lp4 extends ArrayAdapter {
    public final rp4 a;

    public lp4(rp4 rp4Var, Context context) {
        super(context, 0);
        this.a = rp4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        rp4 rp4Var = this.a;
        qp4 qp4Var = rp4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = rp4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = qp4Var.b;
            if (qp4Var.e.Q.j != null) {
                z = true;
            }
            tp4.e(view, menuItem, z);
        } else {
            tp4 tp4Var = qp4Var.e.Q;
            Context context = qp4Var.d;
            fp4 fp4Var = tp4.p;
            view = tp4Var.b(context, menuItem, true, false, false);
            int i3 = qp4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
