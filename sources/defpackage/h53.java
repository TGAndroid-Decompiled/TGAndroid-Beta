package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class h53 extends Filter {
    public g53 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h53.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        g53 g53Var = this.a;
        Cursor cursor = g53Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            g53Var.b((Cursor) obj);
        }
    }
}
