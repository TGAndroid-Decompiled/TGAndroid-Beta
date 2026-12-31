package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class m57 extends BaseAdapter {
    public final p57 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public m57(p57 p57Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = p57Var;
        this.f = i;
        a();
    }

    public final void a() {
        p57 p57Var = this.a;
        t57 t57Var = p57Var.v;
        if (t57Var != null) {
            p57Var.i();
            ArrayList arrayList = p57Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((t57) arrayList.get(i)) == t57Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final t57 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        p57 p57Var = this.a;
        if (z) {
            p57Var.i();
            l = p57Var.j;
        } else {
            l = p57Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (t57) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        p57 p57Var = this.a;
        if (z) {
            p57Var.i();
            l = p57Var.j;
        } else {
            l = p57Var.l();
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
        l67 l67Var = (l67) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        l67Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
