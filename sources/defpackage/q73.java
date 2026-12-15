package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class q73 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public o73 e;
    public p73 f;
    public r73 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                o73 o73Var = this.e;
                if (o73Var != null) {
                    cursor2.unregisterContentObserver(o73Var);
                }
                p73 p73Var = this.f;
                if (p73Var != null) {
                    cursor2.unregisterDataSetObserver(p73Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                o73 o73Var2 = this.e;
                if (o73Var2 != null) {
                    cursor.registerContentObserver(o73Var2);
                }
                p73 p73Var2 = this.f;
                if (p73Var2 != null) {
                    cursor.registerDataSetObserver(p73Var2);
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
                lpb lpbVar = (lpb) this;
                view = lpbVar.s.inflate(lpbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        r73 r73Var = this.h;
        if (r73Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return r73Var;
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
                    lpb lpbVar = (lpb) this;
                    view = lpbVar.s.inflate(lpbVar.n, viewGroup, false);
                    view.setTag(new kpb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(lpbVar.F);
                }
                a(view, this.c);
                return view;
            }
            trb.b(qs9.j(i, "couldn't move cursor to position "));
            return null;
        }
        trb.b("this should only be called when the cursor is valid");
        return null;
    }
}
