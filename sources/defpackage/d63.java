package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class d63 extends Filter {
    public c63 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d63.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        c63 c63Var = this.a;
        Cursor cursor = c63Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            c63Var.b((Cursor) obj);
        }
    }
}
