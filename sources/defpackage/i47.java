package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class i47 extends BaseAdapter {
    public final l47 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public i47(l47 l47Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = l47Var;
        this.f = i;
        a();
    }

    public final void a() {
        l47 l47Var = this.a;
        p47 p47Var = l47Var.v;
        if (p47Var != null) {
            l47Var.i();
            ArrayList arrayList = l47Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((p47) arrayList.get(i)) == p47Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final p47 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        l47 l47Var = this.a;
        if (z) {
            l47Var.i();
            l = l47Var.j;
        } else {
            l = l47Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (p47) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        l47 l47Var = this.a;
        if (z) {
            l47Var.i();
            l = l47Var.j;
        } else {
            l = l47Var.l();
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
        h57 h57Var = (h57) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        h57Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
