package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class ee6 extends BaseAdapter {
    public int a = -1;
    public final fe6 b;

    public ee6(fe6 fe6Var) {
        this.b = fe6Var;
        a();
    }

    public final void a() {
        n87 n87Var = this.b.c;
        r87 r87Var = n87Var.v;
        if (r87Var != null) {
            n87Var.i();
            ArrayList arrayList = n87Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((r87) arrayList.get(i)) == r87Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final r87 getItem(int i) {
        n87 n87Var = this.b.c;
        n87Var.i();
        ArrayList arrayList = n87Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (r87) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        n87 n87Var = this.b.c;
        n87Var.i();
        int size = n87Var.j.size();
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
        ((j97) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
