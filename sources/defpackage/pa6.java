package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class pa6 extends BaseAdapter {
    public int a = -1;
    public final qa6 b;

    public pa6(qa6 qa6Var) {
        this.b = qa6Var;
        a();
    }

    public final void a() {
        j57 j57Var = this.b.c;
        n57 n57Var = j57Var.v;
        if (n57Var != null) {
            j57Var.i();
            ArrayList arrayList = j57Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((n57) arrayList.get(i)) == n57Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final n57 getItem(int i) {
        j57 j57Var = this.b.c;
        j57Var.i();
        ArrayList arrayList = j57Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (n57) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        j57 j57Var = this.b.c;
        j57Var.i();
        int size = j57Var.j.size();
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
        ((f67) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
