package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class jb6 extends BaseAdapter {
    public int a = -1;
    public final kb6 b;

    public jb6(kb6 kb6Var) {
        this.b = kb6Var;
        a();
    }

    public final void a() {
        d67 d67Var = this.b.c;
        h67 h67Var = d67Var.v;
        if (h67Var != null) {
            d67Var.i();
            ArrayList arrayList = d67Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((h67) arrayList.get(i)) == h67Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final h67 getItem(int i) {
        d67 d67Var = this.b.c;
        d67Var.i();
        ArrayList arrayList = d67Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (h67) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        d67 d67Var = this.b.c;
        d67Var.i();
        int size = d67Var.j.size();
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
        ((z67) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
