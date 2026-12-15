package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class e87 extends BaseAdapter {
    public final h87 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public e87(h87 h87Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = h87Var;
        this.f = i;
        a();
    }

    public final void a() {
        h87 h87Var = this.a;
        l87 l87Var = h87Var.v;
        if (l87Var != null) {
            h87Var.i();
            ArrayList arrayList = h87Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((l87) arrayList.get(i)) == l87Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final l87 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        h87 h87Var = this.a;
        if (z) {
            h87Var.i();
            l = h87Var.j;
        } else {
            l = h87Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (l87) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        h87 h87Var = this.a;
        if (z) {
            h87Var.i();
            l = h87Var.j;
        } else {
            l = h87Var.l();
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
        d97 d97Var = (d97) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        d97Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
