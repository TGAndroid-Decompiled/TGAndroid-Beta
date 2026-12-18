package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class t83 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public r83 e;
    public s83 f;
    public u83 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                r83 r83Var = this.e;
                if (r83Var != null) {
                    cursor2.unregisterContentObserver(r83Var);
                }
                s83 s83Var = this.f;
                if (s83Var != null) {
                    cursor2.unregisterDataSetObserver(s83Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                r83 r83Var2 = this.e;
                if (r83Var2 != null) {
                    cursor.registerContentObserver(r83Var2);
                }
                s83 s83Var2 = this.f;
                if (s83Var2 != null) {
                    cursor.registerDataSetObserver(s83Var2);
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
                mxb mxbVar = (mxb) this;
                view = mxbVar.s.inflate(mxbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        u83 u83Var = this.h;
        if (u83Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return u83Var;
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
                    mxb mxbVar = (mxb) this;
                    view = mxbVar.s.inflate(mxbVar.n, viewGroup, false);
                    view.setTag(new lxb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(mxbVar.I);
                }
                a(view, this.c);
                return view;
            }
            wzb.b(le9.l(i, "couldn't move cursor to position "));
            return null;
        }
        wzb.b("this should only be called when the cursor is valid");
        return null;
    }
}
