package defpackage;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
public final class tu4 extends ArrayAdapter {
    public final zu4 a;

    public tu4(zu4 zu4Var, Context context) {
        super(context, 0);
        this.a = zu4Var;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        zu4 zu4Var = this.a;
        yu4 yu4Var = zu4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = zu4Var.I.getWidth();
        boolean z = false;
        if (view != null) {
            int i2 = yu4Var.b;
            if (yu4Var.e.Q.j != null) {
                z = true;
            }
            bv4.e(view, menuItem, z);
        } else {
            bv4 bv4Var = yu4Var.e.Q;
            Context context = yu4Var.d;
            nu4 nu4Var = bv4.p;
            view = bv4Var.b(context, menuItem, true, false, false);
            int i3 = yu4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
