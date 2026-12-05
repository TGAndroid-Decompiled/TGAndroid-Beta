package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class ub6 extends BaseAdapter {
    public int a = -1;
    public final vb6 b;

    public ub6(vb6 vb6Var) {
        this.b = vb6Var;
        a();
    }

    public final void a() {
        o67 o67Var = this.b.c;
        s67 s67Var = o67Var.v;
        if (s67Var != null) {
            o67Var.i();
            ArrayList arrayList = o67Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((s67) arrayList.get(i)) == s67Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final s67 getItem(int i) {
        o67 o67Var = this.b.c;
        o67Var.i();
        ArrayList arrayList = o67Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (s67) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        o67 o67Var = this.b.c;
        o67Var.i();
        int size = o67Var.j.size();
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
        ((k77) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
