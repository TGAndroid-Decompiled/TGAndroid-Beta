package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class be6 extends BaseAdapter {
    public int a = -1;
    public final ce6 b;

    public be6(ce6 ce6Var) {
        this.b = ce6Var;
        a();
    }

    public final void a() {
        k87 k87Var = this.b.c;
        o87 o87Var = k87Var.v;
        if (o87Var != null) {
            k87Var.i();
            ArrayList arrayList = k87Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((o87) arrayList.get(i)) == o87Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final o87 getItem(int i) {
        k87 k87Var = this.b.c;
        k87Var.i();
        ArrayList arrayList = k87Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (o87) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        k87 k87Var = this.b.c;
        k87Var.i();
        int size = k87Var.j.size();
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
        ((g97) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
