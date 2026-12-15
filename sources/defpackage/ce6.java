package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class ce6 extends BaseAdapter {
    public int a = -1;
    public final de6 b;

    public ce6(de6 de6Var) {
        this.b = de6Var;
        a();
    }

    public final void a() {
        l87 l87Var = this.b.c;
        p87 p87Var = l87Var.v;
        if (p87Var != null) {
            l87Var.i();
            ArrayList arrayList = l87Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((p87) arrayList.get(i)) == p87Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final p87 getItem(int i) {
        l87 l87Var = this.b.c;
        l87Var.i();
        ArrayList arrayList = l87Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (p87) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        l87 l87Var = this.b.c;
        l87Var.i();
        int size = l87Var.j.size();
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
        ((h97) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
