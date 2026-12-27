package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class o93 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public m93 e;
    public n93 f;
    public p93 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                m93 m93Var = this.e;
                if (m93Var != null) {
                    cursor2.unregisterContentObserver(m93Var);
                }
                n93 n93Var = this.f;
                if (n93Var != null) {
                    cursor2.unregisterDataSetObserver(n93Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                m93 m93Var2 = this.e;
                if (m93Var2 != null) {
                    cursor.registerContentObserver(m93Var2);
                }
                n93 n93Var2 = this.f;
                if (n93Var2 != null) {
                    cursor.registerDataSetObserver(n93Var2);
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
                izb izbVar = (izb) this;
                view = izbVar.s.inflate(izbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        p93 p93Var = this.h;
        if (p93Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return p93Var;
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
                    izb izbVar = (izb) this;
                    view = izbVar.s.inflate(izbVar.n, viewGroup, false);
                    view.setTag(new hzb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(izbVar.I);
                }
                a(view, this.c);
                return view;
            }
            dld.b(ayb.i(i, "couldn't move cursor to position "));
            return null;
        }
        dld.b("this should only be called when the cursor is valid");
        return null;
    }
}
