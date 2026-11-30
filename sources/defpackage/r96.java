package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class r96 extends BaseAdapter {
    public int a = -1;
    public final s96 b;

    public r96(s96 s96Var) {
        this.b = s96Var;
        a();
    }

    public final void a() {
        l47 l47Var = this.b.c;
        p47 p47Var = l47Var.v;
        if (p47Var != null) {
            l47Var.i();
            ArrayList arrayList = l47Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((p47) arrayList.get(i)) == p47Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final p47 getItem(int i) {
        l47 l47Var = this.b.c;
        l47Var.i();
        ArrayList arrayList = l47Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (p47) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        l47 l47Var = this.b.c;
        l47Var.i();
        int size = l47Var.j.size();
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
        ((h57) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
