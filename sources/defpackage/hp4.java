package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class hp4 extends ArrayAdapter {
    public final np4 a;

    public hp4(np4 np4Var, Context context) {
        super(context, 0);
        this.a = np4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        np4 np4Var = this.a;
        mp4 mp4Var = np4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = np4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = mp4Var.b;
            if (mp4Var.e.Q.j != null) {
                z = true;
            }
            pp4.e(view, menuItem, z);
        } else {
            pp4 pp4Var = mp4Var.e.Q;
            Context context = mp4Var.d;
            bp4 bp4Var = pp4.p;
            view = pp4Var.b(context, menuItem, true, false, false);
            int i3 = mp4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
