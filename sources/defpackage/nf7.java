package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class nf7 extends BaseAdapter {
    public final qf7 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public nf7(qf7 qf7Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = qf7Var;
        this.f = i;
        a();
    }

    public final void a() {
        qf7 qf7Var = this.a;
        uf7 uf7Var = qf7Var.v;
        if (uf7Var != null) {
            qf7Var.i();
            ArrayList arrayList = qf7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((uf7) arrayList.get(i)) == uf7Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final uf7 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        qf7 qf7Var = this.a;
        if (z) {
            qf7Var.i();
            l = qf7Var.j;
        } else {
            l = qf7Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (uf7) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        qf7 qf7Var = this.a;
        if (z) {
            qf7Var.i();
            l = qf7Var.j;
        } else {
            l = qf7Var.l();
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
        mg7 mg7Var = (mg7) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        mg7Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
