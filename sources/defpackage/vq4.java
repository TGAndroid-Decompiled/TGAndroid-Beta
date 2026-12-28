package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class vq4 extends ArrayAdapter {
    public final br4 a;

    public vq4(br4 br4Var, Context context) {
        super(context, 0);
        this.a = br4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        br4 br4Var = this.a;
        ar4 ar4Var = br4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = br4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = ar4Var.b;
            if (ar4Var.e.Q.j != null) {
                z = true;
            }
            dr4.e(view, menuItem, z);
        } else {
            dr4 dr4Var = ar4Var.e.Q;
            Context context = ar4Var.d;
            pq4 pq4Var = dr4.p;
            view = dr4Var.b(context, menuItem, true, false, false);
            int i3 = ar4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
