package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class ib6 extends BaseAdapter {
    public int a = -1;
    public final jb6 b;

    public ib6(jb6 jb6Var) {
        this.b = jb6Var;
        a();
    }

    public final void a() {
        c67 c67Var = this.b.c;
        g67 g67Var = c67Var.v;
        if (g67Var != null) {
            c67Var.i();
            ArrayList arrayList = c67Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((g67) arrayList.get(i)) == g67Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final g67 getItem(int i) {
        c67 c67Var = this.b.c;
        c67Var.i();
        ArrayList arrayList = c67Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (g67) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        c67 c67Var = this.b.c;
        c67Var.i();
        int size = c67Var.j.size();
        if (this.a < 0) {
            return size;
        }
        return size - 1;
    }

    @Override
    public final long getItemId(int i) {
        return i;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.b.inflate(2131492880, viewGroup, false);
        }
        ((y67) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
