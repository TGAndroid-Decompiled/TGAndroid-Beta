package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class f53 extends Filter {
    public e53 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f53.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        e53 e53Var = this.a;
        Cursor cursor = e53Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            e53Var.b((Cursor) obj);
        }
    }
}
