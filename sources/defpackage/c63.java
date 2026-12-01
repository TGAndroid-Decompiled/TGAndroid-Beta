package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class c63 extends Filter {
    public b63 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c63.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        b63 b63Var = this.a;
        Cursor cursor = b63Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            b63Var.b((Cursor) obj);
        }
    }
}
