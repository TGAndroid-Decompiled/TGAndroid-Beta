package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class lk6 extends BaseAdapter {
    public int a = -1;
    public final mk6 b;

    public lk6(mk6 mk6Var) {
        this.b = mk6Var;
        a();
    }

    public final void a() {
        hf7 hf7Var = this.b.c;
        lf7 lf7Var = hf7Var.v;
        if (lf7Var != null) {
            hf7Var.i();
            ArrayList arrayList = hf7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((lf7) arrayList.get(i)) == lf7Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final lf7 getItem(int i) {
        hf7 hf7Var = this.b.c;
        hf7Var.i();
        ArrayList arrayList = hf7Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (lf7) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        hf7 hf7Var = this.b.c;
        hf7Var.i();
        int size = hf7Var.j.size();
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
        ((dg7) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
