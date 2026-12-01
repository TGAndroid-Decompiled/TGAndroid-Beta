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
        k57 k57Var = this.b.c;
        o57 o57Var = k57Var.v;
        if (o57Var != null) {
            k57Var.i();
            ArrayList arrayList = k57Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((o57) arrayList.get(i)) == o57Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final o57 getItem(int i) {
        k57 k57Var = this.b.c;
        k57Var.i();
        ArrayList arrayList = k57Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (o57) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        k57 k57Var = this.b.c;
        k57Var.i();
        int size = k57Var.j.size();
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
        ((g67) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
