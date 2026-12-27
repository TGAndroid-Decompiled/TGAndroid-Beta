package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class p93 extends Filter {
    public o93 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p93.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        o93 o93Var = this.a;
        Cursor cursor = o93Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            o93Var.b((Cursor) obj);
        }
    }
}
