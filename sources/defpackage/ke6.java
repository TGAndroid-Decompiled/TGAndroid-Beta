package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class ke6 extends BaseAdapter {
    public int a = -1;
    public final le6 b;

    public ke6(le6 le6Var) {
        this.b = le6Var;
        a();
    }

    public final void a() {
        p97 p97Var = this.b.c;
        t97 t97Var = p97Var.v;
        if (t97Var != null) {
            p97Var.i();
            ArrayList arrayList = p97Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((t97) arrayList.get(i)) == t97Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final t97 getItem(int i) {
        p97 p97Var = this.b.c;
        p97Var.i();
        ArrayList arrayList = p97Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (t97) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        p97 p97Var = this.b.c;
        p97Var.i();
        int size = p97Var.j.size();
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
        ((la7) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
