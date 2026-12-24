package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class l73 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public j73 e;
    public k73 f;
    public m73 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                j73 j73Var = this.e;
                if (j73Var != null) {
                    cursor2.unregisterContentObserver(j73Var);
                }
                k73 k73Var = this.f;
                if (k73Var != null) {
                    cursor2.unregisterDataSetObserver(k73Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                j73 j73Var2 = this.e;
                if (j73Var2 != null) {
                    cursor.registerContentObserver(j73Var2);
                }
                k73 k73Var2 = this.f;
                if (k73Var2 != null) {
                    cursor.registerDataSetObserver(k73Var2);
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
                trb trbVar = (trb) this;
                view = trbVar.s.inflate(trbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        m73 m73Var = this.h;
        if (m73Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return m73Var;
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
                    trb trbVar = (trb) this;
                    view = trbVar.s.inflate(trbVar.n, viewGroup, false);
                    view.setTag(new srb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(trbVar.F);
                }
                a(view, this.c);
                return view;
            }
            cub.b(nu9.k(i, "couldn't move cursor to position "));
            return null;
        }
        cub.b("this should only be called when the cursor is valid");
        return null;
    }
}
