package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class r73 extends Filter {
    public q73 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r73.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        q73 q73Var = this.a;
        Cursor cursor = q73Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            q73Var.b((Cursor) obj);
        }
    }
}
