package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class m73 extends Filter {
    public l73 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m73.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        l73 l73Var = this.a;
        Cursor cursor = l73Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            l73Var.b((Cursor) obj);
        }
    }
}
