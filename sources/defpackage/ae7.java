package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class ae7 extends BaseAdapter {
    public final de7 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public ae7(de7 de7Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = de7Var;
        this.f = i;
        a();
    }

    public final void a() {
        de7 de7Var = this.a;
        he7 he7Var = de7Var.v;
        if (he7Var != null) {
            de7Var.i();
            ArrayList arrayList = de7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((he7) arrayList.get(i)) == he7Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final he7 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        de7 de7Var = this.a;
        if (z) {
            de7Var.i();
            l = de7Var.j;
        } else {
            l = de7Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (he7) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        de7 de7Var = this.a;
        if (z) {
            de7Var.i();
            l = de7Var.j;
        } else {
            l = de7Var.l();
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
        ze7 ze7Var = (ze7) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        ze7Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
