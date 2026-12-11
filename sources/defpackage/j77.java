package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;
public final class j77 extends BaseAdapter {
    public final m77 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public j77(m77 m77Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = m77Var;
        this.f = i;
        a();
    }

    public final void a() {
        m77 m77Var = this.a;
        q77 q77Var = m77Var.v;
        if (q77Var != null) {
            m77Var.i();
            ArrayList arrayList = m77Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((q77) arrayList.get(i)) == q77Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override
    public final q77 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        m77 m77Var = this.a;
        if (z) {
            m77Var.i();
            l = m77Var.j;
        } else {
            l = m77Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (q77) l.get(i);
    }

    @Override
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        m77 m77Var = this.a;
        if (z) {
            m77Var.i();
            l = m77Var.j;
        } else {
            l = m77Var.l();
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
        i87 i87Var = (i87) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        i87Var.a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
