package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class bq4 extends ArrayAdapter {
    public final hq4 a;

    public bq4(hq4 hq4Var, Context context) {
        super(context, 0);
        this.a = hq4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        hq4 hq4Var = this.a;
        gq4 gq4Var = hq4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = hq4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = gq4Var.b;
            if (gq4Var.e.Q.j != null) {
                z = true;
            }
            jq4.e(view, menuItem, z);
        } else {
            jq4 jq4Var = gq4Var.e.Q;
            Context context = gq4Var.d;
            vp4 vp4Var = jq4.p;
            view = jq4Var.b(context, menuItem, true, false, false);
            int i3 = gq4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
