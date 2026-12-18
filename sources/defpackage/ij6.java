package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class ij6 extends BaseAdapter {
    public int a = -1;
    public final jj6 b;

    public ij6(jj6 jj6Var) {
        this.b = jj6Var;
        a();
    }

    public final void a() {
        de7 de7Var = this.b.c;
        he7 he7Var = de7Var.v;
        if (he7Var != null) {
            de7Var.i();
            ArrayList arrayList = de7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((he7) arrayList.get(i)) == he7Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final he7 getItem(int i) {
        de7 de7Var = this.b.c;
        de7Var.i();
        ArrayList arrayList = de7Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (he7) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        de7 de7Var = this.b.c;
        de7Var.i();
        int size = de7Var.j.size();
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
        ((ze7) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
