package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class u63 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public s63 e;
    public t63 f;
    public v63 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                s63 s63Var = this.e;
                if (s63Var != null) {
                    cursor2.unregisterContentObserver(s63Var);
                }
                t63 t63Var = this.f;
                if (t63Var != null) {
                    cursor2.unregisterDataSetObserver(t63Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                s63 s63Var2 = this.e;
                if (s63Var2 != null) {
                    cursor.registerContentObserver(s63Var2);
                }
                t63 t63Var2 = this.f;
                if (t63Var2 != null) {
                    cursor.registerDataSetObserver(t63Var2);
                }
                this.d = cursor.getColumnIndexOrThrow("_id");
                this.a = true;
                notifyDataSetChanged();
            } else {
                this.d = -1;
                this.a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    @Override
    public final int getCount() {
        Cursor cursor;
        if (this.a && (cursor = this.c) != null) {
            return cursor.getCount();
        }
        return 0;
    }

    @Override
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (this.a) {
            this.c.moveToPosition(i);
            if (view == null) {
                pmb pmbVar = (pmb) this;
                view = pmbVar.s.inflate(pmbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        v63 v63Var = this.h;
        if (v63Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return v63Var;
    }

    @Override
    public final Object getItem(int i) {
        Cursor cursor;
        if (this.a && (cursor = this.c) != null) {
            cursor.moveToPosition(i);
            return this.c;
        }
        return null;
    }

    @Override
    public final long getItemId(int i) {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null || !cursor.moveToPosition(i)) {
            return 0L;
        }
        return this.c.getLong(this.d);
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (this.a) {
            if (this.c.moveToPosition(i)) {
                if (view == null) {
                    pmb pmbVar = (pmb) this;
                    view = pmbVar.s.inflate(pmbVar.n, viewGroup, false);
                    view.setTag(new omb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(pmbVar.F);
                }
                a(view, this.c);
                return view;
            }
            xob.c(io9.j(i, "couldn't move cursor to position "));
            return null;
        }
        xob.c("this should only be called when the cursor is valid");
        return null;
    }
}
