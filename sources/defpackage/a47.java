package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class a47 extends BaseAdapter {
    public final d47 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public a47(d47 d47Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = d47Var;
        this.f = i;
        a();
    }

    public final void a() {
        d47 d47Var = this.a;
        h47 h47Var = d47Var.v;
        if (h47Var != null) {
            d47Var.i();
            ArrayList arrayList = d47Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((h47) arrayList.get(i)) == h47Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final h47 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        d47 d47Var = this.a;
        if (z) {
            d47Var.i();
            l = d47Var.j;
        } else {
            l = d47Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (h47) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        d47 d47Var = this.a;
        if (z) {
            d47Var.i();
            l = d47Var.j;
        } else {
            l = d47Var.l();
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
        z47 z47Var = (z47) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        z47Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
