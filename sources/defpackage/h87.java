package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class h87 extends BaseAdapter {
    public final k87 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public h87(k87 k87Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = k87Var;
        this.f = i;
        a();
    }

    public final void a() {
        k87 k87Var = this.a;
        o87 o87Var = k87Var.v;
        if (o87Var != null) {
            k87Var.i();
            ArrayList arrayList = k87Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((o87) arrayList.get(i)) == o87Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final o87 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        k87 k87Var = this.a;
        if (z) {
            k87Var.i();
            l = k87Var.j;
        } else {
            l = k87Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (o87) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        k87 k87Var = this.a;
        if (z) {
            k87Var.i();
            l = k87Var.j;
        } else {
            l = k87Var.l();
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
        g97 g97Var = (g97) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        g97Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
