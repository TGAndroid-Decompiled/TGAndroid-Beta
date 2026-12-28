package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class s63 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public q63 e;
    public r63 f;
    public t63 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                q63 q63Var = this.e;
                if (q63Var != null) {
                    cursor2.unregisterContentObserver(q63Var);
                }
                r63 r63Var = this.f;
                if (r63Var != null) {
                    cursor2.unregisterDataSetObserver(r63Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                q63 q63Var2 = this.e;
                if (q63Var2 != null) {
                    cursor.registerContentObserver(q63Var2);
                }
                r63 r63Var2 = this.f;
                if (r63Var2 != null) {
                    cursor.registerDataSetObserver(r63Var2);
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
                knb knbVar = (knb) this;
                view = knbVar.s.inflate(knbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        t63 t63Var = this.h;
        if (t63Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return t63Var;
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
                    knb knbVar = (knb) this;
                    view = knbVar.s.inflate(knbVar.n, viewGroup, false);
                    view.setTag(new jnb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(knbVar.I);
                }
                a(view, this.c);
                return view;
            }
            vce.b(emb.j(i, "couldn't move cursor to position "));
            return null;
        }
        vce.b("this should only be called when the cursor is valid");
        return null;
    }
}
