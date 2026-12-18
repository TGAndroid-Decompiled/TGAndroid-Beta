package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class u83 extends Filter {
    public t83 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u83.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        t83 t83Var = this.a;
        Cursor cursor = t83Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            t83Var.b((Cursor) obj);
        }
    }
}
