package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class h57 extends BaseAdapter {
    public final k57 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public h57(k57 k57Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = k57Var;
        this.f = i;
        a();
    }

    public final void a() {
        k57 k57Var = this.a;
        o57 o57Var = k57Var.v;
        if (o57Var != null) {
            k57Var.i();
            ArrayList arrayList = k57Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((o57) arrayList.get(i)) == o57Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final o57 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        k57 k57Var = this.a;
        if (z) {
            k57Var.i();
            l = k57Var.j;
        } else {
            l = k57Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (o57) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        k57 k57Var = this.a;
        if (z) {
            k57Var.i();
            l = k57Var.j;
        } else {
            l = k57Var.l();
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
        g67 g67Var = (g67) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        g67Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
