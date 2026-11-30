package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class o86 extends BaseAdapter {
    public int a = -1;
    public final p86 b;

    public o86(p86 p86Var) {
        this.b = p86Var;
        a();
    }

    public final void a() {
        j37 j37Var = this.b.c;
        n37 n37Var = j37Var.v;
        if (n37Var != null) {
            j37Var.i();
            ArrayList arrayList = j37Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((n37) arrayList.get(i)) == n37Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final n37 getItem(int i) {
        j37 j37Var = this.b.c;
        j37Var.i();
        ArrayList arrayList = j37Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (n37) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        j37 j37Var = this.b.c;
        j37Var.i();
        int size = j37Var.j.size();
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
        ((f47) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
