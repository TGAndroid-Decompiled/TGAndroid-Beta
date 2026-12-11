package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class c73 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public a73 e;
    public b73 f;
    public d73 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a73 a73Var = this.e;
                if (a73Var != null) {
                    cursor2.unregisterContentObserver(a73Var);
                }
                b73 b73Var = this.f;
                if (b73Var != null) {
                    cursor2.unregisterDataSetObserver(b73Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                a73 a73Var2 = this.e;
                if (a73Var2 != null) {
                    cursor.registerContentObserver(a73Var2);
                }
                b73 b73Var2 = this.f;
                if (b73Var2 != null) {
                    cursor.registerDataSetObserver(b73Var2);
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
                pnb pnbVar = (pnb) this;
                view = pnbVar.s.inflate(pnbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        d73 d73Var = this.h;
        if (d73Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return d73Var;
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
                    pnb pnbVar = (pnb) this;
                    view = pnbVar.s.inflate(pnbVar.n, viewGroup, false);
                    view.setTag(new onb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(pnbVar.F);
                }
                a(view, this.c);
                return view;
            }
            xpb.d(gp9.k(i, "couldn't move cursor to position "));
            return null;
        }
        xpb.d("this should only be called when the cursor is valid");
        return null;
    }
}
