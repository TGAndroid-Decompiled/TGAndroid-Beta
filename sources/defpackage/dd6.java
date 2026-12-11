package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
public final class dd6 extends BaseAdapter {
    public int a = -1;
    public final ed6 b;

    public dd6(ed6 ed6Var) {
        this.b = ed6Var;
        a();
    }

    public final void a() {
        m77 m77Var = this.b.c;
        q77 q77Var = m77Var.v;
        if (q77Var != null) {
            m77Var.i();
            ArrayList arrayList = m77Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((q77) arrayList.get(i)) == q77Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override
    public final q77 getItem(int i) {
        m77 m77Var = this.b.c;
        m77Var.i();
        ArrayList arrayList = m77Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (q77) arrayList.get(i);
    }

    @Override
    public final int getCount() {
        m77 m77Var = this.b.c;
        m77Var.i();
        int size = m77Var.j.size();
        if (this.a < 0) {
            return size;
        }
        return size - 1;
    }

    @Override
    public final long getItemId(int i) {
        return i;
    }

    @Override
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.b.inflate(2131492880, viewGroup, false);
        }
        ((i87) view).a(getItem(i));
        return view;
    }

    @Override
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
