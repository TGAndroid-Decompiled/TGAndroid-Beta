package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class np4 extends ArrayAdapter {
    public final tp4 a;

    public np4(tp4 tp4Var, Context context) {
        super(context, 0);
        this.a = tp4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        tp4 tp4Var = this.a;
        sp4 sp4Var = tp4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = tp4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = sp4Var.b;
            if (sp4Var.e.Q.j != null) {
                z = true;
            }
            vp4.e(view, menuItem, z);
        } else {
            vp4 vp4Var = sp4Var.e.Q;
            Context context = sp4Var.d;
            hp4 hp4Var = vp4.p;
            view = vp4Var.b(context, menuItem, true, false, false);
            int i3 = sp4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
