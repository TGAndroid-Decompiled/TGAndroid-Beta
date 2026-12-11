package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class d73 extends Filter {
    public c73 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d73.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        c73 c73Var = this.a;
        Cursor cursor = c73Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            c73Var.b((Cursor) obj);
        }
    }
}
