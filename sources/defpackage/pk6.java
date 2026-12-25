package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class pk6 extends BaseAdapter {
    public int a = -1;
    public final qk6 b;

    public pk6(qk6 qk6Var) {
        this.b = qk6Var;
        a();
    }

    public final void a() {
        bf7 bf7Var = this.b.c;
        ff7 ff7Var = bf7Var.v;
        if (ff7Var != null) {
            bf7Var.i();
            ArrayList arrayList = bf7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((ff7) arrayList.get(i)) == ff7Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final ff7 getItem(int i) {
        bf7 bf7Var = this.b.c;
        bf7Var.i();
        ArrayList arrayList = bf7Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (ff7) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        bf7 bf7Var = this.b.c;
        bf7Var.i();
        int size = bf7Var.j.size();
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
        ((xf7) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
