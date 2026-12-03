package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class v63 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public t63 e;
    public u63 f;
    public w63 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                t63 t63Var = this.e;
                if (t63Var != null) {
                    cursor2.unregisterContentObserver(t63Var);
                }
                u63 u63Var = this.f;
                if (u63Var != null) {
                    cursor2.unregisterDataSetObserver(u63Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                t63 t63Var2 = this.e;
                if (t63Var2 != null) {
                    cursor.registerContentObserver(t63Var2);
                }
                u63 u63Var2 = this.f;
                if (u63Var2 != null) {
                    cursor.registerDataSetObserver(u63Var2);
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
                clb clbVar = (clb) this;
                view = clbVar.s.inflate(clbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        w63 w63Var = this.h;
        if (w63Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return w63Var;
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
                    clb clbVar = (clb) this;
                    view = clbVar.s.inflate(clbVar.n, viewGroup, false);
                    view.setTag(new blb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(clbVar.F);
                }
                a(view, this.c);
                return view;
            }
            knb.g(ep9.j(i, "couldn't move cursor to position "));
            return null;
        }
        knb.g("this should only be called when the cursor is valid");
        return null;
    }
}
