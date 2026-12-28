package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class t63 extends Filter {
    public s63 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t63.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        s63 s63Var = this.a;
        Cursor cursor = s63Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            s63Var.b((Cursor) obj);
        }
    }
}
