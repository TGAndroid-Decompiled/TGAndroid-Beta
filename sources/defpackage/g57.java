package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class g57 extends BaseAdapter {
    public final j57 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public g57(j57 j57Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = j57Var;
        this.f = i;
        a();
    }

    public final void a() {
        j57 j57Var = this.a;
        n57 n57Var = j57Var.v;
        if (n57Var != null) {
            j57Var.i();
            ArrayList arrayList = j57Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((n57) arrayList.get(i)) == n57Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final n57 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        j57 j57Var = this.a;
        if (z) {
            j57Var.i();
            l = j57Var.j;
        } else {
            l = j57Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (n57) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        j57 j57Var = this.a;
        if (z) {
            j57Var.i();
            l = j57Var.j;
        } else {
            l = j57Var.l();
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
        f67 f67Var = (f67) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        f67Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
