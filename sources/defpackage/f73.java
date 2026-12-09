package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class f73 extends Filter {
    public e73 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f73.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        e73 e73Var = this.a;
        Cursor cursor = e73Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            e73Var.b((Cursor) obj);
        }
    }
}
