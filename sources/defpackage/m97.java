package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class m97 extends BaseAdapter {
    public final p97 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public m97(p97 p97Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = p97Var;
        this.f = i;
        a();
    }

    public final void a() {
        p97 p97Var = this.a;
        t97 t97Var = p97Var.v;
        if (t97Var != null) {
            p97Var.i();
            ArrayList arrayList = p97Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((t97) arrayList.get(i)) == t97Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final t97 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        p97 p97Var = this.a;
        if (z) {
            p97Var.i();
            l = p97Var.j;
        } else {
            l = p97Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (t97) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        p97 p97Var = this.a;
        if (z) {
            p97Var.i();
            l = p97Var.j;
        } else {
            l = p97Var.l();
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
        la7 la7Var = (la7) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        la7Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
