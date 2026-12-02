package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class v63 extends Filter {
    public u63 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v63.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        u63 u63Var = this.a;
        Cursor cursor = u63Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            u63Var.b((Cursor) obj);
        }
    }
}
