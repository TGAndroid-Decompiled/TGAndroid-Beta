package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class v93 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public t93 e;
    public u93 f;
    public w93 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                t93 t93Var = this.e;
                if (t93Var != null) {
                    cursor2.unregisterContentObserver(t93Var);
                }
                u93 u93Var = this.f;
                if (u93Var != null) {
                    cursor2.unregisterDataSetObserver(u93Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                t93 t93Var2 = this.e;
                if (t93Var2 != null) {
                    cursor.registerContentObserver(t93Var2);
                }
                u93 u93Var2 = this.f;
                if (u93Var2 != null) {
                    cursor.registerDataSetObserver(u93Var2);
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
                iyb iybVar = (iyb) this;
                view = iybVar.s.inflate(iybVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        w93 w93Var = this.h;
        if (w93Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return w93Var;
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
                    iyb iybVar = (iyb) this;
                    view = iybVar.s.inflate(iybVar.n, viewGroup, false);
                    view.setTag(new hyb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(iybVar.I);
                }
                a(view, this.c);
                return view;
            }
            qac.g(bxb.i(i, "couldn't move cursor to position "));
            return null;
        }
        qac.g("this should only be called when the cursor is valid");
        return null;
    }
}
