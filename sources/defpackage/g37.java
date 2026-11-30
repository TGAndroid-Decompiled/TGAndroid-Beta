package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class g37 extends BaseAdapter {
    public final j37 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public g37(j37 j37Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = j37Var;
        this.f = i;
        a();
    }

    public final void a() {
        j37 j37Var = this.a;
        n37 n37Var = j37Var.v;
        if (n37Var != null) {
            j37Var.i();
            ArrayList arrayList = j37Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((n37) arrayList.get(i)) == n37Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final n37 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        j37 j37Var = this.a;
        if (z) {
            j37Var.i();
            l = j37Var.j;
        } else {
            l = j37Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (n37) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        j37 j37Var = this.a;
        if (z) {
            j37Var.i();
            l = j37Var.j;
        } else {
            l = j37Var.l();
        }
        if (this.b < 0) {
            return l.size();
        }
        return l.size() - 1;
    }

    @Override
    public final long getItemId(int i) {
        return i;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        int i2;
        boolean z = false;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int i3 = getItem(i).b;
        int i4 = i - 1;
        if (i4 >= 0) {
            i2 = getItem(i4).b;
        } else {
            i2 = i3;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.m() && i3 != i2) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        f47 f47Var = (f47) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        f47Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
