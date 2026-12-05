package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class fp4 extends ArrayAdapter {
    public final lp4 a;

    public fp4(lp4 lp4Var, Context context) {
        super(context, 0);
        this.a = lp4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        lp4 lp4Var = this.a;
        kp4 kp4Var = lp4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = lp4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = kp4Var.b;
            if (kp4Var.e.Q.j != null) {
                z = true;
            }
            np4.e(view, menuItem, z);
        } else {
            np4 np4Var = kp4Var.e.Q;
            Context context = kp4Var.d;
            ap4 ap4Var = np4.p;
            view = np4Var.b(context, menuItem, true, false, false);
            int i3 = kp4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
