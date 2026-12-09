package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class e73 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public c73 e;
    public d73 f;
    public f73 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                c73 c73Var = this.e;
                if (c73Var != null) {
                    cursor2.unregisterContentObserver(c73Var);
                }
                d73 d73Var = this.f;
                if (d73Var != null) {
                    cursor2.unregisterDataSetObserver(d73Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                c73 c73Var2 = this.e;
                if (c73Var2 != null) {
                    cursor.registerContentObserver(c73Var2);
                }
                d73 d73Var2 = this.f;
                if (d73Var2 != null) {
                    cursor.registerDataSetObserver(d73Var2);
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
                tnb tnbVar = (tnb) this;
                view = tnbVar.s.inflate(tnbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        f73 f73Var = this.h;
        if (f73Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return f73Var;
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
                    tnb tnbVar = (tnb) this;
                    view = tnbVar.s.inflate(tnbVar.n, viewGroup, false);
                    view.setTag(new snb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(tnbVar.F);
                }
                a(view, this.c);
                return view;
            }
            bqb.d(op9.k(i, "couldn't move cursor to position "));
            return null;
        }
        bqb.d("this should only be called when the cursor is valid");
        return null;
    }
}
