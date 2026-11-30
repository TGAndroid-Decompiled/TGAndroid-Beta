package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class g53 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public e53 e;
    public f53 f;
    public h53 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                e53 e53Var = this.e;
                if (e53Var != null) {
                    cursor2.unregisterContentObserver(e53Var);
                }
                f53 f53Var = this.f;
                if (f53Var != null) {
                    cursor2.unregisterDataSetObserver(f53Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                e53 e53Var2 = this.e;
                if (e53Var2 != null) {
                    cursor.registerContentObserver(e53Var2);
                }
                f53 f53Var2 = this.f;
                if (f53Var2 != null) {
                    cursor.registerDataSetObserver(f53Var2);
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
                djb djbVar = (djb) this;
                view = djbVar.s.inflate(djbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        h53 h53Var = this.h;
        if (h53Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return h53Var;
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
                    djb djbVar = (djb) this;
                    view = djbVar.s.inflate(djbVar.n, viewGroup, false);
                    view.setTag(new cjb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(djbVar.F);
                }
                a(view, this.c);
                return view;
            }
            llb.g(jl9.j(i, "couldn't move cursor to position "));
            return null;
        }
        llb.g("this should only be called when the cursor is valid");
        return null;
    }
}
