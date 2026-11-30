package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class e53 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public c53 e;
    public d53 f;
    public f53 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                c53 c53Var = this.e;
                if (c53Var != null) {
                    cursor2.unregisterContentObserver(c53Var);
                }
                d53 d53Var = this.f;
                if (d53Var != null) {
                    cursor2.unregisterDataSetObserver(d53Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                c53 c53Var2 = this.e;
                if (c53Var2 != null) {
                    cursor.registerContentObserver(c53Var2);
                }
                d53 d53Var2 = this.f;
                if (d53Var2 != null) {
                    cursor.registerDataSetObserver(d53Var2);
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
                whb whbVar = (whb) this;
                view = whbVar.s.inflate(whbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        f53 f53Var = this.h;
        if (f53Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return f53Var;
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
                    whb whbVar = (whb) this;
                    view = whbVar.s.inflate(whbVar.n, viewGroup, false);
                    view.setTag(new vhb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(whbVar.F);
                }
                a(view, this.c);
                return view;
            }
            wtb.i(ck9.k(i, "couldn't move cursor to position "));
            return null;
        }
        wtb.i("this should only be called when the cursor is valid");
        return null;
    }
}
