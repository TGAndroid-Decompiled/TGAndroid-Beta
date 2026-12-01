package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class b63 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public z53 e;
    public a63 f;
    public c63 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                z53 z53Var = this.e;
                if (z53Var != null) {
                    cursor2.unregisterContentObserver(z53Var);
                }
                a63 a63Var = this.f;
                if (a63Var != null) {
                    cursor2.unregisterDataSetObserver(a63Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                z53 z53Var2 = this.e;
                if (z53Var2 != null) {
                    cursor.registerContentObserver(z53Var2);
                }
                a63 a63Var2 = this.f;
                if (a63Var2 != null) {
                    cursor.registerDataSetObserver(a63Var2);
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
                ikb ikbVar = (ikb) this;
                view = ikbVar.s.inflate(ikbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        c63 c63Var = this.h;
        if (c63Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return c63Var;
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
                    ikb ikbVar = (ikb) this;
                    view = ikbVar.s.inflate(ikbVar.n, viewGroup, false);
                    view.setTag(new hkb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(ikbVar.F);
                }
                a(view, this.c);
                return view;
            }
            qmb.g(mm9.j(i, "couldn't move cursor to position "));
            return null;
        }
        qmb.g("this should only be called when the cursor is valid");
        return null;
    }
}
