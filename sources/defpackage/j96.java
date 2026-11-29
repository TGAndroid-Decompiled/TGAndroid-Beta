package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class j96 extends BaseAdapter {
    public int a = -1;
    public final k96 b;

    public j96(k96 k96Var) {
        this.b = k96Var;
        a();
    }

    public final void a() {
        d47 d47Var = this.b.c;
        h47 h47Var = d47Var.v;
        if (h47Var != null) {
            d47Var.i();
            ArrayList arrayList = d47Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((h47) arrayList.get(i)) == h47Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final h47 getItem(int i) {
        d47 d47Var = this.b.c;
        d47Var.i();
        ArrayList arrayList = d47Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (h47) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        d47 d47Var = this.b.c;
        d47Var.i();
        int size = d47Var.j.size();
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
        ((z47) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
